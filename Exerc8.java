package Lista1;

import java.util.Scanner;

public class Exerc8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Digtie um nome: ");
		String nome = entrada.nextLine();
		System.out.println("Digite um n° (dentro do tamanho do nome) ");
		int n1 = entrada.nextInt();
		System.out.println("Digite outro n° ");
		int n2 = entrada.nextInt();
		while(n2 < n1 || n2 > nome.length()) {
			System.out.println("n2 deve ser maior que n1 e não pode ser maior que o tamanho da palavra! Digite n2 novamente: ");
			n2 = entrada.nextInt();
		}
		
		for(int i = n1; i <= n2; i++) {
			System.out.print(nome.charAt(i));
		}

	}

}
