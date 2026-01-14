import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio9 {

	public static void main(String[] args){
		int numeroT = pedirNum();
		
		for (int i = 1; i <= numeroT; i++){
			for (int j = 1; i <= numeroT - i; j++){
				System.out.println(" ");
			}
			for(int k = 1; k <=2 * i - 1; k++){
				System.out.println("*");
			}
			System.out.println();
		}
	}
	public static int pedirNum(){
		Scanner teclado = new Scanner(System.in);
		int numero = 0;
		boolean valido = false;
	
		do {
			try {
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
		}while(!valido);
		return numero;
	}
}




