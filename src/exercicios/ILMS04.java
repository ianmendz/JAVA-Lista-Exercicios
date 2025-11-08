package exercicios;

import java.util.Scanner;

public class ILMS04 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS04 - Pode votar?                                               *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		System.out.print("Digite sua idade: ");
		int idade = sc.nextInt();

		if (idade >= 16) {
			System.out.println("Você pode votar!");
		} else {
			System.out.println("Você ainda não pode votar.");
		}

		sc.close();

	}

}
