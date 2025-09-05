package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	
	private static final String url = "";
	private static final String user = "";
	private static final String passoword = "";
	
	private static Connection conexao;
	
	public static Connection getConexao(){
		try {
			if (conexao == null) {
				Class.forName("com.mysql.cj.jdbc.Driver");
				conexao = DriverManager.getConnection(url, user, passoword);
				return conexao;
			} else {
				return conexao;
			}
		} catch (ClassNotFoundException e) {
			System.out.println("Drive do banco de dados não encontrado!");
			e.printStackTrace();
			return null;
		} catch (SQLException e) {
			System.out.println("Erro no carregamento da conexão banco de dados!!");
			return null;
		}

	}
		
}
