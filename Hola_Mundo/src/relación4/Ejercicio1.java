package relación4;
import java.util.Scanner;
public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		String nombre;
		String saludo = "Hola";
		
		System.out.println("Introduce tu nombre: ");
		
		nombre = sc.nextLine();
		
		System.out.println(saludo+"," + (String)nombre);
		
		sc.close();

	}

}
