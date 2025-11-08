package exercicios;

import java.util.Scanner;

public class ILMS34 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS34 - Menu com opção de sair                                    *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);
		int senha;

		do {
			System.out.print("Digite a senha: ");
			senha = sc.nextInt();
		} while (senha != 234567);

		System.out.println("Acesso liberado!");
		sc.close();

	}

}
