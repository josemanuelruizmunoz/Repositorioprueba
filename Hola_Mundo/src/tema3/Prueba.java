package tema3;

import java.util.Scanner;

public class Prueba {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double nota;
		Scanner sc = new Scanner(System.in);

		System.out.println("Introduce una nota: ");
		nota = sc.nextDouble();

		if (nota >= 0 && nota < 5) {
			System.out.println("Suspenso");
		} else if (nota >= 5 && nota < 7) {
			System.out.println("Aprobado");
		} else if (nota >= 7 && nota < 9) {
			System.out.println("Notable");
		} else if (nota >= 9 && nota >= 10) {
			System.out.println("Excelente");
		}
		sc.close();
	}

}
