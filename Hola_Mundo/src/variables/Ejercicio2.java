package variables;
import java.util.Scanner;
public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int mujeres;
		int hombres;
		int total;
		double promh,promm;
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce cuantos hombre hay: ");
		hombres = sc.nextInt();
		System.out.println("Introduce cuantas mujeres hay: ");
		mujeres = sc.nextInt();
		total = hombres + mujeres;
		promh = (double) (hombres*100)/total;
		promm = (double) (mujeres*100)/total;
		
		System.out.printf("El porcentaje de hombre es :%.2f", promh);
		System.out.printf("\nEl porcentaje de mujeres es :%.2f", promm);
	}

}
