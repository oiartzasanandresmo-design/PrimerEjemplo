import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio10 {

	 public static int leerEdad(Scanner teclado, int i) {
	        int edad = 0;
	        boolean entradaValida = false;
	       do {
	            try {
	                System.out.printf("Introduce la edad del estudiante #%d (18-35): ", i + 1);
	                edad = teclado.nextInt();
	                if (edad >= 18 && edad <= 35) {
	                    entradaValida = true;
	                } else {
	                    System.out.println(" Edad fuera del rango. Debe estar entre 18 y 35 años.");
	                }
	            } catch (InputMismatchException e) {
	                System.out.println(" Error: Debes introducir un número entero válido.");
	                teclado.nextLine();
	            }
	        } while (!entradaValida);
	        return edad;
	    }
	    public static double calcularMedia(int[] edades) {
	        int suma = 0;
	        for (int edad : edades) {
	            suma += edad;
	        }
	        return (double) suma / edades.length;
	    }
	    public static void imprimirEdad(int[] edades, double media) {
	        System.out.println("\n--- Resultados del Análisis de Edades ---");
	        System.out.println(" Listado de edades introducidas:");
	        for (int i = 0; i < edades.length; i++) {
	            System.out.printf("Estudiante #%d: %d años\n", i + 1, edades[i]);
	        }
	        System.out.println("---");
	        System.out.printf(" La media de edad de los %d estudiantes es: %.2f años\n", edades.length, media);
	    }
	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);
	        int NUM_ESTUDIANTES = 20;
	        int[] edades = new int[NUM_ESTUDIANTES];
	        System.out.println(" Iniciando la lectura de edades de 20 estudiantes.");
	        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
	            edades[i] = leerEdad(teclado, i);
	        }
	        double media = calcularMedia(edades);
	        imprimirEdad(edades, media);
	        teclado.close();
	    }
}
