package exceção_Tratamento;

import java.util.Scanner;

public class Exemplo02 {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		int a = 0, b = 0;

		try {
			System.out.println("Informe o primeiro valor: ");
			a = ler.nextInt();

			System.out.println("Informe o segundo valor:");
			b = ler.nextInt();
		} catch (Exception erro) {
			System.out.println("O número inserido deve ser inteiro!");
			System.exit(0);
		}

		System.out.println("Resultados abaixo ");
		System.out.println("Soma: " + (a + b));
		System.out.println("Subtração: " + (a - b));
		System.out.println("Multiplicação: " + (a * b));

		try {
			System.out.println("Divisão inteira: " + (a % b));
		} catch (Exception erro) {
			System.out.println("Não exite divisão pelo número zero! ");
		}
		System.out.println("Divisão exata: " + ((double) a / b));

		ler.close();

	}

}
