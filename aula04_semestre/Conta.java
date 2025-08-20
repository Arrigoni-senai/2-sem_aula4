package aula04_semestre;

import java.util.Scanner;

public class Conta {

	Scanner ler = new Scanner(System.in);
	double sacar;
	double depositar;
	int id;
	String tipo;
	double saldo;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public void sacar() {

		System.out.println();
		System.out.println("Quanto desejas sacar? ");
		double saque = ler.nextInt();
		if (saque < saldo) {
			saldo -= saque;
			System.out.println("Seu saldo é de R$" + saldo);
		} else {
			System.out.println("Saldo insuficiente");
		}
	}

	public void depositar() {

		System.out.println("Quanto desejas depositar? ");
		double deposito = ler.nextDouble();
		saldo += deposito;
		System.out.println("Seu saldo é de R$" + saldo);
	}

	public void exibirConta() {
		System.out.println(id);
		System.out.println(tipo);
		System.out.println(saldo);
	}
}
