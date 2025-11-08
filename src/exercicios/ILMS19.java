package exercicios;

import java.util.Scanner;

public class ILMS19 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS19 - Verificar se um número é primo                            *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int num = sc.nextInt();

		int divisores = 0;
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				divisores++;
			}
		}

		if (divisores == 2) {
			System.out.println(num + " é primo.");
		} else {
			System.out.println(num + " não é primo.");
		}

		sc.close();

	}

}
