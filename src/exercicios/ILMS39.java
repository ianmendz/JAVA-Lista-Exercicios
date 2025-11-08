package exercicios;

import java.util.Scanner;

public class ILMS39 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS39 - Validar número entre 1 e 5                                *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);
		int num;

		do {
			System.out.print("Digite um número entre 1 e 5: ");
			num = sc.nextInt();
		} while (num < 1 || num > 5);

		System.out.println("Número válido: " + num);
		sc.close();

	}

}
