package LatMia.animal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;

import LatMia.banco.ConexaoBD;
import LatMia.especie.Especie;
import LatMia.especie.Raca;
import LatMia.funcionario.Funcionario;

public class AnimalDAO {

	private static final String SELECT =
			"SELECT a.id, a.nome, a.status, a.genero, a.porte, a.peso, a.idade, a.descricao, "
			+ "a.pedigree, a.localizacao, "
			+ "r.id AS raca_id, r.nome AS raca_nome, e.id AS especie_id, e.nome AS especie_nome, "
			+ "f.id AS ficha_id, f.origem, f.data_entrada, f.data_saida, f.custo_veterinario, "
			+ "fu.cpf AS func_cpf, fu.nome AS func_nome "
			+ "FROM animal a "
			+ "JOIN raca r ON r.id = a.id_raca "
			+ "JOIN especie e ON e.id = r.id_especie "
			+ "JOIN ficha_tecnica f ON f.id_animal = a.id "
			+ "LEFT JOIN funcionario fu ON fu.cpf = f.cpf_funcionario ";

	// ---------- INSERIR ----------

	public void inserir(Animal a) throws SQLException {
		try (Connection c = ConexaoBD.getConexao()) {
			c.setAutoCommit(false);
			try {
				a.setId(inserirAnimal(c, a));
				a.getFicha().setId(inserirFicha(c, a));
				c.commit();
			} catch (SQLException ex) {
				c.rollback();
				throw ex;
			}
		}
	}

