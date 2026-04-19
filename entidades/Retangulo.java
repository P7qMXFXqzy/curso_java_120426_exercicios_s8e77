package entidades;
import java.lang.Math;

public class Retangulo {
	public double largura, altura, area, perimetro, diagonal;
	
	public void setMedidas(double novaLargura, double novaAltura) {
		this.largura = novaLargura;
		this.altura = novaAltura;
	}
	
	public void calcularArea() {
		this.area = this.largura * this.altura;
	}
	
	public void calcularPerimetro() {
		this.perimetro = (this.largura * 2) + (this.altura * 2);
	}
	
	public void calcularDiagonal() {
		this.diagonal = (Math.pow(this.largura, 2)) + (Math.pow(this.altura, 2));
		this.diagonal = (Math.sqrt(this.diagonal));
	}
	
	public String calcularTudoEMostrar(double novaAltura, double novaLargura) {
		this.setMedidas(novaAltura, novaLargura);
		this.calcularArea();
		this.calcularPerimetro();
		this.calcularDiagonal();
		return ("Area = " + (String.format("%.2f", this.area))
				+ "\nPerimetro = " + (String.format("%.2f", this.perimetro))
				+ "\nDiagonal = " + (String.format("%.2f", this.diagonal))
				);
	}
	
}
