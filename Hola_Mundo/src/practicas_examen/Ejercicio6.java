package practicas_examen;
import java.util.Scanner;
public class Ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		
		int num, contador=0;
		
		do {
			System.out.println("Introduce un numero: ");
			num = sc.nextInt();
			contador=contador+num;
		} while (num!=0);
		System.out.println("La suma de los numeros introducidos es: "+contador);
		sc.close();
	}
	


}
