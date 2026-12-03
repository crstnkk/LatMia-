package LatMia.adotante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import LatMia.banco.ConexaoBD;

public class AdotanteDAO {

	public void inserir(Adotante a) throws SQLException {
		String sql = "INSERT INTO adotante (cpf, nome, telefone, data_nascimento, endereco, tipo_moradia) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		try (Connection c = ConexaoBD.getConexao(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, a.getCpf());
			ps.setString(2, a.getNome());
			ps.setString(3, a.getTelefone());
			ps.setString(4, a.getDataNascimento().toString());
			ps.setString(5, a.getEndereco());
			ps.setString(6, a.getTipoMoradia().name());
			ps.executeUpdate();
		}
	}

	public void atualizar(Adotante a) throws SQLException {
		String sql = "UPDATE adotante SET nome = ?, telefone = ?, data_nascimento = ?, endereco = ?, "
				+ "tipo_moradia = ? WHERE cpf = ?";
		try (Connection c = ConexaoBD.getConexao(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, a.getNome());
			ps.setString(2, a.getTelefone());
			ps.setString(3, a.getDataNascimento().toString());
			ps.setString(4, a.getEndereco());
			ps.setString(5, a.getTipoMoradia().name());
			ps.setString(6, a.getCpf());
			ps.executeUpdate();
		}
	}

	public Adotante buscarPorCpf(String cpf) throws SQLException {
		String sql = "SELECT * FROM adotante WHERE cpf = ?";
		try (Connection c = ConexaoBD.getConexao(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, cpf);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? mapear(rs) : null;
			}
		}
	}

	public List<Adotante> listar() throws SQLException {
		List<Adotante> lista = new ArrayList<>();
		try (Connection c = ConexaoBD.getConexao();
				PreparedStatement ps = c.prepareStatement("SELECT * FROM adotante ORDER BY nome");
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				lista.add(mapear(rs));
			}
		}
		return lista;
	}

	private Adotante mapear(ResultSet rs) throws SQLException {
		Adotante a = new Adotante();
		a.setCpf(rs.getString("cpf"));
		a.setNome(rs.getString("nome"));
		a.setTelefone(rs.getString("telefone"));
		a.setDataNascimento(LocalDate.parse(rs.getString("data_nascimento")));
		a.setEndereco(rs.getString("endereco"));
		a.setTipoMoradia(TipoMoradia.valueOf(rs.getString("tipo_moradia")));
		return a;
	}
}
