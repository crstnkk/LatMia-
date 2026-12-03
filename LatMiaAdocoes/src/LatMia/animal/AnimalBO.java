package LatMia.animal;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import LatMia.especie.Especie;
import LatMia.especie.EspecieDAO;
import LatMia.especie.Raca;
import LatMia.funcionario.Funcionario;

// Regras de negócio do animal. Erros de regra viram IllegalArgumentException (com a mensagem pronta).
public class AnimalBO {

	private final AnimalDAO animalDAO = new AnimalDAO();
	private final EspecieDAO especieDAO = new EspecieDAO();

	public Animal cadastrar(String nome, String nomeEspecie, String nomeRaca, String genero, String porte,
			double peso, int idade, String descricao, boolean pedigree, String localizacao, String origem,
			Funcionario funcionario) throws SQLException {

		exigirTexto(nome, "O nome");
		exigirTexto(nomeEspecie, "A espécie");
		exigirTexto(nomeRaca, "A raça");
		if (peso <= 0) {
			throw new IllegalArgumentException("O peso deve ser maior que zero.");
		}
		if (idade < 0) {
			throw new IllegalArgumentException("A idade não pode ser negativa.");
		}

		Raca raca = obterRaca(nomeEspecie.trim(), nomeRaca.trim());

		Animal a = new Animal();
		a.setNome(nome.trim());
		a.setStatus("DISPONIVEL");
		a.setGenero(genero);
		a.setPorte(porte);
		a.setPeso(peso);
		a.setIdade(idade);
		a.setDescricao(descricao);
		a.setPedigree(pedigree);
		a.setLocalizacao(localizacao);
		a.setRaca(raca);
		a.setEspecie(raca.getEspecie());

		a.getFicha().setOrigem(origem);
		a.getFicha().setDataEntrada(LocalDate.now());
		a.getFicha().setFuncionario(funcionario);

		animalDAO.inserir(a);
		return a;
	}

	// Reaproveita a espécie e a raça se já existirem; senão cria (a raça nasce pela espécie)
	private Raca obterRaca(String nomeEspecie, String nomeRaca) throws SQLException {
		Especie especie = especieDAO.buscarPorNome(nomeEspecie);
		if (especie == null) {
			especie = new Especie();
			especie.setNome(nomeEspecie);
			especieDAO.inserir(especie);
		}
		for (Raca r : especie.getRacas()) {
			if (r.getNome().equalsIgnoreCase(nomeRaca)) {
				return r;
			}
		}
		return especieDAO.inserirRaca(especie, nomeRaca);
	}

	public List<Animal> listarDisponiveis() throws SQLException {
		return animalDAO.listarPorStatus("DISPONIVEL");
	}

	public List<Animal> listarTodos() throws SQLException {
		return animalDAO.listarTodos();
	}

	public Animal buscarPorId(int id) throws SQLException {
		return animalDAO.buscarPorId(id);
	}

	// Edita só os dados do animal; espécie e raça não mudam por aqui
	public void editar(Animal a) throws SQLException {
		exigirTexto(a.getNome(), "O nome");
		if (a.getPeso() <= 0) {
			throw new IllegalArgumentException("O peso deve ser maior que zero.");
		}
		animalDAO.atualizar(a);
	}

	// RN02: animal não é excluído, só inativado
	public void inativar(int id) throws SQLException {
		Animal a = buscarExistente(id);
		if (a.getStatus().equals("ADOTADO")) {
			throw new IllegalArgumentException("Animal adotado não pode ser inativado.");
		}
		a.setStatus("INATIVO");
		animalDAO.atualizar(a);
	}

	// RF05 e RN04: soma ao custo do animal; valor negativo é recusado pela própria ficha
	public void registrarCusto(int id, double valor) throws SQLException {
		Animal a = buscarExistente(id);
		if (a.getStatus().equals("ADOTADO")) {
			throw new IllegalArgumentException("Animal já adotado: não é possível registrar novos custos.");
		}
		a.getFicha().adicionarCusto(valor);
		animalDAO.atualizar(a);
	}

	private Animal buscarExistente(int id) throws SQLException {
		Animal a = animalDAO.buscarPorId(id);
		if (a == null) {
			throw new IllegalArgumentException("Animal não encontrado.");
		}
		return a;
	}

	private void exigirTexto(String texto, String campo) {
		if (texto == null || texto.trim().isEmpty()) {
			throw new IllegalArgumentException(campo + " é obrigatório.");
		}
	}
}
