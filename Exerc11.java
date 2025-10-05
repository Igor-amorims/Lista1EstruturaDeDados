package Lista1;

import java.util.Scanner;

public class Exerc11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		double vlrEmprestimo, Nprestacoes, tx;
		double vlrPrestacao, vlrTotal = 0;
		
		System.out.println("Digite o valor do empréstimo: ");
		vlrEmprestimo = entrada.nextDouble();
		System.out.println("Digite o número de prestações que deseja pagar: ");
		Nprestacoes = entrada.nextDouble();
		System.out.println("Digite a taxa de juros (%): ");
		tx = entrada.nextDouble();
		
		tx = tx/100 * vlrEmprestimo;
		
		vlrPrestacao = vlrEmprestimo / Nprestacoes;
		System.out.println("1°	-	"+vlrPrestacao);
		vlrTotal = vlrTotal + vlrPrestacao;
		
		for(int i = 1; i < Nprestacoes; i++) {
			vlrPrestacao = vlrPrestacao + tx;
			System.out.println(i+1+"°	-	"+vlrPrestacao);
			vlrTotal = vlrTotal + vlrPrestacao;
		}
		System.out.println("Valor total do emprestimo: "+vlrTotal);
		
	}

}
