package Lista1;

import java.util.Scanner;

public class Exerc1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner entrada = new Scanner(System.in);
		int parametro1, parametro2, i;

		System.out.println("Digite o parâmetro 1: ");
		parametro1 = entrada.nextInt();
		System.out.println("Digite o parâmetro 2: ");
		parametro2 = entrada.nextInt();

		for (i = parametro1 + 1; i < parametro2; i++) {
			System.out.print(i + ", ");
		}
	}
}
