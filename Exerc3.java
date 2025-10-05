package Lista1;

import java.util.Scanner;

public class Exerc3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		double n1, n2, n3, soma;
		
		System.out.println("Digite o primeiro número: ");
		n1 = entrada.nextDouble();
		System.out.println("Digite o segundo número: ");
		n2 = entrada.nextDouble();
		System.out.println("Digite o terceiro número: ");
		n3 = entrada.nextDouble();
		
		soma = n1 + n2 + n3;
		
		System.out.println("A soma dos números digitados é: "+ soma);

	}

}
