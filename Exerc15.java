package Lista1;

import java.util.Scanner;

public class Exerc15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Digite uma letra: ");
		String letra = entrada.nextLine();
		System.out.println("Digite um número: ");
		int n = entrada.nextInt();
		
		for(int i = 0; i < n; i++) {
			System.out.print(letra);
		}

	}

}
