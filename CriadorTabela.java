import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CriadorTabela{
	public static void main(String[] args) {
	 	try (Connection conexao = ConexaoDB.conectar();
	 		 Statement stmt = conexao.createStatement()){

	 		//definindo comando SQL para criar a tabela
	 		String comandoSql = "CREATE TABLE produtos(" + 
	 			"id_produto INTEGER PRIMARY KEY," +
	 			"nome_produto TEXT NOT NULL," + 
	 			"quantidade INTEGER,"+
	 			"preco REAL," +
	 			"status TEXT"+
	 			");";
	 		System.out.println(comandoSql);

	 		//Executa o comando
	 		stmt.execute(comandoSql);

	 		System.out.println("Tabela 'Produtos' Criada com sucesso!!!");
	 	}catch (SQLException e){
	 		System.err.println("Erro ao criar a tabela:" + e.getMessage());
	 		e.printStackTrace(); //Mostra todas as chamadas de funções até o momento do erro
	 	}
	 } 
}