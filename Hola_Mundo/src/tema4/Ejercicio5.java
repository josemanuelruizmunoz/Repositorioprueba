package tema4;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double nota1, nota2, nota3, media;

		System.out.println("Introduce la primera nota: ");
		nota1 = sc.nextDouble();

		System.out.println("Introduce la segunda nota: ");
		nota2 = sc.nextDouble();

		System.out.println("Introduce la tercera nota: ");
		nota3 = sc.nextDouble();

		media = (nota1 + nota2 + nota3) / 3;

		if (media >= 0 && media <5) {
			System.out.println("Resultado de la media: Insuficicente");
		} else if (media >= 5 && media <6) {
			System.out.println("Resultado de la media: Suficiente");
		} else if (media >= 6 && media < 7) {
			System.out.println("Resultado de la media: Bien");
		} else if (media >= 7 && media < 9) {
			System.out.println("Resultado de la media: Notable");
		} else if (media >= 9 && media <= 10) {
			System.out.println("Resultado de la media: Sobresaliente");
		}else {
			System.out.println("");
		}
		sc.close();
	}
}
