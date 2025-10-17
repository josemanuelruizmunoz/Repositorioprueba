package variables;
import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double parcial1, parcial2, parcial3, parciales ; 
		double examen;
		double trabajo;
		double notafinal;
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduzca la nota de la parcial 1: ");
		 parcial1 = sc.nextDouble();
		System.out.println("Introduzca la nota de la parcial 2: ");
		parcial2 = sc.nextDouble();
		System.out.println("Introduzca la nota de la parcial 3: ");
		parcial3 = sc.nextDouble();
		System.out.println("Introduzca la nota del examen final: ");
		examen = sc.nextDouble();
		System.out.println("Introduzca la nota del trabajop final :");
		trabajo = sc.nextDouble();
		parciales = (parcial1 + parcial2 + parcial3);
		notafinal = (parciales*0.55)+ (examen*0.30)+(trabajo*0.15) /3;
		
		System.out.printf("La nota final es: %.2f", notafinal);
		sc.close();
	}

}
