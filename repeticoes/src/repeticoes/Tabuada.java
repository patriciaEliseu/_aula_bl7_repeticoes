package repeticoes;

import java.util.Scanner;


public class Tabuada {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		int number;
		System.out.println("Digite um numero inteiro:");
		
		number = leia.nextInt();
		
		for(int contador =1; contador <= 10; contador ++) {
		
		System.out.printf("%d x %d = %d%n", number, contador, number * contador);
		
		}
		leia.close();
	}

}
