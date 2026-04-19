package entidades;

public class Aluno {
	public String nome;
	private String resultadoAnoLetivo;
	private double notaFinal,  minimoPraPassar= 60.00, restante;
	public double notaPrimeiroTrimestre, notaSegundoTrimestre, notaTerceiroTrimestre;
	
	public void calcularTotalESePassou() {
		this.notaFinal = this.notaPrimeiroTrimestre + this.notaSegundoTrimestre + this.notaTerceiroTrimestre;
		if (this.notaFinal >= this.minimoPraPassar) this.resultadoAnoLetivo = "Passou.";
		else this.resultadoAnoLetivo = "Reprovou.";
	}
	
	public void calcularRestante() {
		this.restante = this.minimoPraPassar - this.notaFinal;
	}
	
	public String mostrarSePassou() {
		String mensagemFinal;
		this.calcularTotalESePassou();
		mensagemFinal = ("FINAL GRADE = " + (String.format("%.2f", this.notaFinal)) + "\n" + resultadoAnoLetivo);
		
		if (this.resultadoAnoLetivo == "Reprovou.") {
			this.calcularRestante();
			mensagemFinal += ("\nFaltou " + (String.format("%.2f", this.restante)) + " pontos.");
		}
		return mensagemFinal;
	}
	
}
