package exercicios;

import java.util.concurrent.TimeUnit;

public class ILMS16 {

	public static void main(String[] args) throws InterruptedException {

		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS16 - Contagem regressiva                                       *");
		System.out.println("******************************************************************************");
		System.out.println();

		for (int i = 10; i >= 1; i--) {
			TimeUnit.SECONDS.sleep(1);
			System.out.println(i);
		}

	}

}
