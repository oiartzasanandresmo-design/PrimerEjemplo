import java.util.InputMismatchException;
import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		
		
		Scanner teclado = new Scanner(System.in);
		int num1 = 0; int num2 = 0;
		int suma; int resta; int multiplicación; int división; int módulo;
		boolean repetición = true;
		do {
		 try {
			 System.out.print("Introduce un número: ");
			 num1 = teclado.nextInt();
		
			 System.out.print("Introduce otro número: ");
			 num2 = teclado.nextInt();
			 
			 repetición = false;
			 
		 }catch (InputMismatchException e) {
			 System.out.println("Solo se pueden introducir números.");
			 teclado.nextLine();
		 }catch(Exception e) {
			 e.printStackTrace();
			 teclado.nextLine();
		 }
		}while(repetición == true);
		 suma = num1 + num2;
		 System.out.println("El resultado de la suma es: "+ suma);
		 resta = num1 - num2;
		 System.out.println("El resultado dela resta es: " + resta);
		 multiplicación = num1 * num2;
		 System.out.println("El resultado de la multiplicación es: " + multiplicación);
		
		if ( num2 == 0) {
		System.out.println("No se puede hacer calculos con un número 0 en un divisor");
		}else {
		
		división = num1 / num2;
		System.out.println("El resultado de la división: " + división);
		módulo = num1 % num2;
		System.out.println("El resultado del módulo es: " + módulo);
		}
		teclado.close();
	}

}
