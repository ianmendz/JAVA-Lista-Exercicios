package exercicios;

import java.util.Scanner;

public class ILMS08 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS08 - Login simples                                             *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		String usuarioCorreto = "admin";
		String senhaCorreta = "234567";

		System.out.print("Usuário: ");
		String usuario = sc.next();
		System.out.print("Senha: ");
		String senha = sc.next();

		if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
			System.out.println("Login realizado com sucesso!");
		} else {
			System.out.println("Usuário ou senha incorretos.");
		}

		sc.close();

	}

}
