package Lista1;

import java.util.Scanner;

public class Exerc2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		 
		int par, i, inicio, fim;
		
		System.out.println("Digite o início: ");
		inicio = entrada.nextInt();
		System.out.println("Digite o fim: ");
		fim = entrada.nextInt();
		
		System.out.println("Números pares dentro do intervalo: ");
		for(i=inicio+1; i<fim; i++) {
			if(i%2==0) {
				System.out.print(i+", ");
			}
		}

	}

}
