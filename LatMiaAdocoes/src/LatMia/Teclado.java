package LatMia;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Teclado {

	public static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	private static final DateTimeFormatter ENTRADA_DATA = DateTimeFormatter.ofPattern("d/M/uuuu");

	private static final Scanner scanner = new Scanner(System.in);

	public static String lerTexto(String pergunta) {
		System.out.print(pergunta);
		return scanner.nextLine().trim();
	}

	public static int lerInt(String pergunta) {
		while (true) {
			try {
				return Integer.parseInt(lerTexto(pergunta));
			} catch (NumberFormatException e) {
				System.out.println("Digite um número inteiro.");
			}
		}
	}

	public static double lerDouble(String pergunta) {
		while (true) {
			try {
				return Double.parseDouble(lerTexto(pergunta).replace(',', '.'));
			} catch (NumberFormatException e) {
				System.out.println("Digite um número (ex.: 12,5).");
			}
		}
	}

	public static boolean lerSimNao(String pergunta) {
		while (true) {
			String resposta = lerTexto(pergunta).toLowerCase();
			if (resposta.equals("s")) {
				return true;
			}
			if (resposta.equals("n")) {
				return false;
			}
			System.out.println("Responda s ou n.");
		}
	}

	public static LocalDate lerData(String pergunta) {
		while (true) {
			try {
				return LocalDate.parse(lerTexto(pergunta), ENTRADA_DATA);
			} catch (DateTimeParseException e) {
				System.out.println("Data inválida. Use dd/mm/aaaa.");
			}
		}
	}

	public static void pausar() {
		System.out.print("\nPressione ENTER para continuar...");
		scanner.nextLine();
	}
}