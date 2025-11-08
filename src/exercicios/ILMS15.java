package exercicios;

import java.util.Scanner;

public class ILMS15 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS15 - Fatorial de um número                                     *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		System.out.print("Digite um número para calcular o fatorial: ");
		int num = sc.nextInt();

		long fatorial = 1;
		for (int i = 1; i <= num; i++) {
			fatorial *= i;
		}

		System.out.println("O fatorial de " + num + " é: " + fatorial);

		sc.close();

	}

}
