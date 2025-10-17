package carpeta_saludo;

public class Tabla_Colores {
	public static void main(String [] args) {
		System.out.println("|--------------------------------------------|");
		System.out.println("|  Código  |  Color  |  Código  |    Color   |");
		System.out.println("|--------------------------------------------|");
		System.out.print  ("|    30    | \033[30m negro \033[39;49m |");
		System.out.println("    90   |\033[90m negro claro \033[39;49m|");
		System.out.println("|--------------------------------------------|");
		System.out.print  ("|    31    | \33[31m rojo \033[39;49m  |");
		System.out.println("    91   |\033[91m verde claro \033[39;49m|");
	}
}