package LatMia;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import LatMia.adocao.Adocao;
import LatMia.adocao.AdocaoBO;
import LatMia.adotante.Adotante;
import LatMia.adotante.AdotanteBO;
import LatMia.adotante.TipoMoradia;
import LatMia.animal.Animal;
import LatMia.animal.AnimalBO;
import LatMia.funcionario.Funcionario;
import LatMia.funcionario.LoginBO;
import LatMia.relatorio.GraficosGoogle;
import LatMia.relatorio.RelatorioBO;

public class MenuFuncionario {

	private static final LoginBO loginBO = new LoginBO();
	private static final AnimalBO animalBO = new AnimalBO();
	private static final AdotanteBO adotanteBO = new AdotanteBO();
	private static final AdocaoBO adocaoBO = new AdocaoBO();
	private static final RelatorioBO relatorioBO = new RelatorioBO();

	private static Funcionario logado;

	public static void entrar() throws SQLException {
		System.out.println("\n--- LOGIN DO FUNCIONÁRIO (deixe o login em branco para voltar) ---");
		for (int tentativa = 1; tentativa <= 3; tentativa++) {
			String login = Teclado.lerTexto("Login: ");
			if (login.isEmpty()) {
				return;
			}
			String senha = Teclado.lerTexto("Senha: ");

			logado = loginBO.autenticar(login, senha);
			if (logado != null) {
				System.out.println("\nBem-vindo(a), " + logado.getNome() + "!");
				abrirMenu();
				return;
			}
			System.out.println("Login ou senha incorretos.");
		}
		System.out.println("Número máximo de tentativas atingido.");
	}

	private static void abrirMenu() {
		while (true) {
			System.out.println("\n===== ÁREA DO FUNCIONÁRIO =====");
			System.out.println("1 - Cadastrar animal");
			System.out.println("2 - Listar animais");
			System.out.println("3 - Registrar custo veterinário");
			System.out.println("4 - Inativar animal");
			System.out.println("5 - Registrar adoção");
			System.out.println("6 - Listar adoções");
			System.out.println("7 - Relatórios");
			System.out.println("0 - Sair da área do funcionário");
			int opcao = Teclado.lerInt("Escolha: ");

			if (opcao == 0) {
				logado = null;
				System.out.println("Você saiu da área do funcionário.");
				return;
			}

			try {
				switch (opcao) {
				case 1 -> cadastrarAnimal();
				case 2 -> listarAnimais(animalBO.listarTodos());
				case 3 -> registrarCusto();
				case 4 -> inativarAnimal();
				case 5 -> registrarAdocao();
				case 6 -> listarAdocoes();
				case 7 -> menuRelatorios();
				default -> System.out.println("Opção inválida.");
				}
			} catch (IllegalArgumentException e) {
				System.out.println("Atenção: " + e.getMessage()); 
			} catch (SQLException e) {
				System.out.println("Erro no banco de dados: " + e.getMessage());
			}
			Teclado.pausar();
		}
	}

	// ---------------------------------------------------------------- animais

	private static void cadastrarAnimal() throws SQLException {
		System.out.println("\n--- CADASTRAR ANIMAL ---");
		String nome = Teclado.lerTexto("Nome: ");
		String especie = Teclado.lerTexto("Espécie (ex.: Cachorro, Gato): ");
		String raca = Teclado.lerTexto("Raça (ex.: Poodle, SRD): ");
		String genero = Teclado.lerTexto("Gênero (Macho/Fêmea): ");
		String porte = Teclado.lerTexto("Porte (Pequeno/Médio/Grande): ");
		double peso = Teclado.lerDouble("Peso (kg): ");
		int idade = Teclado.lerInt("Idade (anos): ");
		String descricao = Teclado.lerTexto("Descrição: ");
		boolean pedigree = Teclado.lerSimNao("Tem pedigree? (s/n): ");
		String localizacao = Teclado.lerTexto("Localização no abrigo: ");
		String origem = Teclado.lerTexto("Origem (resgate, doação...): ");

		Animal a = animalBO.cadastrar(nome, especie, raca, genero, porte, peso, idade, descricao, pedigree,
				localizacao, origem, logado);
		System.out.println("Animal cadastrado com o código " + a.getId() + ".");
	}

