package exercicios;

import java.util.Scanner;

public class ILMS38 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS38 - Confirmar saída com 's'                                   *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);
		char resposta;

		do {
			System.out.println("Você deseja sair? (s/n): ");
			resposta = sc.next().toLowerCase().charAt(0);
		} while (resposta != 's');

		System.out.println("Saindo...");
		sc.close();

	}

}
