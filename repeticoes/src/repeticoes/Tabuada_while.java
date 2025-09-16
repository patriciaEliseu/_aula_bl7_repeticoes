package repeticoes;

import java.util.Scanner;


public class Tabuada_while {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		int number;
		int contador = 1;
		
		System.out.println("Digite um numero inteiro:");
		
		number = leia.nextInt();
		
		while(contador <=10) {
		
		System.out.printf("%d x %d = %d%n", number, contador, number * contador);
		contador ++;
		
		}
		leia.close();
	}

}
