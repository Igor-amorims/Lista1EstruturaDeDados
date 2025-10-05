package Lista1;

import java.util.Scanner;

public class Exerc5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		int n1, n2, result=0;
		char sinalOperacao;
		
		System.out.println("Digite n1: ");
		n1 = entrada.nextInt();
		System.out.println("Digite n2: ");
		n2 = entrada.nextInt();
		System.out.println("Digite um sinal de operação (+, -, *, /): ");
		sinalOperacao = entrada.next().charAt(0);
		
		if(sinalOperacao == '*' ) {
			result = n1*n2;
		System.out.print(n1+" "+sinalOperacao+" "+n2+" = "+result);
		}
		else {
			if(sinalOperacao == '+') {
				result = n1 + n2;
				System.out.println(n1+" "+sinalOperacao+" "+n2+" = "+result);
			}
			else {
				if(sinalOperacao == '-') {
					result = n1 - n2;
					System.err.println(n1+" "+sinalOperacao+" "+n2+" = "+result);;
				}
				else {
					if(sinalOperacao == '/') {
						result = n1 / n2;
						System.out.println(n1+" "+sinalOperacao+" "+n2+" = "+result);
						
					}
				}
			}
		}


	}

}
