package LatMia;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FichaTecnica {

	private int id;
	private String origem;
	private LocalDate dataEntrada;
	private LocalDate dataSaida;
	private double custoVeterinario;
	private Funcionario funcionario; // quem registrou a entrada

	// Sem "public": só o Animal cria a sua ficha (composição)
	FichaTecnica() {
	}

	// Dias de estadia (RN03). Se ainda não saiu, conta até hoje.
	public int calcularEstadia() {
		if (dataEntrada == null) {
			return 0;
		}
		LocalDate fim = (dataSaida != null) ? dataSaida : LocalDate.now();
		return (int) ChronoUnit.DAYS.between(dataEntrada, fim);
	}

	// Soma ao total do animal (RF05) e não aceita valor negativo (RN04)
	public void adicionarCusto(double valor) {
		if (valor < 0) {
			throw new IllegalArgumentException("O custo veterinário não pode ser negativo.");
		}
		custoVeterinario += valor;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getOrigem() {
		return origem;
	}

	public void setOrigem(String origem) {
		this.origem = origem;
	}

	public LocalDate getDataEntrada() {
		return dataEntrada;
	}

	public void setDataEntrada(LocalDate dataEntrada) {
		this.dataEntrada = dataEntrada;
	}

	public LocalDate getDataSaida() {
		return dataSaida;
	}

	public void setDataSaida(LocalDate dataSaida) {
		this.dataSaida = dataSaida;
	}

	public double getCustoVeterinario() {
		return custoVeterinario;
	}

	// Usado pelo DAO ao ler do banco; no dia a dia use adicionarCusto()
	public void setCustoVeterinario(double custoVeterinario) {
		this.custoVeterinario = custoVeterinario;
	}

	public Funcionario getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(Funcionario funcionario) {
		this.funcionario = funcionario;
	}
}