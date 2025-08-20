package aula04_semestre;

public class Objeto_Usuario {

	public static void main(String[] args) {

		Usuario usuario = new Usuario();
		
		usuario.setId(12345678);
		usuario.setNome("Leonardo");
		usuario.setSenha(1234);
		usuario.setPermissao("Usuário");
		usuario.setUsuario("Alemão");
		
		usuario.exibirUsuario();
		usuario.entrar();
		usuario.sair();
		usuario.deletar();
	}

}
