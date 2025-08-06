package exceção_Tratamento;

import java.util.Scanner;

public class Atividade02 {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		double x;

		try {
			System.out.println("Digite uma nota: ");
			x = ler.nextDouble();

			if (x >= 6) {
				System.out.println("Você está aprovado!");
			}

			else if (x < 6 && x >= 4) {
				System.out.println("Você está de recuperaçâo!");
			} else {
				System.out.println("Você está reprovado!");
			}
		} catch (Exception erro) {
			System.out.println("Digite apenas números!");
		}

		ler.close();
	}

}
