package tema4;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int hora;

		System.out.println("Introduzca una hora cualquiera: ");
		hora = sc.nextInt();

		if (hora >= 6 && hora <= 12) {
			System.out.println("Buenos días");

		} else if (hora >= 13 && hora <= 20) {
			System.out.println("Buenas tardes");
		} else if (hora >= 21 && hora <= 23) {
			System.out.println("Buenas noches");
		} else if (hora >= 0 && hora <= 5) {
			System.out.println("Buenas noches");
		}

	}
}