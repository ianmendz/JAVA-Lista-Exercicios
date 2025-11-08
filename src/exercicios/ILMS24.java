package exercicios;

import java.util.Scanner;

public class ILMS24 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS24 - Verificar se um número é positivo                         *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);
		int num = 0;

		while (num <= 0) {
			System.out.print("Digite um número positivo: ");
			num = sc.nextInt();

			if (num <= 0) {
				System.out.println("Número inválido, tente novamente!");
			}
		}

		System.out.println("Número aceito: " + num);
		sc.close();

	}

}