	private int inserirAnimal(Connection c, Animal a) throws SQLException {
		String sql = "INSERT INTO animal (nome, status, genero, porte, peso, idade, descricao, "
				+ "pedigree, localizacao, id_raca) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, a.getNome());
			ps.setString(2, a.getStatus());
			ps.setString(3, a.getGenero());
			ps.setString(4, a.getPorte());
			ps.setDouble(5, a.getPeso());
			ps.setInt(6, a.getIdade());
			ps.setString(7, a.getDescricao());
			ps.setInt(8, a.isPedigree() ? 1 : 0);
			ps.setString(9, a.getLocalizacao());
			ps.setInt(10, a.getRaca().getId());
			ps.executeUpdate();
			try (ResultSet rs = ps.getGeneratedKeys()) {
				rs.next();
				return rs.getInt(1);
			}
		}
	}

	private int inserirFicha(Connection c, Animal a) throws SQLException {
		FichaTecnica f = a.getFicha();
		String sql = "INSERT INTO ficha_tecnica (id_animal, origem, data_entrada, data_saida, "
				+ "custo_veterinario, cpf_funcionario) VALUES (?, ?, ?, ?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setInt(1, a.getId());
			ps.setString(2, f.getOrigem());
			ps.setString(3, f.getDataEntrada().toString());
			setData(ps, 4, f.getDataSaida());
			ps.setDouble(5, f.getCustoVeterinario());
			if (f.getFuncionario() == null) {
				ps.setNull(6, Types.VARCHAR);
			} else {
				ps.setString(6, f.getFuncionario().getCpf());
			}
			ps.executeUpdate();
			try (ResultSet rs = ps.getGeneratedKeys()) {
				rs.next();
				return rs.getInt(1);
			}
		}
	}

	// ---------- ATUALIZAR ----------

	public void atualizar(Animal a) throws SQLException {
		String sqlAnimal = "UPDATE animal SET nome = ?, status = ?, genero = ?, porte = ?, peso = ?, "
				+ "idade = ?, descricao = ?, pedigree = ?, localizacao = ?, id_raca = ? WHERE id = ?";
		String sqlFicha = "UPDATE ficha_tecnica SET origem = ?, data_entrada = ?, data_saida = ?, "
				+ "custo_veterinario = ?, cpf_funcionario = ? WHERE id_animal = ?";

		try (Connection c = ConexaoBD.getConexao()) {
			c.setAutoCommit(false);
			try {
				try (PreparedStatement ps = c.prepareStatement(sqlAnimal)) {
					ps.setString(1, a.getNome());
					ps.setString(2, a.getStatus());
					ps.setString(3, a.getGenero());
					ps.setString(4, a.getPorte());
					ps.setDouble(5, a.getPeso());
					ps.setInt(6, a.getIdade());
					ps.setString(7, a.getDescricao());
					ps.setInt(8, a.isPedigree() ? 1 : 0);
					ps.setString(9, a.getLocalizacao());
					ps.setInt(10, a.getRaca().getId());
					ps.setInt(11, a.getId());
					ps.executeUpdate();
				}
				try (PreparedStatement ps = c.prepareStatement(sqlFicha)) {
					FichaTecnica f = a.getFicha();
					ps.setString(1, f.getOrigem());
					ps.setString(2, f.getDataEntrada().toString());
					setData(ps, 3, f.getDataSaida());
					ps.setDouble(4, f.getCustoVeterinario());
					if (f.getFuncionario() == null) {
						ps.setNull(5, Types.VARCHAR);
					} else {
						ps.setString(5, f.getFuncionario().getCpf());
					}
					ps.setInt(6, a.getId());
					ps.executeUpdate();
				}
				c.commit();
			} catch (SQLException ex) {
				c.rollback();
				throw ex;
			}
		}
	}

	// ---------- CONSULTAR ----------

	public Animal buscarPorId(int id) throws SQLException {
		List<Animal> lista = consultar("WHERE a.id = ?", id);
		return lista.isEmpty() ? null : lista.get(0);
	}

	public List<Animal> listarTodos() throws SQLException {
		return consultar("ORDER BY a.id");
	}

	public List<Animal> listarPorStatus(String status) throws SQLException {
		return consultar("WHERE a.status = ? ORDER BY a.id", status);
	}

	public List<Animal> listarPorAdocao(int idAdocao) throws SQLException {
		return consultar("WHERE a.id_adocao = ? ORDER BY a.id", idAdocao);
	}

	private List<Animal> consultar(String filtro, Object... parametros) throws SQLException {
		List<Animal> lista = new ArrayList<>();
		try (Connection c = ConexaoBD.getConexao(); PreparedStatement ps = c.prepareStatement(SELECT + filtro)) {
			for (int i = 0; i < parametros.length; i++) {
				ps.setObject(i + 1, parametros[i]);
			}
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					lista.add(mapear(rs));
				}
			}
		}
		return lista;
	}

	private Animal mapear(ResultSet rs) throws SQLException {
		Animal a = new Animal();
		a.setId(rs.getInt("id"));
		a.setNome(rs.getString("nome"));
		a.setStatus(rs.getString("status"));
		a.setGenero(rs.getString("genero"));
		a.setPorte(rs.getString("porte"));
		a.setPeso(rs.getDouble("peso"));
		a.setIdade(rs.getInt("idade"));
		a.setDescricao(rs.getString("descricao"));
		a.setPedigree(rs.getInt("pedigree") == 1);
		a.setLocalizacao(rs.getString("localizacao"));

		Especie e = new Especie();
		e.setId(rs.getInt("especie_id"));
		e.setNome(rs.getString("especie_nome"));
		Raca r = e.adicionarRaca(rs.getString("raca_nome"));
		r.setId(rs.getInt("raca_id"));
		a.setRaca(r);
		a.setEspecie(e);

		FichaTecnica f = a.getFicha();
		f.setId(rs.getInt("ficha_id"));
		f.setOrigem(rs.getString("origem"));
		f.setDataEntrada(LocalDate.parse(rs.getString("data_entrada")));
		String saida = rs.getString("data_saida");
		if (saida != null) {
			f.setDataSaida(LocalDate.parse(saida));
		}
		f.setCustoVeterinario(rs.getDouble("custo_veterinario"));

		String cpfFuncionario = rs.getString("func_cpf");
		if (cpfFuncionario != null) {
			Funcionario fu = new Funcionario();
			fu.setCpf(cpfFuncionario);
			fu.setNome(rs.getString("func_nome"));
			f.setFuncionario(fu);
		}
		return a;
	}

	private void setData(PreparedStatement ps, int posicao, LocalDate data) throws SQLException {
		if (data == null) {
			ps.setNull(posicao, Types.VARCHAR);
		} else {
			ps.setString(posicao, data.toString());
		}
	}
}
