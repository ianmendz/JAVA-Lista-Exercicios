package exercicios;

import java.util.Scanner;

public class ILMS30 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS30 - Menu até escolher sair                                    *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);
		int opcao = 0;

		while (opcao != 2) {
			System.out.println("\n=== MENU ===");
			System.out.println("1 - Outros");
			System.out.println("2 - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = sc.nextInt();

			if (opcao == 1) {
				System.out.println("Continuando...");
			} else if (opcao == 2) {
				System.out.println("Saindo...");
			} else {
				System.out.println("Opção inválida!");
			}
		}

		sc.close();

	}

}
