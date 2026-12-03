package LatMia.funcionario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import LatMia.banco.ConexaoBD;

public class FuncionarioDAO {

	public void inserir(Funcionario f) throws SQLException {
		String sql = "INSERT INTO funcionario (cpf, nome, telefone, data_nascimento, login, senha_hash) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		try (Connection c = ConexaoBD.getConexao(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, f.getCpf());
			ps.setString(2, f.getNome());
			ps.setString(3, f.getTelefone());
			ps.setString(4, f.getDataNascimento() == null ? null : f.getDataNascimento().toString());
			ps.setString(5, f.getLogin());
			ps.setString(6, f.getSenhaHash());
			ps.executeUpdate();
		}
	}

	public Funcionario buscarPorLogin(String login) throws SQLException {
		String sql = "SELECT * FROM funcionario WHERE login = ?";
		try (Connection c = ConexaoBD.getConexao(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, login);
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()) {
					return null;
				}
				Funcionario f = new Funcionario();
				f.setCpf(rs.getString("cpf"));
				f.setNome(rs.getString("nome"));
				f.setTelefone(rs.getString("telefone"));
				String nasc = rs.getString("data_nascimento");
				if (nasc != null) {
					f.setDataNascimento(LocalDate.parse(nasc));
				}
				f.setLogin(rs.getString("login"));
				f.setSenhaHash(rs.getString("senha_hash"));
				return f;
			}
		}
	}
}
