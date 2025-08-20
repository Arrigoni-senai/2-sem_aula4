package aula04_semestre;

public class Objeto_Cadeira {

	public static void main(String[] args) {

		Cadeira cadeira = new Cadeira();

		cadeira.setCor("Preta");
		cadeira.setTecido("Couro");
		cadeira.setTamanho("Grande");
		cadeira.setFuncionalidade("Escritório");

		System.out.println(cadeira.getCor());
		System.out.println(cadeira.getTecido());
		System.out.println(cadeira.getTamanho());
		System.out.println(cadeira.getFuncionalidade());
		
		cadeira.subir();
		cadeira.abaixar();
		cadeira.girar();
	}

}
