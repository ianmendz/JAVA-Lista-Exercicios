package exercicios;

import java.util.Scanner;

public class ILMS35 {

	public static void main(String[] args) {

		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS35 - Número positivo obrigatório                               *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);
		int num;

		do {
			System.out.print("Digite um número positivo: ");
			num = sc.nextInt();
		} while (num <= 0);

		System.out.println("Número aceito: " + num);
		sc.close();

	}

}
