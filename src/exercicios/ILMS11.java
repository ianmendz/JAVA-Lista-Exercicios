package exercicios;

import java.util.concurrent.TimeUnit;

public class ILMS11 {

	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS11 - Contar de 1 a 10                                          *");
		System.out.println("******************************************************************************");
		System.out.println();

		for (int i = 1; i <= 10; i++) {
			TimeUnit.SECONDS.sleep(1);
			System.out.println(i);
		}

	}

}
