package entidades;

public class Funcionario {
	String nome;
	double salarioBruto, imposto, salarioLiquido;
	
	public void setarDados(String nome, double salario, double imposto) {
		this.nome = nome;
		this.salarioBruto = salario;
		this.imposto = imposto;
		this.salarioLiquido = (this.salarioBruto - this.imposto);
	}
	
	public void aumentarSalario(double porcentagemAumento) {
		double valorAumento = salarioBruto * porcentagemAumento / 100;
		this.salarioBruto = this.salarioBruto + valorAumento;
		this.salarioLiquido = this.salarioBruto - this.imposto;
	}
	
	public String mostrarDados() {
		return ("Nome: " + this.nome
				+ "\nSalário: " + (String.format("%.2f", this.salarioLiquido))
				);
	}
}
