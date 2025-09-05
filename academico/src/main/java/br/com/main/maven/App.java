package br.com.main.maven;

import java.sql.SQLException;
import java.util.Scanner;

import DAO.AlunoDAO;
import entiny.Aluno;

public class App {

	public static void main(String[] args) throws Exception {
		Scanner entrada = new Scanner(System.in);
		AlunoDAO dao = new AlunoDAO();
		int opcao = 0;
		
		do {
			opcao = menu(entrada);
			switch (opcao) {
			case 1:
				cadastrarAluno(entrada, dao);
				break;

			case 2:
				listarAlunos();
				break;
				
			case 3:
				buscarAluno(entrada);
				break;
				
			case 4:
				atualizarAluno(entrada);
				break;
				
			case 5:
				deletarAluno(entrada);
				break;
				
			default:
				break;
			}
		} while (opcao != 6);
		entrada.close();
		System.out.println("Até mais!");
			
	}
	
	public static int menu(Scanner entrada) {
		System.out.println("------ SISTEMA ACADÊMICO ------");
		System.out.println("1- Cadastrar aluno");
		System.out.println("2- Listar todos os alunos");
		System.out.println("3- Buscar por um aluno");
		System.out.println("4- Atualizar um aluno");
		System.out.println("5- Deletar um aluno");
		System.out.println("6- Sair");
		
		try {
			System.out.print("Digite sua opção: ");
			int opcao = entrada.nextInt();
			entrada.nextLine();
			return opcao; 
		} catch (Exception e) {
			System.out.println("Opção Inválida, check os dados preenchidos");
		}
		
		System.out.println("-------------------------------");
		return 0;
	}
	
	public static void cadastrarAluno(Scanner entrada, AlunoDAO dao) {
		System.out.println("-------------------------------");
		System.out.print("Nome do aluno: ");
		String nome = entrada.nextLine();
		System.out.print("Emial do aluno: ");
		String email = entrada.nextLine();
		
		Aluno aluno = new Aluno(nome, email);
		
		try {
			dao.cadastrar(aluno);
			System.out.println("\nAluno cadastrado com sucesso!");
		} catch (SQLException e) {
			System.out.println("Não foi possível cadastrar o aluno. Tente novamente.");
			e.printStackTrace();
		}
		
		System.out.println("-------------------------------");
	}
	
	public static void listarAlunos() {
		try {
			new AlunoDAO().listar();
		} catch (SQLException e) {
			System.out.println("Erro ao tentar listar alunos!");
			e.printStackTrace();
		}
		System.out.println("-------------------------------");
	}
	
	public static void buscarAluno(Scanner entrada) {
		System.out.print("Digite o nome do Aluno: ");
		String nome = entrada.nextLine();
		
		try {
			new AlunoDAO().buscar(nome);
		} catch (SQLException e) {
			System.out.println("Erro ao tentar buscar aluno!");
			e.printStackTrace();
		}
		System.out.println("-------------------------------");
	}
	
	public static void atualizarAluno(Scanner entrada) {
		try {
			new AlunoDAO().listar();
		} catch (SQLException e) {
			System.out.println("Erro ao tentar listar alunos!");
			e.printStackTrace();
		}
		System.out.println("-------------------------------");
		
		System.out.println("Digite o id do aluno que você deseja atualizar: ");
		int id = entrada.nextInt();
		entrada.nextLine();
		System.out.print("Digite o novo nome: ");
		String nome = entrada.nextLine();
		System.out.print("Digite o novo email: ");
		String email = entrada.nextLine();
		
		Aluno alunoAtualizado = new Aluno(nome, email);
		
		try {
			new AlunoDAO().atualizar(alunoAtualizado, id);
			System.out.println("\nAluno atualizado com sucesso!");
		} catch (SQLException e) {
			System.out.println("Erro ao tentar atualizar aluno!");
			e.printStackTrace();
		}
		
		System.out.println("-------------------------------");
	}
	
	public static void deletarAluno(Scanner entrada) {
		try {
			new AlunoDAO().listar();
		} catch (SQLException e) {
			System.out.println("Erro ao tentar listar alunos!");
			e.printStackTrace();
		}
		
		System.out.println("-------------------------------");
		
		System.out.print("Digite o id do aluno que você deseja deletar: ");
		int id  = entrada.nextInt();
		
		try {
			new AlunoDAO().deletar(id);
			System.out.println("\nAluno deletado com sucesso!");
		} catch (SQLException e) {
			System.out.println("Erro ao tentar deletar aluno!");
			e.printStackTrace();
		}
	}
}