package practicas_examen;
import java.util.Scanner;
public class Ejercicio7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		int num, contador = 0;
		
		do {
			System.out.println("Intruduce un numero");
			num = sc.nextInt();
			contador = contador+num/2;
		} while (num>0);
			System.out.println("La media de los numeros introducidos es: "+contador);
			sc.close();
	}

}
