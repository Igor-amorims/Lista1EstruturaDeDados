package Lista1;

import java.util.Scanner;

public class Exerc13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		int n = 0;
		System.out.println("Digite um nome: ");
		String nome = entrada.nextLine();
		
		for(int i = 0; i < nome.length(); i++) {
			if(n<i) {
				n=i;
			}
		}
		System.out.println(nome.charAt(0));
		System.out.print(nome.charAt(n));
	}

}
