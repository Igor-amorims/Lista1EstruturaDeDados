package Lista1;

import java.util.Scanner;

public class Exerc9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		int n1, n2, menor;
		
		System.out.println("Digite um número: ");
		n1 = entrada.nextInt();
		System.out.println("Digite outro número: ");
		n2 = entrada.nextInt();
		
		if(n1<n2) {
			menor = n1;
			System.out.println("n1 - "+menor+" é o menor número");
		}
		else {
			menor = n2;
			System.out.println("n2 - "+menor+" é o menor número");
		}

	}

}
