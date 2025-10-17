package relación4;
import java.util.Scanner;
public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int edad, dni;
		String letradni;
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Introduce la edad");
		edad = sc.nextInt();
		
		System.out.println("Introduce el DNI (Sin letra)");
		dni = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Introduce la letra del DNI");
		letradni = sc.nextLine();
		
		
		System.out.println("EL DNI es: "+ (dni+letradni));	
		System.out.println("Ls suma del DNI y la Edad es: " +(dni+edad));
		
		sc.close();
	
	}

}
