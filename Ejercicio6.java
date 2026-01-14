import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
	
	System.out.println("Cuantas ventas has hecho?");
	int cantidadVentas = pedirNumero();
	int [] ventas = new int[cantidadVentas];
	
	int suma = 0;
	int numero = 0;
	//Usando array
	for(int i = 0; i < ventas.length; i++) {
	  numero = pedirNum();
	 ventas[i]=numero;
	}
	for (int i = 0; i < ventas.length; i++) {
		suma = suma + ventas[i];
	}
		
	//Forma sin usar array
		/*for (int i = 1; i<=cantidadVentas; i++) {
			numero = pedirNumero();
			suma = suma + numero;
		}*/
		System.out.println("Cantidad de ventas: " + suma);
	}
		public static int pedirNumero() {
			Scanner teclado = new Scanner(System.in);
			int numero;
		
			do {
				try {
					numero=teclado.nextInt();
					if (numero >=0) {
						return numero;
					}else {
						System.out.println("Introduzca un numero entero y que sea posittivo por favor.");
					}
				}catch (InputMismatchException e) {
					System.out.println("Solo se pueden introducir números.");
					teclado.nextLine();
				}catch(Exception e) {
					e.printStackTrace();
					teclado.nextLine();
			 }
			}while( true);
		
	
		}
		public static int pedirNum() {
			Scanner teclado = new Scanner(System.in);
			int numero;
		
			do {
				try {
					System.out.println("dame un numero");
					numero=teclado.nextInt();
					return numero;
				}catch (InputMismatchException e) {
					System.out.println("Solo se pueden introducir números.");
					teclado.nextLine();
				}catch(Exception e) {
					e.printStackTrace();
					teclado.nextLine();
			 }
			}while( true);
		}
}
