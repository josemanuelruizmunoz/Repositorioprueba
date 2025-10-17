package practicas_examen;
import java.util.Scanner;
class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int n, num;
		System.out.println("Introduzca un numero: ");
		n = sc.nextInt();
		
		do {
			System.out.println("¿Que numero es?");
			num = sc.nextInt();
			
			if (num > n) {
				System.out.println("El numero es menor");
			}else if (num < n) {
				System.out.println("El numero es mayor");
			}
		} while (num!=n);
			System.out.println("Felicidades, has superado el juego.");
			sc.close();
	}

}
