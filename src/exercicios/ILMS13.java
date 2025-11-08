package exercicios;

public class ILMS13 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS13 - Soma dos 100 primeiros números naturais                   *");
		System.out.println("******************************************************************************");
		System.out.println();

		int soma = 0;

		for (int i = 1; i <= 100; i++) {
			soma += i;
		}

		System.out.println("A soma de 1 até 100 é: " + soma);

	}

}
