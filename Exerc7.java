package Lista1;

import java.util.Scanner;

public class Exerc7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Digite um nome: ");
		String nome = entrada.nextLine();
		
		int countVogal = 0;
		
		for (int i = 0; i < nome.length(); i++) {
			
			switch(nome.charAt(i)) {
			case 'a':     
			case 'A':
			case 'e':
			case 'E':
			case 'i':
			case 'I':
			case 'o':
			case 'O':
			case 'u':
			case 'U':
				countVogal++;
			}
		}
		if(countVogal == 1) {
		System.out.println("O nome "+nome+" possui "+countVogal+" vogal");
		}
		else {
			System.out.println("O nome "+nome+" possui "+countVogal+" vogais");
		}
 
	}

}
