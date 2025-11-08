package exercicios;

import java.util.Scanner;

public class ILMS05 {

	public static void main(String[] args) {

		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS05 - Notas e aprovação                                         *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		System.out.print("Digite a primeira nota: ");
		double n1 = sc.nextDouble();
		System.out.print("Digite a segunda nota: ");
		double n2 = sc.nextDouble();

		double media = (n1 + n2) / 2;

		if (media >= 6) {
			System.out.println("Aprovado! Média: " + media);
		} else {
			System.out.println("Reprovado. Média: " + media);
		}

		sc.close();

	}

}
