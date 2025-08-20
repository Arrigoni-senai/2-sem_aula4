package aula04_semestre;

public class Fornecedor {

	int id;
	String razaoSocial;
	String nomeFantasia;
	String cnpj;
	String endereco;
	String fone;
	String email;
	String inscricaoEstadual;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRazaoSocial() {
		return razaoSocial;
	}
	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}
	public String getNomeFantasia() {
		return nomeFantasia;
	}
	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}
	public String getCnpj() {
		return cnpj;
	}
	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	public String getFone() {
		return fone;
	}
	public void setFone(String fone) {
		this.fone = fone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getInscricaoEstadual() {
		return inscricaoEstadual;
	}
	public void setInscricaoEstadual(String inscricaoEstadual) {
		this.inscricaoEstadual = inscricaoEstadual;
	}
	
	public void exibirFornecedor() {
		
		System.out.println("O id é: " + id);
		System.out.println("A razão social  é: " + razaoSocial);
		System.out.println("O nome de Fantasia é: " + nomeFantasia);
		System.out.println("O cnpj é: " + cnpj);
		System.out.println("O endereço é: " + endereco);
		System.out.println("O fone é: " + fone);
		System.out.println("O email é: " + email);
		System.out.println("A inscrição estadual é: " + inscricaoEstadual);
		System.out.println("");
		
	}
	public void entrar() {
		System.out.println("O fornecedor entrou na conta");
	}
	public void sair() {
		System.out.println("O fornecedor saiu da conta");
	}
	public void excluir() {
		System.out.println("O fornecedor excluiu a conta");
	}
}
