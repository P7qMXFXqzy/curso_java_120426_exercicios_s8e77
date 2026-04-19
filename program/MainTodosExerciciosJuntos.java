package program;
import java.util.Locale;
import java.util.Scanner;
import entidades.Retangulo;
import entidades.Aluno;
import entidades.Funcionario;

public class MainTodosExerciciosJuntos {

	public static void main(String[] args) {
/* Exercício 1
 * Fazer um programa para ler os valores da largura e altura de um retângulo. Em seguida, mostrar na tela o valor de
 * sua área, perímetro e diagonal.
 */
		Locale.setDefault(Locale.US);
		Scanner scanner = new Scanner(System.in);
		Retangulo retangulo = new Retangulo();
		double largura, altura;
		
		System.out.println("Digite a largura e altura do triângulo:");
		largura = scanner.nextDouble();
		altura = scanner.nextDouble();
		
		System.out.println(retangulo.calcularTudoEMostrar(largura, altura));
		
		scanner.close();
		
/*Exercício 2
 * Fazer um programa para ler os dados de um funcionário (nome, salário bruto e imposto). Em seguida, mostrar os 
 * dados do funcionário (nome e salário líquido). Em seguida, aumentar o salário do funcionário com base em uma 
 * porcentagem dada (somente o salário bruto é afetado pela porcentagem) e mostrar novamente os dados do 
 * funcionário.
 */
		Locale.setDefault(Locale.US);
		Scanner scanner = new Scanner(System.in);
		Funcionario funcionario = new Funcionario();
		String nomeFuncionario;
		double salarioBruto, imposto, porcentagemAumento;
		
		System.out.println("Digite os dados do funcionário (nome, salário e imposto):");
		nomeFuncionario = scanner.nextLine();
		salarioBruto = scanner.nextDouble();
		imposto = scanner.nextDouble();
		funcionario.setarDados(nomeFuncionario, salarioBruto, imposto);
		System.out.println("\n" + funcionario.mostrarDados());
		
		System.out.println("Aumentar o salário em que porcentagem?");
		porcentagemAumento = scanner.nextDouble();
		funcionario.aumentarSalario(porcentagemAumento);
		System.out.println("\n" + funcionario.mostrarDados());
		
		scanner.close();
		
/* Exercício 3
 * Fazer um programa para ler o nome de um aluno e as três notas que ele obteve nos três trimestres do ano 
 * (primeiro trimestre vale 30 e o segundo e terceiro valem 35 cada). Ao final, mostrar qual a nota final do 
 * aluno no ano. Dizer também se o aluno está aprovado (PASS) ou não (FAILED) e, em caso negativo, quantos pontos 
 * faltam para o aluno obter o mínimo para ser aprovado (que é 60% da nota). Você deve criar uma classe Student 
 * para resolver este problema.
 */
		Locale.setDefault(Locale.US);
		Scanner scanner = new Scanner(System.in);
		Aluno aluno = new Aluno();
		
		System.out.println("Digite o nome do aluno e as três notas dos trimestres:");
		aluno.nome = scanner.nextLine();
		aluno.notaPrimeiroTrimestre = scanner.nextDouble();
		aluno.notaSegundoTrimestre = scanner.nextDouble();
		aluno.notaTerceiroTrimestre = scanner.nextDouble();
		
		System.out.println(aluno.mostrarSePassou());
		
		scanner.close();
	}

}
