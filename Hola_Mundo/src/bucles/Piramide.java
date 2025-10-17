package bucles;
import java.util.Scanner;
public class Piramide {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduzca el numero del lado: ");
		int n = sc.nextInt();
		
		for (int i = 0; i < n; i++) {
			System.out.println();
			System.out.print("*");
			
			for (int j = 1; j < n; j++) {
				System.out.print("*");
			}
		}
	}

}
