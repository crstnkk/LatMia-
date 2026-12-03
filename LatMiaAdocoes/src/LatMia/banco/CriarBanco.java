package LatMia.banco;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CriarBanco {

	private static final Path SCRIPT = Paths.get("banco", "abrigo.sql");

	public static void main(String[] args) throws IOException, SQLException {
		recriar();
		System.out.println("Banco recriado e populado com os dados padrão.");
	}

	public static void criarSeNecessario() throws IOException, SQLException {
		if (!tabelaExiste("animal")) {
			recriar();
		}
	}

	public static void recriar() throws IOException, SQLException {
		Files.createDirectories(SCRIPT.getParent());

		StringBuilder sql = new StringBuilder();
		for (String linha : Files.readAllLines(SCRIPT, StandardCharsets.UTF_8)) {
			if (!linha.trim().startsWith("--")) {
				sql.append(linha).append("\n");
			}
		}

		try (Connection c = ConexaoBD.getConexao(); Statement st = c.createStatement()) {
			for (String comando : sql.toString().split(";")) {
				if (!comando.trim().isEmpty()) {
					st.execute(comando);
				}
			}
		}
	}

	private static boolean tabelaExiste(String nome) throws SQLException {
		String sql = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = ?";
		try (Connection c = ConexaoBD.getConexao(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, nome);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}
}