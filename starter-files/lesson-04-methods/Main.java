import java.util.Scanner;

/*
 * Lección 04: Métodos y Scanner
 *
 * Objetivo:
 * Dividir un programa pequeño de consola en acciones con nombre y leer un
 * número desde la consola.
 *
 * Contexto:
 * main debe coordinar el programa, no contener todos los detalles. Un método
 * da nombre a una acción repetida o importante. Scanner permite que el usuario
 * escriba datos.
 *
 * Trabajo del estudiante:
 * - Crea printStartMessage debajo de main.
 * - Llama a printStartMessage desde main.
 * - Lee un número entero con scanner.nextInt().
 * - Imprime el número con una oración clara.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // TODO 1:
        // Llama aquí a printStartMessage().
        
        System.out.println("Ingresa un número entero:");
        // TODO 2:
        // Crea una variable int y asígnale scanner.nextInt().
        
        // TODO 3:
        // Imprime el número ingresado por el usuario.
        // Usa una oración completa, no solo el número.
        
    }
    
    // TODO 4:
    // Crea un método static void llamado printStartMessage.
    // Debe imprimir una o dos líneas que expliquen qué hace el programa.
    
}
