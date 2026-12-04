package LatMia.relatorio;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Locale;

public class GraficosGoogle {

	public static void taxaAdocaoPorPedigree(List<TaxaAdocaoPedigreeDTO> lista) {
		String dados = "['Grupo','Total','Adotados']";
		for (TaxaAdocaoPedigreeDTO t : lista) {
			dados += ",['" + (t.isPedigree() ? "Com pedigree" : "Sem pedigree") + "'," + t.getTotal() + ","
					+ t.getAdotados() + "]";
		}
		mostrar("Taxa de adoção por pedigree", "ColumnChart", dados);
	}

	public static void tempoMedioEstadia(TempoMedioEstadiaDTO dto) {
		String dados = String.format(Locale.US, "['Descrição','Dias'],['Média de estadia',%.1f]", dto.getDiasMedios());
		mostrar("Tempo médio de estadia (" + dto.getAnimaisConsiderados() + " animais)", "ColumnChart", dados);
	}

	public static void custoPorAnimal(List<CustoVeterinarioDTO> lista) {
		String dados = "['Animal','Custo (R$)']";
		for (CustoVeterinarioDTO c : lista) {
			dados += String.format(Locale.US, ",['%s',%.2f]", c.getNomeAnimal().replace("'", ""), c.getCustoTotal());
		}
		mostrar("Custo veterinário por animal", "BarChart", dados);
	}

	public static void movimentacaoMensal(List<MovimentacaoMensalDTO> lista) {
		String dados = "['Mês','Entradas','Saídas']";
		for (MovimentacaoMensalDTO m : lista) {
			dados += ",['" + m.getMes() + "'," + m.getEntradas() + "," + m.getSaidas() + "]";
		}
		mostrar("Entradas e saídas por mês", "ColumnChart", dados);
	}

	private static void mostrar(String titulo, String tipo, String dados) {
		String html = "<html><head><meta charset='UTF-8'>"
				+ "<script src='https://www.gstatic.com/charts/loader.js'></script>"
				+ "<script>google.charts.load('current',{packages:['corechart']});"
				+ "google.charts.setOnLoadCallback(function(){"
				+ "new google.visualization." + tipo + "(document.getElementById('g')).draw("
				+ "google.visualization.arrayToDataTable([" + dados + "]),{title:'" + titulo + "'});});</script>"
				+ "</head><body><div id='g' style='width:900px;height:450px'></div></body></html>";
		try {
			File arquivo = new File("banco/relatorio.html");
			Files.writeString(arquivo.toPath(), html);
			Desktop.getDesktop().browse(arquivo.toURI());
		} catch (IOException e) {
			System.out.println("Não foi possível abrir o gráfico: " + e.getMessage());
		}
	}
}