	private static void listarAnimais(List<Animal> animais) {
		if (animais.isEmpty()) {
			System.out.println("Nenhum animal encontrado.");
		}
		for (Animal a : animais) {
			System.out.println(String.format("#%d %s (%s / %s) - %s | %s | %.1f kg | %d ano(s) | custo vet.: R$ %.2f",
					a.getId(), a.getNome(), a.getEspecie().getNome(), a.getRaca().getNome(), a.getStatus(),
					a.getPorte(), a.getPeso(), a.getIdade(), a.getFicha().getCustoVeterinario()));
		}
	}

	private static void registrarCusto() throws SQLException {
		int codigo = Teclado.lerInt("Código do animal: ");
		double valor = Teclado.lerDouble("Valor do custo (R$): ");
		animalBO.registrarCusto(codigo, valor);
		System.out.println("Custo registrado.");
	}

	private static void inativarAnimal() throws SQLException {
		int codigo = Teclado.lerInt("Código do animal: ");
		animalBO.inativar(codigo);
		System.out.println("Animal inativado.");
	}

	// ---------------------------------------------------------------- adoções

	private static void registrarAdocao() throws SQLException {
		System.out.println("\n--- REGISTRAR ADOÇÃO ---");
		List<Animal> disponiveis = animalBO.listarDisponiveis();
		if (disponiveis.isEmpty()) {
			System.out.println("Não há animais disponíveis para adoção.");
			return;
		}

		String cpf = Teclado.lerTexto("CPF do adotante: ");
		if (adotanteBO.buscarPorCpf(cpf) == null) {
			cadastrarAdotante(cpf);
		}

		System.out.println("Animais disponíveis:");
		listarAnimais(disponiveis);
		String texto = Teclado.lerTexto("Códigos dos animais (separados por vírgula): ");

		List<Integer> codigos = new ArrayList<>();
		try {
			for (String parte : texto.split(",")) {
				codigos.add(Integer.parseInt(parte.trim()));
			}
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Digite só números separados por vírgula (ex.: 1, 5).");
		}

		Adocao adocao = adocaoBO.registrar(cpf, codigos);
		System.out.println("Adoção registrada com o código " + adocao.getId() + ".");
	}

	private static void cadastrarAdotante(String cpf) throws SQLException {
		System.out.println("CPF não cadastrado. Informe os dados do adotante:");
		Adotante a = new Adotante();
		a.setCpf(cpf);
		a.setNome(Teclado.lerTexto("Nome: "));
		a.setTelefone(Teclado.lerTexto("Telefone: "));
		a.setDataNascimento(Teclado.lerData("Data de nascimento (dd/mm/aaaa): "));
		a.setEndereco(Teclado.lerTexto("Endereço: "));

		int moradia = 0;
		while (moradia != 1 && moradia != 2) {
			moradia = Teclado.lerInt("Moradia (1 - Casa, 2 - Apartamento): ");
		}
		a.setTipoMoradia(moradia == 1 ? TipoMoradia.CASA : TipoMoradia.APARTAMENTO);

		adotanteBO.cadastrar(a);
		System.out.println("Adotante cadastrado.");
	}

	private static void listarAdocoes() throws SQLException {
		List<Adocao> adocoes = adocaoBO.listar();
		if (adocoes.isEmpty()) {
			System.out.println("Nenhuma adoção registrada.");
		}
		for (Adocao adocao : adocoes) {
			System.out.println("Adoção #" + adocao.getId() + " em " + adocao.getDataAdocao().format(Teclado.FORMATO_DATA)
					+ " - adotante: " + adocao.getAdotante().getNome());
			for (Animal a : adocao.getAnimais()) {
				System.out.println("    " + a.getNome() + " (#" + a.getId() + ")");
			}
		}
	}

	// -------------------------------------------------------------- relatórios

	private static void menuRelatorios() throws SQLException {
		System.out.println("\n--- RELATÓRIOS ---");
		System.out.println("1 - Taxa de adoção por pedigree");
		System.out.println("2 - Tempo médio de estadia");
		System.out.println("3 - Custo veterinário por animal");
		System.out.println("4 - Entradas e saídas por mês");
		int opcao = Teclado.lerInt("Escolha: ");

		switch (opcao) {
		case 1 -> GraficosGoogle.taxaAdocaoPorPedigree(relatorioBO.taxaAdocaoPorPedigree());
		case 2 -> GraficosGoogle.tempoMedioEstadia(relatorioBO.tempoMedioEstadia());
		case 3 -> GraficosGoogle.custoPorAnimal(relatorioBO.custoPorAnimal());
		case 4 -> GraficosGoogle.movimentacaoMensal(relatorioBO.movimentacaoMensal());
		default -> System.out.println("Opção inválida.");
		}
	}
}