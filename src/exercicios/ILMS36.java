package exercicios;

import java.util.concurrent.TimeUnit;

public class ILMS36 {

	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("******************************************************************************");
		System.out.println("* Aluno: Ian Lucas Mendes Santos - RA: 0023952                               *");
		System.out.println("*  Classe ILMS36 - Contagem regressiva de 10 até 1                           *");
		System.out.println("******************************************************************************");
		System.out.println();

		int i = 10;

		do {
			TimeUnit.SECONDS.sleep(1);
			System.out.println(i);
			i--;
		} while (i >= 1);

	}

}
