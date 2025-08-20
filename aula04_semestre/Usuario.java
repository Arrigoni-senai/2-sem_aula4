package aula04_semestre;

public class Usuario {

	int id;
	String nome;
	int senha;
	String permissao;
	String usuario;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getSenha() {
		return senha;
	}
	public void setSenha(int senha) {
		this.senha = senha;
	}
	public String getPermissao() {
		return permissao;
	}
	public void setPermissao(String permissao) {
		this.permissao = permissao;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	

public void exibirUsuario() {
	System.out.println("O id é: " + id);
	System.out.println("O nome do usuário é: " + nome);
	System.out.println("A senha é: " + senha);
	System.out.println("A permissão é: " + permissao);
	System.out.println("O usuário é: " + usuario);
	System.out.println();
}
public void entrar() {
	System.out.println("O usuário entrou na conta");
}
public void sair(){
	System.out.println("O usuário saiu da conta");
}
public void deletar() {
	System.out.println("O usuário deletou a conta");
}
}