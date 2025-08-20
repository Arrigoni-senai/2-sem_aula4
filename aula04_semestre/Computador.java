package aula04_semestre;

public class Computador {

	String marca;
	String entrada;
	String conexão;
	double preco;

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getEntrada() {
		return entrada;
	}

	public void setEntrada(String entrada) {
		this.entrada = entrada;
	}

	public String getConexão() {
		return conexão;
	}

	public void setConexão(String conexão) {
		this.conexão = conexão;
	}

	public double getPreço() {
		return preco;
	}

	public void setPreço(double preço) {
		this.preco = preço;
	}

	public void exibirComputador() {

		System.out.println("");
		System.out.println("A marca é: " + marca);
		System.out.println("A entrada é: " + entrada);
		System.out.println("A conexão é: " + conexão);
		System.out.println("O preço é: " + preco);
		
	}
	public void ligar() {
		System.out.println("Iniciando o sistema");
	}
	public void desligar() {
		System.out.println("Desligando o sistema");
	}
	public void reiniciar() {
		System.out.println("Reiniciando o sistema");
	}
}
