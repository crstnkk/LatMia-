package LatMia.animal;

import LatMia.especie.Especie;
import LatMia.especie.Raca;

public class Animal {

	private int id;
	private String nome;
	private String status;
	private String genero;
	private String porte;
	private double peso;
	private int idade;
	private String descricao;
	private boolean pedigree;
	private String localizacao;
	private Raca raca;
	private Especie especie;
	private final FichaTecnica ficha;

	public Animal() {
		this.ficha = new FichaTecnica();
	}

	public FichaTecnica getFicha() {
		return ficha;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getPorte() {
		return porte;
	}

	public void setPorte(String porte) {
		this.porte = porte;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public boolean isPedigree() {
		return pedigree;
	}

	public void setPedigree(boolean pedigree) {
		this.pedigree = pedigree;
	}

	public String getLocalizacao() {
		return localizacao;
	}

	public void setLocalizacao(String localizacao) {
		this.localizacao = localizacao;
	}

	public Raca getRaca() {
		return raca;
	}

	public void setRaca(Raca raca) {
		this.raca = raca;
	}
	
	public Especie getEspecie() {
		return especie;
	}

	public void setEspecie(Especie especie) {
		this.especie = especie;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Animal [id=");
		builder.append(id);
		builder.append(", nome=");
		builder.append(nome);
		builder.append(", status=");
		builder.append(status);
		builder.append(", genero=");
		builder.append(genero);
		builder.append(", porte=");
		builder.append(porte);
		builder.append(", peso=");
		builder.append(peso);
		builder.append(", idade=");
		builder.append(idade);
		builder.append(", descricao=");
		builder.append(descricao);
		builder.append(", pedigree=");
		builder.append(pedigree);
		builder.append(", localizacao=");
		builder.append(localizacao);
		builder.append(", raca=");
		builder.append(raca);
		builder.append(", especie=");
		builder.append(especie);
		builder.append("]");
		return builder.toString();
	}

	
}
