package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.ContratoHora;
import entities.Departamento;
import entities.Funcionario;
import entities.enums.NivelFuncionario;

public class ExComposition {
	public static void main(String[] args) throws ParseException {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
		
		System.out.print("Entre com nome do departamento: ");
		String nomeDepartamento = sc.nextLine();
		
		System.out.println("Informações do funcionário: ");
		
		System.out.println("Nome do funcionário: ");
		String nome = sc.nextLine();
		
		System.out.println("Qual nivel do funcionário? ");
		String nivel = sc.nextLine();
		
		System.out.println("Qual salário base? ");
		Double salarioBase = sc.nextDouble();
		sc.nextLine();
		
		Funcionario funcionario = new Funcionario(nome, NivelFuncionario.valueOf(nivel), salarioBase, new Departamento(nomeDepartamento));
		
		System.out.println("Quantos contratos esse funcionário vai ter? ");
		int qtdContratos = sc.nextInt();
		sc.nextLine();
		
		for(int i = 1; i <= qtdContratos; i++) {
			System.out.print("Entre com o contrato #" + i);
			
			System.out.print("Data (DD/MM/AAAA): ");
			Date data = formato.parse(sc.next());
			sc.nextLine();
			
			System.out.print("Valor por hora: ");
			Double valorHora = sc.nextDouble();
			sc.nextLine();
			
			System.out.print("Duração");
			Integer horas = sc.nextInt();
			sc.nextLine();
			
			ContratoHora contrato = new ContratoHora(data, valorHora, horas);
			funcionario.adicionarContrato(contrato);
		}
		
		System.out.print("\n\nEntre com mês e ano para calcular o salário (MM/AAAA): ");
		String mesAno = sc.next();
		int mes = Integer.parseInt(mesAno.substring(0, 2));
		int ano = Integer.parseInt(mesAno.substring(3));
		
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("Departamento: " + funcionario.getDepartamento().getNomeDepartamento());
		System.out.println("Ganhos: " + mesAno + ": " + String.format("%.2f", funcionario.calcularGanho(ano, mes)));
		
		sc.close();
	}
}
