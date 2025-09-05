package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import conexao.Conexao;
import entiny.Aluno;

public class AlunoDAO {
	
	public void cadastrar(Aluno aluno) throws SQLException{
		String sql = "INSERT INTO ALUNO (NOME, EMAIL) VALUES (?, ?)";
		
		PreparedStatement preparo = null;
		
		try {
			preparo = Conexao.getConexao().prepareStatement(sql);
			preparo.setString(1, aluno.getNome());
			preparo.setString(2, aluno.getEmail());
			
			preparo.execute();
			preparo.close();
		} catch (SQLException e) {
			System.out.println("Erro na incerção de dados!");
			e.printStackTrace();
		}
	}
	
	public void listar() throws SQLException{
		String sql = "SELECT * FROM ALUNO";
		
		PreparedStatement preparo = null;
		
		try {
			preparo = Conexao.getConexao().prepareStatement(sql);
			ResultSet responseClient = preparo.executeQuery();
			while(responseClient.next()) {
				System.out.println("-------------------------------");
				System.out.println("Id: " + responseClient.getString("idaluno"));
            	System.out.println("Nome: " + responseClient.getString("nome"));
            	System.out.println("Email: " + responseClient.getString("email"));
            }
		} catch (SQLException e) {
			System.out.println("Erro na listagem de dados!");
			e.printStackTrace();
		}
	}
	
	public void buscar(String nome) throws SQLException {
		String sql = "SELECT * FROM ALUNO";
		boolean encontrado = false;
		
		PreparedStatement preparo = null;
		
		try {
			preparo = Conexao.getConexao().prepareStatement(sql);
			ResultSet responseClient = preparo.executeQuery();
			
			while(responseClient.next()) {
				if (nome.toLowerCase().equals(responseClient.getString("nome").toLowerCase())) {
					encontrado = true;
					System.out.println("-------------------------------");
					System.out.println("Id: " + responseClient.getString("idaluno"));
	            	System.out.println("Nome: " + responseClient.getString("nome"));
	            	System.out.println("Email: " + responseClient.getString("email"));
				}
            }
			
			if (encontrado != true) {
				System.out.println("Aluno não encontrado");
			}
			
		} catch (Exception e) {
			System.out.println("Erro na busca de dados!");
			e.printStackTrace();
		}
	}
	
	public void atualizar(Aluno aluno, int id) throws SQLException {
		String sql = "UPDATE ALUNO SET NOME = ?, EMAIL = ? WHERE idaluno = ?";
		
		PreparedStatement preparo = null;
		
		try {
			preparo = Conexao.getConexao().prepareStatement(sql);
			preparo.setString(1, aluno.getNome());
			preparo.setString(2, aluno.getEmail());
			preparo.setInt(3, id);
			
			preparo.execute();
			preparo.close();
		} catch (Exception e) {
			System.out.println("Erro na atualização de dados!");
			e.printStackTrace();
		}
	}
	
	public void deletar(int id) throws SQLException {
		String sql = "DELETE FROM ALUNO WHERE idaluno = ?";
		
		PreparedStatement preparo = null;
		
		try {
			preparo = Conexao.getConexao().prepareStatement(sql);
			preparo.setInt(1, id);
			
			preparo.execute();
			preparo.close();
		} catch (Exception e) {
			System.out.println("Erro ao deletar dados!");
			e.printStackTrace();
		}
	}
}
