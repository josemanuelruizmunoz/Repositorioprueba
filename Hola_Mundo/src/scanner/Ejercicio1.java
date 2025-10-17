package scanner;
import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		int n1, n2, n3, total;
		System.out.println("Introduce el primer nuemro: ");
		n1 = sc.nextInt();
		System.out.println("Introduce el segundo nuemro: ");
		n2 = sc.nextInt();
		System.out.println("Introduce el tercer nuemro: ");
		n3 = sc.nextInt();
		
		total = (n1+n2+n3)/3;
		System.out.printf("El resultado es: "+ (double) total);
		sc.close();
	}

}
