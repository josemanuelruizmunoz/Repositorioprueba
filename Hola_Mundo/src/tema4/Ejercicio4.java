package tema4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double salarionorm;
		int horas;
		int extras;
		int salextra;
		System.out.println("Introduce el numero de horas trabajadas:");
		horas = sc.nextInt();

		if (horas <= 40) {
			salarionorm = (horas * 12);
			System.out.println("Has trabajado: " + horas + " Horas, y tu salario es de: " + salarionorm + "Euros");
		} else if (horas >= 41)
			;
		salarionorm = 40 * 12;
		extras = (horas - 40) * 16;
		System.out
				.println("Has trabajado: " + horas + " Horas, y tu salario es de: " + (extras + salarionorm) + "Euros");
		sc.close();
	}
}
