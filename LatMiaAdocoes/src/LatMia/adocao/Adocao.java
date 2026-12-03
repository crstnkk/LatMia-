package LatMia.adocao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import LatMia.adotante.Adotante;
import LatMia.animal.Animal;

public class Adocao {

	private int id;
	private LocalDate dataAdocao;
	private Adotante adotante;
	private final ArrayList<Animal> animais = new ArrayList<>();

	public void adicionarAnimal(Animal animal) {
		animais.add(animal);
	}

	public List<Animal> getAnimais() {
		return Collections.unmodifiableList(animais);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDate getDataAdocao() {
		return dataAdocao;
	}

	public void setDataAdocao(LocalDate dataAdocao) {
		this.dataAdocao = dataAdocao;
	}

	public Adotante getAdotante() {
		return adotante;
	}

	public void setAdotante(Adotante adotante) {
		this.adotante = adotante;
	}
}