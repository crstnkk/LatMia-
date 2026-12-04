package LatMia;

import java.sql.SQLException;
import java.util.List;

import LatMia.adocao.Adocao;
import LatMia.adocao.AdocaoBO;
import LatMia.adotante.AdotanteBO;
import LatMia.animal.Animal;
import LatMia.animal.AnimalBO;
import LatMia.animal.FichaTecnica;

public class MenuAdotante {

	private static final AnimalBO animalBO = new AnimalBO();
	private static final AdotanteBO adotanteBO = new AdotanteBO();
	private static final AdocaoBO adocaoBO = new AdocaoBO();

	public static void abrir() {
		while (true) {
			mostrarAscii();
			System.out.println("\n  ===== ABRIGO LatMia® =====");
			System.out.println("1 - Ver animais disponíveis para adoção");
			System.out.println("2 - Entrar como funcionário");
			System.out.println("0 - Sair");
			int opcao = Teclado.lerInt("Escolha: ");

			if (opcao == 0) {
				System.out.println("Até logo!");
				return;
			}

			try {
				switch (opcao) {
				case 1 -> verAnimais();
				case 2 -> MenuFuncionario.entrar();
				default -> System.out.println("Opção inválida.");
				}
			} catch (SQLException e) {
				System.out.println("Erro no banco de dados: " + e.getMessage());
			}
			Teclado.pausar();
		}
	}

	private static void verAnimais() throws SQLException {
		List<Animal> animais = animalBO.listarDisponiveis();
		if (animais.isEmpty()) {
			System.out.println("\nNenhum animal disponível no momento.");
			return;
		}

		System.out.println("\n--- ANIMAIS DISPONÍVEIS PARA ADOÇÃO ---");
		for (Animal a : animais) {
			System.out.println("#" + a.getId() + " " + a.getNome() + " | " + a.getEspecie().getNome() + " / "
					+ a.getRaca().getNome() + " | " + a.getPorte() + " | " + a.getIdade() + " ano(s)");
		}

		while (true) {
			int codigo = Teclado.lerInt("\nCódigo do animal para ver os detalhes (0 para voltar): ");
			if (codigo == 0) {
				return;
			}
			Animal escolhido = procurar(animais, codigo);
			if (escolhido == null) {
				System.out.println("Esse código não está na lista.");
				continue;
			}

			mostrarDetalhes(escolhido);
			if (Teclado.lerSimNao("\nDeseja adotar " + escolhido.getNome() + "? (s/n): ") && adotar(escolhido)) {
				return;
			}
		}
	}

	private static boolean adotar(Animal animal) throws SQLException {
		try {
			String cpf = Teclado.lerTexto("Seu CPF: ");
			if (adotanteBO.buscarPorCpf(cpf) == null) {
				MenuFuncionario.cadastrarAdotante(cpf);
			}
			Adocao adocao = adocaoBO.registrar(cpf, List.of(animal.getId()));
			System.out.println("\nAdoção registrada com o código " + adocao.getId() + ". Parabéns, " + animal.getNome()
					+ " agora tem um lar!");
			return true;
		} catch (IllegalArgumentException e) {
			System.out.println("Atenção: " + e.getMessage());
			return false;
		}
	}

	private static Animal procurar(List<Animal> animais, int codigo) {
		for (Animal a : animais) {
			if (a.getId() == codigo) {
				return a;
			}
		}
		return null;
	}

	private static void mostrarDetalhes(Animal a) {
		FichaTecnica ficha = a.getFicha();
		System.out.println("\n===== " + a.getNome() + " (#" + a.getId() + ") =====");
		System.out.println("Espécie:        " + a.getEspecie().getNome());
		System.out.println("Raça:           " + a.getRaca().getNome());
		System.out.println("Gênero:         " + a.getGenero());
		System.out.println("Porte:          " + a.getPorte());
		System.out.println("Peso:           " + a.getPeso() + " kg");
		System.out.println("Idade:          " + a.getIdade() + " ano(s)");
		System.out.println("Pedigree:       " + (a.isPedigree() ? "sim" : "não"));
		System.out.println("Localização:    " + a.getLocalizacao());
		System.out.println("Descrição:      " + a.getDescricao());
		System.out.println("Origem:         " + ficha.getOrigem());
		System.out.println("Entrou em:      " + ficha.getDataEntrada().format(Teclado.FORMATO_DATA));
		System.out.println("Dias no abrigo: " + ficha.calcularEstadia());
		System.out.println("Custo vet.:     R$ " + String.format("%.2f", ficha.getCustoVeterinario()));
	}
	public static void mostrarAscii() {
		
		System.out.println("                        ");
		System.out.println("          @@@  @@@      ");
		System.out.println("         @@@@  @@@@     ");
		System.out.println("      @  @@@@  @@@@  @  ");
		System.out.println("     @@@@          @@@@ ");
		System.out.println("     @@@@   @@@@   @@@@ ");
		System.out.println("          @@@@@@@@      ");
		System.out.println("       @@@@@@@@@@@@@@   ");
		System.out.println("       @@@@@@@@@@@@@@   ");
		System.out.println("       @@@@@@  @@@@@@   ");
	}
}