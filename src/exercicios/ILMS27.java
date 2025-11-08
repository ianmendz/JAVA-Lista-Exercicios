package exercicios;

import java.util.Scanner;

public class ILMS27 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS27 - Quantidade de números ímpares digitados                   *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		int i = 1, impares = 0;

		while (i <= 10) {
			System.out.print("Digite o " + i + "º número: ");
			int num = sc.nextInt();

			if (num % 2 != 0) {
				impares++;
			}

			i++;
		}

		System.out.println("Quantidade de números ímpares digitados: " + impares);

		sc.close();

	}

}
