package exercicios;

import java.util.Scanner;

public class ILMS22 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS22 - Soma de números até digitar zero                          *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);
		int num;
		int soma = 0;

		System.out.print("Digite um número (0 para sair): ");
		num = sc.nextInt();

		while (num != 0) {
			soma += num;
			System.out.print("Digite outro número (0 para sair): ");
			num = sc.nextInt();
		}

		System.out.println("A soma total é: " + soma);
		sc.close();

	}

}
