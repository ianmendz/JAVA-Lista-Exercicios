package exercicios;

import java.util.Scanner;

public class ILMS02 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS02 - Par ou ímpar                                              *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int num = sc.nextInt();

		if (num % 2 == 0) {
			System.out.println("O número é par.");
		} else {
			System.out.println("O número é ímpar.");
		}

		sc.close();

	}

}
