package tema3;
import java.util.Scanner;
public class Prueba2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int edad;
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Introduce una edad");
		edad = sc.nextInt();
		String s = edad >=18 ? "Eres mayor de edad" : "Eres menor de edad";
		System.out.println(s);
		
		sc.close();
		
		
	}

}
