package bucles;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, contadorpos = 0, contadorneg = 0;
		for (int i = 0; i < 10; i++) {
			System.out.printf("Introduce un valor: ");
			n = sc.nextInt();
			if (n > 0) {
				System.out.println("Es positivo");
				contadorpos++;
			} else if (n < 0) {
				System.out.println("Es negativo");
				contadorneg++;
			} else {
				System.out.println("Es O");
			}
			System.out.println("Numeros positivos: "+ contadorpos);
			System.out.println("Numeros negativos: "+ contadorneg);

		}
		sc.close();
	}

}
