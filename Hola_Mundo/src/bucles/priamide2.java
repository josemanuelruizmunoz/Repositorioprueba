package bucles;

import java.util.Scanner;

public class priamide2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   Scanner sc = new Scanner(System.in);
	        System.out.print("Altura de la pirámide: ");
	        int n = sc.nextInt(); // número de filas
	        sc.close();

	        for (int i = 1; i <= n; i++) {
	            // imprimir espacios
	            for (int s = 0; s < n - i; s++) {
	                System.out.print(" ");
	            }
	            // imprimir asteriscos (2*i - 1)
	            for (int a = 0; a < 2 * i - 1; a++) {
	                System.out.print("*");
	            }
	            System.out.println();
	        }
	    }
	}


