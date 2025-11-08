package exercicios;

import java.util.Arrays;
import java.util.Scanner;

public class ILMS09 {

	public static void main(String[] args) {

		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS09 - Ordem crescente (três números)                            *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		int[] numeros = new int[3];
		for (int i = 0; i < 3; i++) {
			System.out.print("Digite o " + (i + 1) + "º número: ");
			numeros[i] = sc.nextInt();
		}

		Arrays.sort(numeros);

		System.out.println("Ordem crescente: " + numeros[0] + ", " + numeros[1] + ", " + numeros[2]);

		sc.close();

	}

}
