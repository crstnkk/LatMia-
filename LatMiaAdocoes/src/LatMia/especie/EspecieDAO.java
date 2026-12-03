package LatMia.especie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import LatMia.banco.ConexaoBD;

// Cuida de Especie e de suas Racas (composição: a raça só existe dentro da espécie)
public class EspecieDAO {

	public Especie inserir(Especie e) throws SQLException {
		String sql = "INSERT INTO especie (nome) VALUES (?)";
		try (Connection c = ConexaoBD.getConexao();
				PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, e.getNome());
			ps.executeUpdate();
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					e.setId(rs.getInt(1));
				}
			}
		}
		return e;
	}

	// A raça é criada pela espécie (adicionarRaca) e depois gravada no banco
	public Raca inserirRaca(Especie e, String nomeRaca) throws SQLException {
		Raca r = e.adicionarRaca(nomeRaca);
		String sql = "INSERT INTO raca (nome, id_especie) VALUES (?, ?)";
		try (Connection c = ConexaoBD.getConexao();
				PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, nomeRaca);
			ps.setInt(2, e.getId());
			ps.executeUpdate();
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					r.setId(rs.getInt(1));
				}
			}
		}
		return r;
	}

	public Especie buscarPorNome(String nome) throws SQLException {
		String sql = "SELECT id, nome FROM especie WHERE LOWER(nome) = LOWER(?)";
		try (Connection c = ConexaoBD.getConexao(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, nome);
			Especie e = null;
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					e = mapear(rs);
				}
			}
			if (e != null) {
				carregarRacas(c, e);
			}
			return e;
		}
	}

	public Especie buscarPorId(int id) throws SQLException {
		String sql = "SELECT id, nome FROM especie WHERE id = ?";
		try (Connection c = ConexaoBD.getConexao(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, id);
			Especie e = null;
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					e = mapear(rs);
				}
			}
			if (e != null) {
				carregarRacas(c, e);
			}
			return e;
		}
	}

	public List<Especie> listar() throws SQLException {
		List<Especie> lista = new ArrayList<>();
		try (Connection c = ConexaoBD.getConexao();
				PreparedStatement ps = c.prepareStatement("SELECT id, nome FROM especie ORDER BY nome");
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				lista.add(mapear(rs));
			}
			for (Especie e : lista) {
				carregarRacas(c, e);
			}
		}
		return lista;
	}

	private Especie mapear(ResultSet rs) throws SQLException {
		Especie e = new Especie();
		e.setId(rs.getInt("id"));
		e.setNome(rs.getString("nome"));
		return e;
	}

	private void carregarRacas(Connection c, Especie e) throws SQLException {
		String sql = "SELECT id, nome FROM raca WHERE id_especie = ? ORDER BY nome";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, e.getId());
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Raca r = e.adicionarRaca(rs.getString("nome"));
					r.setId(rs.getInt("id"));
				}
			}
		}
	}
}
