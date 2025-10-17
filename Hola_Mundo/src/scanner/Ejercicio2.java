package scanner;
import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		double n1, n2, n3, total;
		System.out.printf("Introduce el primer nuemro: ");
		n1 = sc.nextDouble();
		System.out.printf("Introduce el segundo nuemro: ");
		n2 = sc.nextDouble();
		System.out.printf("Introduce el tercer nuemro: ");
		n3 = sc.nextDouble();
		
		total = (n1+n2+n3)/3;
		System.out.printf("El resultado es: "+ (double) total);
		sc.close();
	}

}
