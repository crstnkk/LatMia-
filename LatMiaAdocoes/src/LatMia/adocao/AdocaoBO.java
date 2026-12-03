package LatMia.adocao;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import LatMia.adotante.Adotante;
import LatMia.adotante.AdotanteDAO;
import LatMia.animal.Animal;
import LatMia.animal.AnimalDAO;
import LatMia.pessoa.Pessoa;

public class AdocaoBO {

	private final AdocaoDAO adocaoDAO = new AdocaoDAO();
	private final AdotanteDAO adotanteDAO = new AdotanteDAO();
	private final AnimalDAO animalDAO = new AnimalDAO();

	public Adocao registrar(String cpfAdotante, List<Integer> idsAnimais) throws SQLException {
		Adotante adotante = adotanteDAO.buscarPorCpf(cpfAdotante.replaceAll("\\D", ""));
		if (adotante == null) {
			throw new IllegalArgumentException("Adotante não encontrado. Cadastre primeiro.");
		}
		if (Pessoa.calcularIdade(adotante.getDataNascimento()) < 18) {
			throw new IllegalArgumentException("O adotante precisa ter 18 anos ou mais.");
		}
		if (idsAnimais == null || idsAnimais.isEmpty()) {
			throw new IllegalArgumentException("Escolha pelo menos um animal.");
		}

		Adocao adocao = new Adocao();
		adocao.setAdotante(adotante);
		adocao.setDataAdocao(LocalDate.now());

		Set<Integer> jaEscolhidos = new HashSet<>();
		for (int id : idsAnimais) {
			if (!jaEscolhidos.add(id)) {
				throw new IllegalArgumentException("O animal " + id + " foi escolhido duas vezes.");
			}
			Animal a = animalDAO.buscarPorId(id);
			if (a == null) {
				throw new IllegalArgumentException("Animal " + id + " não encontrado.");
			}
			if (!a.getStatus().equals("DISPONIVEL")) {
				throw new IllegalArgumentException(a.getNome() + " não está disponível para adoção.");
			}
			adocao.adicionarAnimal(a);
		}

		adocaoDAO.inserir(adocao);
		return adocao;
	}

	public List<Adocao> listar() throws SQLException {
		return adocaoDAO.listar();
	}
}
