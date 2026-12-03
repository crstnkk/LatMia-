package LatMia.funcionario;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;

public class LoginBO {

	private final FuncionarioDAO funcionarioDAO = new FuncionarioDAO();

	// Devolve o funcionário se login e senha estiverem certos; senão, null
	public Funcionario autenticar(String login, String senha) throws SQLException {
		if (login == null || senha == null) {
			return null;
		}
		Funcionario f = funcionarioDAO.buscarPorLogin(login.trim());
		if (f == null || !f.getSenhaHash().equals(hash(senha))) {
			return null;
		}
		return f;
	}

	// RN06: a senha nunca é guardada em texto puro
	public static String hash(String senha) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] bytes = md.digest(senha.getBytes(StandardCharsets.UTF_8));
			StringBuilder sb = new StringBuilder();
			for (byte b : bytes) {
				sb.append(String.format("%02x", b));
			}
			return sb.toString();
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException(e);
		}
	}
}
