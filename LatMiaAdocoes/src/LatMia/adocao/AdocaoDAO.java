package LatMia.adocao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import LatMia.adotante.AdotanteDAO;
import LatMia.animal.Animal;
import LatMia.animal.AnimalDAO;
import LatMia.banco.ConexaoBD;

public class AdocaoDAO {

	public void inserir(Adocao adocao) throws SQLException {
		try (Connection c = ConexaoBD.getConexao()) {
			c.setAutoCommit(false);
			try {
				String sqlAdocao = "INSERT INTO adocao (data_adocao, cpf_adotante) VALUES (?, ?)";
				try (PreparedStatement ps = c.prepareStatement(sqlAdocao, Statement.RETURN_GENERATED_KEYS)) {
					ps.setString(1, adocao.getDataAdocao().toString());
					ps.setString(2, adocao.getAdotante().getCpf());
					ps.executeUpdate();
					try (ResultSet rs = ps.getGeneratedKeys()) {
						rs.next();
						adocao.setId(rs.getInt(1));
					}
				}

				for (Animal a : adocao.getAnimais()) {
					String sqlAnimal = "UPDATE animal SET id_adocao = ?, status = 'ADOTADO' WHERE id = ?";
					try (PreparedStatement ps = c.prepareStatement(sqlAnimal)) {
						ps.setInt(1, adocao.getId());
						ps.setInt(2, a.getId());
						ps.executeUpdate();
					}
					String sqlFicha = "UPDATE ficha_tecnica SET data_saida = ? WHERE id_animal = ?";
					try (PreparedStatement ps = c.prepareStatement(sqlFicha)) {
						ps.setString(1, adocao.getDataAdocao().toString());
						ps.setInt(2, a.getId());
						ps.executeUpdate();
					}
				}
				c.commit();
			} catch (SQLException ex) {
				c.rollback();
				throw ex;
			}
		}

		for (Animal a : adocao.getAnimais()) {
			a.setStatus("ADOTADO");
			a.getFicha().setDataSaida(adocao.getDataAdocao());
		}
	}

	public List<Adocao> listar() throws SQLException {
		List<Integer> ids = new ArrayList<>();
		List<String> datas = new ArrayList<>();
		List<String> cpfs = new ArrayList<>();

		try (Connection c = ConexaoBD.getConexao();
				PreparedStatement ps = c.prepareStatement("SELECT id, data_adocao, cpf_adotante FROM adocao ORDER BY id");
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				ids.add(rs.getInt("id"));
				datas.add(rs.getString("data_adocao"));
				cpfs.add(rs.getString("cpf_adotante"));
			}
		}

		AdotanteDAO adotanteDAO = new AdotanteDAO();
		AnimalDAO animalDAO = new AnimalDAO();
		List<Adocao> lista = new ArrayList<>();
		for (int i = 0; i < ids.size(); i++) {
			Adocao adocao = new Adocao();
			adocao.setId(ids.get(i));
			adocao.setDataAdocao(LocalDate.parse(datas.get(i)));
			adocao.setAdotante(adotanteDAO.buscarPorCpf(cpfs.get(i)));
			for (Animal a : animalDAO.listarPorAdocao(ids.get(i))) {
				adocao.adicionarAnimal(a);
			}
			lista.add(adocao);
		}
		return lista;
	}
}
