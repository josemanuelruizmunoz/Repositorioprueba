package tema4;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int dia;

		System.out.println(
				"Introduce un día de la semana:('1. Lunes','2. Martes','3. Miercoles','4. Jueves','5. Viernes')");
		dia = sc.nextInt();

		switch (dia) {
		case 1:
			System.out.println("A primera hora toca Fol");
			break;
		case 2:
			System.out.println("A primera hora toca Lenguajes");
			break;
		case 3:
			System.out.println("A primera hora toca Lenguajes");
			break;
		case 4:
			System.out.println("A primera hora toca Programación");
			break;
		case 5:
			System.out.println("A primera hora toca Programación");
			break;
		}
	}
}
