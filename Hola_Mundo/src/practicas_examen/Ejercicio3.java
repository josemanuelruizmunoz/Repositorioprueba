package practicas_examen;
import java.util.Scanner;
public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num;
		do {
			System.out.println("Introduzca un numero: ");
			num = sc.nextInt();
			if (num %2==0) {
				System.out.println("El numero es par");
			}else {
				System.out.println("El numero es impar");
			}
		} while (num !=0);
		System.out.println("Fin ");
		sc.close();
	}	
	

}
