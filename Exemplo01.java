package exceção_Tratamento;

import java.util.Scanner;

public class Exemplo01 {

	public static void main(String[] args) {

		int a, b, c;
		Scanner ler = new Scanner(System.in);
		a = 10;
		System.out.println("Digite um número: ");
		b = ler.nextInt();
		try {
			c = a / b;
			System.out.println("Valor de C: " + c);
		} catch (ArithmeticException erro) {// usar somente exception pra facilitar
			System.out.println("Não existe divisão por zero! ");
		}

		ler.close();

	}

}
