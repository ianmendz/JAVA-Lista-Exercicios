package exercicios;

import java.util.Scanner;

public class ILMS37 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS37 - Soma até o número ser múltiplo de 10                      *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);
		int num, soma = 0;

		do {
			System.out.print("Digite um número: ");
			num = sc.nextInt();
			soma += num;
		} while (num % 10 != 0);

		System.out.println("Soma total: " + soma);
		sc.close();

	}

}
