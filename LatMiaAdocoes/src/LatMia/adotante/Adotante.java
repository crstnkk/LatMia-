package LatMia.adotante;

import LatMia.pessoa.Pessoa;

public class Adotante extends Pessoa {

	private String endereco;
	private TipoMoradia tipoMoradia;
	
	
	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public TipoMoradia getTipoMoradia() {
		return tipoMoradia;
	}

	public void setTipoMoradia(TipoMoradia tipoMoradia) {
		this.tipoMoradia = tipoMoradia;
	}

	public boolean podeAdotar() {
		if(calcularIdade(getDataNascimento()) >= 18) {
			System.out.println("Pode Adotar");
			return true;
		}else {
			System.out.println("Num pode naum");
			return false;
		}
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Adotante [endereco=");
		builder.append(endereco);
		builder.append(", tipoMoradia=");
		builder.append(tipoMoradia);
		builder.append(", podeAdotar()=");
		builder.append(podeAdotar());
		builder.append(", toString()=");
		builder.append(super.toString());
		builder.append("]");
		return builder.toString();
	}

	
}