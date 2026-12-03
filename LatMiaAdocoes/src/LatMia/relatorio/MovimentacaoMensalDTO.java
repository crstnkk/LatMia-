package LatMia.relatorio;

public class MovimentacaoMensalDTO {

	private final String mes; 
	private final int entradas;
	private final int saidas;

	public MovimentacaoMensalDTO(String mes, int entradas, int saidas) {
		this.mes = mes;
		this.entradas = entradas;
		this.saidas = saidas;
	}

	public String getMes() {
		return mes;
	}

	public int getEntradas() {
		return entradas;
	}

	public int getSaidas() {
		return saidas;
	}

	@Override
	public String toString() {
		return mes + ": " + entradas + " entradas, " + saidas + " saídas";
	}
}
