import java.util.InputMismatchException;
import java.util.Scanner;

public class ejercicio3 {

	public static void main(String[] args) {
		
		double radio = pedirStringaDouble();
		double rCuadrado = Math.pow(radio, 2);
		double area = rCuadrado * Math.PI;
		System.out.println("El area es: " + area);
	
	}
	
	/*
	  *
	 * Recoge una línea del teclado y devueleve su valor en formato Double.
	 * Si no puede convertirlo, pide otra vez un valor de entrada. 
	 * 
	 */
	 
	public static  double pedirStringaDouble() {
		
			Scanner teclado = new Scanner(System.in);
		do {
			
			try {
				System.out.print("Introduce el radio del circulo: ");
				String intro = teclado.nextLine();
				double radio = Double.parseDouble(intro);
				teclado.close();
				return radio;
				
			}catch (Exception e){
				System.out.println("Letras no porafvor...");
			}
		}while(true);
	}
	
}
