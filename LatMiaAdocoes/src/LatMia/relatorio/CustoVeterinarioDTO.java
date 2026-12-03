package LatMia.relatorio;

public class CustoVeterinarioDTO {

	private final int idAnimal;
	private final String nomeAnimal;
	private final double custoTotal;

	public CustoVeterinarioDTO(int idAnimal, String nomeAnimal, double custoTotal) {
		this.idAnimal = idAnimal;
		this.nomeAnimal = nomeAnimal;
		this.custoTotal = custoTotal;
	}

	public int getIdAnimal() {
		return idAnimal;
	}

	public String getNomeAnimal() {
		return nomeAnimal;
	}

	public double getCustoTotal() {
		return custoTotal;
	}

	@Override
	public String toString() {
		return String.format("%d - %s: R$ %.2f", idAnimal, nomeAnimal, custoTotal);
	}
}
