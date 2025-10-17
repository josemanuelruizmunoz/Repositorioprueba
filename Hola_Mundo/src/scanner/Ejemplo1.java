package scanner;

import java.util.Scanner;
public class Ejemplo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner consola = new Scanner(System.in);
		double cafe, tostada, total;
		System.out.println("\nPrecio del cafe");
		cafe = consola.nextDouble();
		System.out.println("\n precio de la tostada");
		tostada = consola.nextDouble();
		total = cafe + tostada;
		System.out.println("\n la cuenta es" + total + "euros");
		}

}
