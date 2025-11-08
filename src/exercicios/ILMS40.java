package exercicios;

import java.util.Scanner;

public class ILMS40 {

	public static void main(String[] args) {

		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS40 - Ler números e mostrar o maior (até digitar negativo)      *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);
		int num, maior = 0;

		do {
			System.out.print("Digite um número (negativo para sair): ");
			num = sc.nextInt();

			if (num >= 0 && num > maior) {
				maior = num;
			}
		} while (num >= 0);

		System.out.println("O maior número digitado foi: " + maior);
		sc.close();

	}

}
