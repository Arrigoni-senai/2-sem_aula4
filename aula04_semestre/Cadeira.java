package aula04_semestre;

public class Cadeira {

String cor;
String tecido;
String tamanho;
String funcionalidade;
public String getCor() {
	return cor;
}
public void setCor(String cor) {
	this.cor = cor;
}
public String getTecido() {
	return tecido;
}
public void setTecido(String tecido) {
	this.tecido = tecido;
}
public String getTamanho() {
	return tamanho;
}
public void setTamanho(String tamanho) {
	this.tamanho = tamanho;
}
public String getFuncionalidade() {
	return funcionalidade;
}
public void setFuncionalidade(String funcionalidade) {
	this.funcionalidade = funcionalidade;
}
	public void girar() {
		System.out.println("A cadeira girou 360°");
	}
	public void abaixar() {
		System.out.println("A cadeira abaixou");
	}
	public void subir() {
		System.out.println("A cadeira subiu");
	}
}
