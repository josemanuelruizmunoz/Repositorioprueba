package tema4;
import java.util.Scanner;
public class Ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		double a, b;
		Scanner sc = new Scanner (System.in);
		System.out.printf("Debes de introducir una ecuación del tipo ax + b = 0"+"\nEscribe el valor de a:");
		a = sc.nextDouble();
		
		System.out.printf("Escribe el valor de b:");
		b = sc.nextDouble();
		
		
		char[] x;
		String numeroString = String.valueOf(x);
		String i = a == 0 ? "No tiene solución real ":numeroString;
		System.out.println(i);
		
		sc.close();

	}

}
