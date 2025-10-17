package tema4;
import java.util.Scanner;
public class Ejercicio10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double n1, n2, media;
		String res;
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Introduzca la primera nota: ");
		n1 = sc.nextDouble();
		
		System.out.println("Introduce la segunda nota: ");
		n2 = sc.nextDouble();
		
		media = (n1+n2)/2;
		
		if (media>=0 && media <5) {
			System.out.println("¿Cual a sido el resultado de la recuperación?(Apto/NoApto): No Apto ");
			System.out.println("Tu nota de Programación es un: "+media);
		} else if (media>=5 && media <10) {
			System.out.println("¿Cual a sido el resultado de la recuperación?(Apto/NoApto): Apto ");
			System.out.println("Tu nota de Programación es un: "+media);
		} 

		}
	}


