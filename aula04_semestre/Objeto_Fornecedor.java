package aula04_semestre;

public class Objeto_Fornecedor {

	public static void main(String[] args) {

		Fornecedor fornecedor = new Fornecedor();
		
		fornecedor.setId(12345678);
		fornecedor.setRazaoSocial("Serviço Social da Industria");
		fornecedor.setNomeFantasia("SESI");
		fornecedor.setCnpj("12345678909876");
		fornecedor.setEndereco("Avenida Padre Antonio Brunetti");
		fornecedor.setFone("15 9853-6348");
		fornecedor.setEmail("sesiitapetininga@gmail.com");
		fornecedor.setInscricaoEstadual("12345678987");
		
		fornecedor.exibirFornecedor();
		fornecedor.entrar();
		fornecedor.sair();
		fornecedor.excluir();
		
	}

}
