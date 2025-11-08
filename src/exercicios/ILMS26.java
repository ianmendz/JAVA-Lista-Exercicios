package exercicios;

import java.util.Scanner;

public class ILMS26 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS26 - Número primo com while                                    *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int num = sc.nextInt();

		int i = 1;
		int divisores = 0;

		while (i <= num) {
			if (num % i == 0) {
				divisores++;
			}
			i++;
		}

		if (divisores == 2) {
			System.out.println(num + " é primo.");
		} else {
			System.out.println(num + " não é primo.");
		}

		sc.close();

	}

}
