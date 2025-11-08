package exercicios;

import java.util.Scanner;

public class ILMS06 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS06 - Múltiplo de 3 e/ou 5                                      *");
		System.out.println("******************************************************************************");
		System.out.println();
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        if (num % 3 == 0 && num % 5 == 0) {
            System.out.println("O número é múltiplo de 3 e 5.");
        } else if (num % 3 == 0) {
            System.out.println("O número é múltiplo de 3.");
        } else if (num % 5 == 0) {
            System.out.println("O número é múltiplo de 5.");
        } else {
            System.out.println("O número não é múltiplo de 3 nem de 5.");
        }

        sc.close();

	}

}
