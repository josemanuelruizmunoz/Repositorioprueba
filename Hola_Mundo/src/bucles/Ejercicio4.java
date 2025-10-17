package bucles;

import java.util.Scanner;
public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		int cod;
		
		for (int i = 0; i < 4; i++) {
			System.out.println("Introduce el codigo de la caja fuerte: ");
			cod = sc.nextInt();
			if (cod == 2508) {
				System.out.println("¡La caja fuerte se a abierto con exito!");
				i = 4;
			}else {
				System.out.println("¡Error!");
			}
		
			
		}
	}

}
