package aula04_semestre;

public class Objeto_Computador {

	public static void main(String[] args) {

		Computador monitor = new Computador();
		Computador mouse = new Computador();
		Computador teclado = new Computador();
		Computador gabinete = new Computador();
		
		monitor.setMarca("Mancer");
		monitor.setEntrada("HDMI");
		monitor.setConexão("Cabeada");
		monitor.setPreço(900.00);
		
		mouse.setMarca("Logitech");
		mouse.setEntrada("USB");
		mouse.setConexão("Bluetooth");
		mouse.setPreço(340.00);
		
		teclado.setMarca("Red Dragon");
		teclado.setEntrada("USB");
		teclado.setConexão("Bluetooth");
		teclado.setPreço(170.00);
		
		gabinete.setMarca("Mancer");
		gabinete.setEntrada("HDMI");
		gabinete.setConexão("Cabeada");
		gabinete.setPreço(500.00);
		
		monitor.exibirComputador();
		mouse.exibirComputador();
		teclado.exibirComputador();
		gabinete.exibirComputador();
		
		System.out.println();
		gabinete.ligar();
		gabinete.desligar();
		gabinete.reiniciar();
		
	}

}
