package exercicios;

import java.util.Scanner;

public class ILMS29 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS29 - Contar dígitos de um número                               *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		System.out.print("Digite um número positivo: ");
		int num = sc.nextInt();

		int contador = 0;

		while (num > 0) {
			num /= 10;
			contador++;
		}

		System.out.println("O número tem " + contador + " dígitos.");

		sc.close();

	}

}
