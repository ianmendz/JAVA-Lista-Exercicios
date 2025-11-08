package exercicios;

import java.util.Scanner;

public class ILMS07 {

	public static void main(String[] args) {

		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS07 - Triângulo válido                                         *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);

		System.out.print("Digite o lado A: ");
		double a = sc.nextDouble();
		System.out.print("Digite o lado B: ");
		double b = sc.nextDouble();
		System.out.print("Digite o lado C: ");
		double c = sc.nextDouble();

		if (a + b > c && a + c > b && b + c > a) {
			System.out.println("É um triângulo válido!");
		} else {
			System.out.println("Não é um triângulo válido.");
		}

		sc.close();

	}

}
