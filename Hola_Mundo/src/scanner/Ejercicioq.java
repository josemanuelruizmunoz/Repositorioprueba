package scanner;
import java.util.Scanner;
public class Ejercicioq {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner consola = new Scanner(System.in);
		double precio, iva, resultado;
		System.out.println("\n Introduzca el precio");
		precio = consola.nextDouble();
		System.out.println("\n Introduzca el IVA");
		iva = consola.nextDouble();
		iva /= 100;
		resultado = precio + (precio*iva);
		System.out.println("\n El precio com iva es: " + (int)resultado);
		consola.close();
	}

}
