package exercicios;

import java.util.concurrent.TimeUnit;

public class ILMS31 {

	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS31 - Contar de 1 a 10                                          *");
		System.out.println("******************************************************************************");
		System.out.println();

		int i = 1;
		do {
			TimeUnit.SECONDS.sleep(1);
			System.out.println(i);
			i++;
		} while (i <= 10);

	}

}
