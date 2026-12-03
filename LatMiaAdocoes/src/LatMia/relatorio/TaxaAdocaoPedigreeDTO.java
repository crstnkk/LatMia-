package LatMia.relatorio;

public class TaxaAdocaoPedigreeDTO {

	private final boolean pedigree;
	private final int total;
	private final int adotados;

	public TaxaAdocaoPedigreeDTO(boolean pedigree, int total, int adotados) {
		this.pedigree = pedigree;
		this.total = total;
		this.adotados = adotados;
	}

	public boolean isPedigree() {
		return pedigree;
	}

	public int getTotal() {
		return total;
	}

	public int getAdotados() {
		return adotados;
	}

	public double getTaxa() {
		return total == 0 ? 0 : adotados * 100.0 / total;
	}

	@Override
	public String toString() {
		return String.format("%s: %d de %d adotados (%.1f%%)",
				pedigree ? "Com pedigree" : "Sem pedigree", adotados, total, getTaxa());
	}
}
