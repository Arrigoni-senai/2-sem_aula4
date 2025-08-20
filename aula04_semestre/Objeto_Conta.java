package aula04_semestre;

public class Objeto_Conta {

	public static void main(String[] args) {
		
	Conta conta = new Conta();
	
	conta.setId(12345678);
	conta.setTipo("Poupança");
	conta.setSaldo(200);
	conta.exibirConta();
	
	conta.depositar();
	conta.sacar();
	}

}
