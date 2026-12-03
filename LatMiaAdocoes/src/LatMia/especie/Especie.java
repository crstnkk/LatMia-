package LatMia.especie;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Especie {

	private int id;
	private String nome;
	private final ArrayList<Raca> racas = new ArrayList<>();

	public Raca adicionarRaca(String nomeRaca) {
		Raca raca = new Raca(nomeRaca, this);
		racas.add(raca);
		return raca;
	}

	public List<Raca> getRacas() {
		return Collections.unmodifiableList(racas);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
}