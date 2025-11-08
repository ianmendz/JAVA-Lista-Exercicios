package exercicios;

import java.util.Scanner;

public class ILMS23 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS23 - Senha correta                                             *");
		System.out.println("******************************************************************************");
		System.out.println();

		Scanner sc = new Scanner(System.in);
        int senha = 0;

        while (senha != 234567) {
            System.out.print("Digite a senha: ");
            senha = sc.nextInt();

            if (senha != 234567) {
                System.out.println("Senha incorreta, tente novamente!");
            }
        }

        System.out.println("Acesso liberado!");
        sc.close();

	}

}
