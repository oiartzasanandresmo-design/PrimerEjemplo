import java.util.InputMismatchException;
import java.util.Scanner;

public class ejercicio2 {

	public static void main(String[] args) {
		
		int num1 = pedirNumero(); int num2 = pedirNumero();
		
		
		if(num1 > num2) {
			System.out.println(num1 + " es mayor que " + num2);
		}else if(num1 < num2) {
			System.out.println(num1 + " es menor que " + num2);
		}else {
			System.out.println("Ambos numeros son iguales");
		}

	}
	public static int pedirNumero() {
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
