package Lista1;

import java.util.Scanner;

public class Exerc10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		int n, fat=1;
		
		System.out.println("Digite um n° para saber seu fatorial: ");
		n = entrada.nextInt();
		
		while (n!=1) {
			fat = fat*n;
			System.out.print(n+"* ");
			n--;
		}
		System.out.println("="+fat);
		
	}

}
