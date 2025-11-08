package exercicios;

import java.util.Scanner;

public class ILMS32 {

	public static void main(String[] args) {

		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS32 - Tabuada de um número                                      *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		System.out.print("Digite um número para ver a tabuada: ");
		int num = sc.nextInt();
		int i = 1;

		do {
			System.out.println(num + " x " + i + " = " + (num * i));
			i++;
		} while (i <= 10);

		sc.close();

	}

}
