package practicas_examen;
import java.util.Scanner;
public class Ejercicio1_ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num;
		do {
			System.out.println("Introduzca un numero : ");
			num = sc.nextInt();
			if (num>0) {
				int cuadrado = num*num;
				System.out.println("El cuadrado es; "+cuadrado);
			}
		} while (num>=0);
			System.out.println("Fin");
			sc.close();
	}

}
