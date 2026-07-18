import java.sql.Connection;
import java.util.List;

public class Main{
	public static void main(String[] args) {
		try (Connection conexao = ConexaoDB.conectar()){
			ProdutoDAO produtoDAO = new ProdutoDAO(conexao);

			//Antes de rodar o main, tem que rodar o "CriadorTabela.java para criar a tabela"
			//Lista tosos os produtos (Sem produtos no primeiro momento)
			System.out.println("Lista vazia antes da inserção:\n");
			mostrarProdutos(produtoDAO);

			//Exemplo de inserção de produtos
			//Aqui cria os objetos e atribui os valores desse objeto como pede no contructor
			Produto novoProduto1 = new Produto("Notebook", 10, 1999.99, "Em Estoque");
			Produto novoProduto2 = new Produto("SmartPhone", 20, 1499.99, "Estoque Baixo");
			Produto novoProduto3 = new Produto("Tablet", 15, 799.99, "Em estoque");


			//Aqui ele chama a API que insere os dados no banco local atribuindo os valores nos objetos
			produtoDAO.inserir(novoProduto1);
			produtoDAO.inserir(novoProduto2);
			produtoDAO.inserir(novoProduto3);

			//Lista todos os prosutos dps da inserção
			System.out.println("\n\nLista após inserção:\n");
			mostrarProdutos(produtoDAO);

			//Exemplo de consulta por ID
			Produto produtoConsultado = produtoDAO.consultarPorId(1);
			if(produtoConsultado != null){
				System.out.println("\n\nProcura por id:\nProduto encontrado: " + produtoConsultado.getNome());
			}else{
				System.out.println("ID Inválido, nada encontrado");
			}

			//alterar um valor no banco
			if(produtoConsultado != null){
				produtoConsultado.setNome("Leptop");
				System.out.println("\nAlterando o nome do item 1:\n\nNovo nome do Produto: " + produtoConsultado.getNome());
				produtoDAO.atualizar(produtoConsultado);

				System.out.println("\n\nA base de dados ficou assim:");
				mostrarProdutos(produtoDAO);

			}else{
				System.out.println("ID Inválido, nada encontrado");
			}

		
		//exlusão por ID
		produtoDAO.excluir(2);
		System.out.println("\n\nExluindo o item 2: \n");

		mostrarProdutos(produtoDAO);

		//exluir todos
		System.out.println("\nExcluindo todos\n");
		produtoDAO.excluirTodos();

		mostrarProdutos(produtoDAO);

		}catch(Exception e){
			System.err.println("Erro geral: " + e.getMessage());
		}

	}

	private static void mostrarProdutos(ProdutoDAO produtoDAO){
		List<Produto> todosProdutos = produtoDAO.listarTodos();
		if(todosProdutos.isEmpty()){
			System.out.println("Nenhum produto encontrado");
		}else{
			System.out.println("Lista de Produtos: ");
			for(Produto p : todosProdutos){
				System.out.println(p.getId() + ": " + p.getNome()+ " - " + p.getPreco());
			}
		}
	}
}