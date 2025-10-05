package Lista1;

import java.util.Scanner;

public class Exerc4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		double n1, n2, soma, sub, mult, div;
		
		System.out.println("DIgite n1: ");
		n1 = entrada.nextDouble();
		System.out.println("Digite n2: ");
		n2 = entrada.nextDouble();
		
		soma = n1 + n2;
		sub = n1 - n2;
		mult = n1 * n2;
		div = n1 / n2;
		
		System.out.println("Resultados das operações:");
		System.out.println("Soma: "+soma);
		System.out.println("Subtração: "+sub);
		System.out.println("Multiplicação: "+mult);
		System.out.println("Divisão: "+div);

	}

}
