package LatMia.banco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoBD {

	private static final String URL = "jdbc:sqlite:banco/abrigo.db";

	public static Connection getConexao() throws SQLException {
		Connection c = DriverManager.getConnection(URL);
		try (Statement st = c.createStatement()) {
			st.execute("PRAGMA foreign_keys = ON"); // só o SQLite precisa deste comando
		}
		return c;
	}
}
