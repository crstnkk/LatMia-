package LatMia.relatorio;

public class TempoMedioEstadiaDTO {

	private final double diasMedios;
	private final int animaisConsiderados;

	public TempoMedioEstadiaDTO(double diasMedios, int animaisConsiderados) {
		this.diasMedios = diasMedios;
		this.animaisConsiderados = animaisConsiderados;
	}

	public double getDiasMedios() {
		return diasMedios;
	}

	public int getAnimaisConsiderados() {
		return animaisConsiderados;
	}

	@Override
	public String toString() {
		return String.format("Tempo médio de estadia: %.1f dias (%d animais que já saíram)",
				diasMedios, animaisConsiderados);
	}
}
