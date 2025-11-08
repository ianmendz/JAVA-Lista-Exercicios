package exercicios;

public class ILMS28 {

	public static void main(String[] args) {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS28 - Soma dos pares entre 1 e 100                              *");
		System.out.println("******************************************************************************");
		System.out.println();

		int i = 1, soma = 0;

		while (i <= 100) {
			if (i % 2 == 0) {
				soma += i;
			}
			i++;
		}

		System.out.println("A soma dos números pares de 1 a 100 é: " + soma);

	}

}
