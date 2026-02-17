package entities;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import entities.enums.NivelFuncionario;

public class Funcionario {
	private String nome = null;
	private NivelFuncionario nivel = null;
	private Double salarioBase = null;
	
	private Departamento departamento = null;
	private List<ContratoHora> contrato = new ArrayList<>();
	
/////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	public Funcionario() {}

	public Funcionario(String nome, NivelFuncionario nivel, Double salarioBase, Departamento departamento) {
		this.nome = nome;
		this.nivel = nivel;
		this.salarioBase = salarioBase;
		this.departamento = departamento;
	}
	
	/////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}

	public NivelFuncionario getNivel() {
		return nivel;
	}
	public void setNivel(NivelFuncionario nivel) {
		this.nivel = nivel;
	}

	public Double getSalarioBase() {
		return salarioBase;
	}
	public void setSalarioBase(Double salarioBase) {
		this.salarioBase = salarioBase;
	}

	public Departamento getDepartamento() {
		return departamento;
	}
	public void setDepartamento(Departamento departamento) {
		this.departamento = departamento;
	}

	public List<ContratoHora> getContratoHora() {
		return contrato;
	}
	
/////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	public void adicionarContrato(ContratoHora contrato) {
		this.contrato.add(contrato);
	}
	public void removerContrato(ContratoHora contrato) {
		this.contrato.remove(contrato);
	}
	
	public Double calcularGanho(int ano, int mes) {
		double soma = salarioBase;
		Calendar calendario = Calendar.getInstance();
		
		for(ContratoHora contrato : contrato) {
			calendario.setTime(contrato.getData());
			int anoContrato = calendario.get(Calendar.YEAR);
			int mesContrato = 1 + calendario.get(Calendar.MONTH);
			
			if(ano == anoContrato && mes == mesContrato) {
				soma += contrato.valorTotal();
			}
		}
		return soma;
	}
}