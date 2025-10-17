package scanner;
import java.util.Scanner;

public class EjercicioClases {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//Pide 2 valores que son strin y multiplicarlos.
		Scanner sc = new Scanner(System.in);
		String valor1, valor2;
		int resultado;
		System.out.println("Escribe el primer numero:");
		valor1 = sc.next();
		int n1 =Integer.parseInt(valor1);
		System.out.println("Escribe el segundo numero:");
		valor2 = sc.next();
		int n2 = Integer.parseInt(valor2);
		resultado = (n1*n2);
		System.out.println("El resultado es: "+ resultado);
		sc.close();
		

	}

}
