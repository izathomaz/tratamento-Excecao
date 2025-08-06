package exceção_Tratamento;

import java.util.Scanner;

public class Atividade03 {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		double v1 = 0, v2 = 0, v3 = 0;

		try {
			System.out.println("Informe o valor de 1: ");
			v1 = ler.nextDouble();

			System.out.println("Informe o valor de 2: ");
			v2 = ler.nextDouble();

			System.out.println("Informe o valor de 3: ");
			v3 = ler.nextDouble();

		} catch (Exception erro) {
			System.out.println("Digite apenas números! ");
			System.exit(0);
		}

		if (v1 == v2 && v2 == v3) {
			System.out.println("Os valores são iguais!");
		} else if (v1 > v2 && v1 > v3) {
			System.out.println("O primeiro valor é o maior! " + v1);
		} else if (v2 > v1 && v2 > v3) {
			System.out.println("O segundo valor é o maior! " + v2);
		} else {
			System.out.println("O terceiro é maior valor! " + v3);
		}
		ler.close();

	}

}
