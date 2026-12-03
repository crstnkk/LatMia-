package LatMia.relatorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import LatMia.banco.ConexaoBD;

// Consultas dos relatórios: o resultado sai em DTOs, não em entidades
public class RelatorioDAO {

	public List<TaxaAdocaoPedigreeDTO> taxaAdocaoPorPedigree() throws SQLException {
		String sql = "SELECT pedigree, COUNT(*) AS total, "
				+ "SUM(CASE WHEN status = 'ADOTADO' THEN 1 ELSE 0 END) AS adotados "
				+ "FROM animal GROUP BY pedigree ORDER BY pedigree DESC";
		List<TaxaAdocaoPedigreeDTO> lista = new ArrayList<>();
		try (Connection c = ConexaoBD.getConexao();
				PreparedStatement ps = c.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				lista.add(new TaxaAdocaoPedigreeDTO(rs.getInt("pedigree") == 1,
						rs.getInt("total"), rs.getInt("adotados")));
			}
		}
		return lista;
	}

	public TempoMedioEstadiaDTO tempoMedioEstadia() throws SQLException {
		String sql = "SELECT data_entrada, data_saida FROM ficha_tecnica WHERE data_saida IS NOT NULL";
		long somaDias = 0;
		int quantidade = 0;
		try (Connection c = ConexaoBD.getConexao();
				PreparedStatement ps = c.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				LocalDate entrada = LocalDate.parse(rs.getString("data_entrada"));
				LocalDate saida = LocalDate.parse(rs.getString("data_saida"));
				somaDias += ChronoUnit.DAYS.between(entrada, saida);
				quantidade++;
			}
		}
		return new TempoMedioEstadiaDTO(quantidade == 0 ? 0 : (double) somaDias / quantidade, quantidade);
	}

	public List<CustoVeterinarioDTO> custoPorAnimal() throws SQLException {
		String sql = "SELECT a.id, a.nome, f.custo_veterinario FROM animal a "
				+ "JOIN ficha_tecnica f ON f.id_animal = a.id ORDER BY f.custo_veterinario DESC";
		List<CustoVeterinarioDTO> lista = new ArrayList<>();
		try (Connection c = ConexaoBD.getConexao();
				PreparedStatement ps = c.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				lista.add(new CustoVeterinarioDTO(rs.getInt("id"), rs.getString("nome"),
						rs.getDouble("custo_veterinario")));
			}
		}
		return lista;
	}

	public List<MovimentacaoMensalDTO> movimentacaoMensal() throws SQLException {
		// mes -> {entradas, saidas}
		Map<String, int[]> meses = new TreeMap<>();

		String sqlEntradas = "SELECT SUBSTR(data_entrada, 1, 7) AS mes, COUNT(*) AS qtd "
				+ "FROM ficha_tecnica GROUP BY mes";
		String sqlSaidas = "SELECT SUBSTR(data_saida, 1, 7) AS mes, COUNT(*) AS qtd "
				+ "FROM ficha_tecnica WHERE data_saida IS NOT NULL GROUP BY mes";

		try (Connection c = ConexaoBD.getConexao()) {
			try (PreparedStatement ps = c.prepareStatement(sqlEntradas); ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					meses.computeIfAbsent(rs.getString("mes"), k -> new int[2])[0] = rs.getInt("qtd");
				}
			}
			try (PreparedStatement ps = c.prepareStatement(sqlSaidas); ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					meses.computeIfAbsent(rs.getString("mes"), k -> new int[2])[1] = rs.getInt("qtd");
				}
			}
		}

		List<MovimentacaoMensalDTO> lista = new ArrayList<>();
		for (Map.Entry<String, int[]> e : meses.entrySet()) {
			lista.add(new MovimentacaoMensalDTO(e.getKey(), e.getValue()[0], e.getValue()[1]));
		}
		return lista;
	}
}
