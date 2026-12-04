package LatMia.adotante;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import LatMia.pessoa.Pessoa;

public class AdotanteBO {

	private final AdotanteDAO adotanteDAO = new AdotanteDAO();

	public void cadastrar(Adotante a) throws SQLException {
		if (a.getNome() == null || a.getNome().trim().isEmpty()) {
			throw new IllegalArgumentException("O nome é obrigatório.");
		}

		String cpf = a.getCpf() == null ? "" : a.getCpf().replaceAll("\\D", "");
		if (cpf.isEmpty()) {
			throw new IllegalArgumentException("O CPF é obrigatório.");
		}
		a.setCpf(cpf);

		if (a.getDataNascimento() == null || a.getDataNascimento().isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("Data de nascimento inválida.");
		}
		if (Pessoa.calcularIdade(a.getDataNascimento()) < 18) {
			throw new IllegalArgumentException("O adotante precisa ter 18 anos ou mais.");
		}
		if (a.getTipoMoradia() == null) {
			throw new IllegalArgumentException("Informe o tipo de moradia.");
		}
		if (adotanteDAO.buscarPorCpf(cpf) != null) {
			throw new IllegalArgumentException("Já existe um adotante com esse CPF.");
		}

		adotanteDAO.inserir(a);
	}

	public Adotante buscarPorCpf(String cpf) throws SQLException {
		return adotanteDAO.buscarPorCpf(cpf.replaceAll("\\D", ""));
	}

	public List<Adotante> listar() throws SQLException {
		return adotanteDAO.listar();
	}
}