package LatMia;

import java.io.IOException;
import java.sql.SQLException;
import java.util.NoSuchElementException;

import LatMia.banco.CriarBanco;

public class main {

	public static void main(String[] args) {
		try {
			CriarBanco.criarSeNecessario();
			MenuAdotante.abrir();
		} catch (NoSuchElementException e) {
			System.out.println("\nEntrada encerrada.");
		} catch (IOException | SQLException e) {
			System.out.println("Não foi possível preparar o banco de dados: " + e.getMessage());
		}
	}
}
