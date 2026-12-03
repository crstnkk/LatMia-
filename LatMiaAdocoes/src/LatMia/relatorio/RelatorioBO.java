package LatMia.relatorio;

import java.sql.SQLException;
import java.util.List;

public class RelatorioBO {

	private final RelatorioDAO relatorioDAO = new RelatorioDAO();

	public List<TaxaAdocaoPedigreeDTO> taxaAdocaoPorPedigree() throws SQLException {
		return relatorioDAO.taxaAdocaoPorPedigree();
	}

	public TempoMedioEstadiaDTO tempoMedioEstadia() throws SQLException {
		return relatorioDAO.tempoMedioEstadia();
	}

	public List<CustoVeterinarioDTO> custoPorAnimal() throws SQLException {
		return relatorioDAO.custoPorAnimal();
	}

	public List<MovimentacaoMensalDTO> movimentacaoMensal() throws SQLException {
		return relatorioDAO.movimentacaoMensal();
	}
}
