import java.util.InputMismatchException;
import java.util.Scanner;

public class ejercicio4 {

	public static void main(String[] args) {
		int num = 1;
		
		System.out.println("Incremento hecho con while:");
		while (num <=10) {
			System.out.print(num + " ");
		num++;
		}
		
		System.out.println();
		System.out.println("Decremento hecho con for: " );
		for(int i= 10; i>=0; i--) {
			System.out.print(i + " ");
		}
		
		int numero = pedirNumerocifra();
		int cifra = 0;
		
		while (numero !=0) {
			numero/=10;
			cifra++;
		}
		System.out.println("El número introducido tiene la cantidad de " + cifra + " cifra/s");
		
	}
	public static int pedirNumerocifra() {
		Scanner teclado = new Scanner(System.in);
		int numero = 0;
		boolean valido = false;
		
		while(!valido) {
			try {
				System.out.println();
				System.out.println("Introduce un número: ");
				numero=teclado.nextInt();
				if(numero>=0) {
					valido = true;
				}else {
					System.out.println("Introduce  un número positivo");
				}
			}catch(InputMismatchException ie) {
				System.out.println("Error. Introduce un número");
				teclado.nextLine();
			}
		}
		return numero;
	}
	
}

