package practicas_examen;
import java.util.Scanner;
public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num, contador = 0;
		
		do {
			System.out.println("Introduzca un numero");
			num = sc.nextInt();
			
			if (num>0) {
			contador++;
			}
		} while (num>=0);
		System.out.println("Numeros introducidos: "+contador);
	}	
	

}
