package LatMia.especie;

public class Raca {

	private int id;
	private String nome;
	private final Especie especie;

	Raca(String nome, Especie especie) {
		this.nome = nome;
		this.especie = especie;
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

	// Sem setEspecie(): a raça pertence a uma espécie desde que nasce
	public Especie getEspecie() {
		return especie;
	}
}