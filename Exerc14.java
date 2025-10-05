package Lista1;

import java.util.Scanner;

public class Exerc14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner (System.in);
		
		System.out.println("Digite um nome: ");
		String nome = entrada.nextLine();
		
		for(int i = 0; i < nome.length(); i++) {
		char capslk = Character.toUpperCase(nome.charAt(i));
		System.out.print(capslk);
		}

	}

}
