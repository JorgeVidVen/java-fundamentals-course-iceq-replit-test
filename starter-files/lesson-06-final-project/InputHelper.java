import java.util.Scanner;

/*
 * Pequeña clase de apoyo para entrada por consola.
 *
 * Game pide información; InputHelper se encarga de cómo se lee esa información.
 * Esto mantiene el uso de Scanner en un lugar predecible.
 *
 * Limitación del starter:
 * readNumber espera un número entero válido. Más adelante esto puede mejorar
 * con manejo de errores, pero la primera versión mantiene el flujo fácil de leer.
 */
public class InputHelper {
    private Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readText(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public int readNumber(String message) {
        System.out.print(message);
        // Nota del starter:
        // Si el usuario escribe texto en vez de un número, Java lanzará
        // NumberFormatException. La solución completa puede mejorar esto después.
        return Integer.parseInt(scanner.nextLine());
    }
}
