import java.util.Scanner;

/*
 * Coordina el proyecto final de consola.
 *
 * Main no debe contener todo el programa. Esta clase mantiene el flujo:
 * mensaje de bienvenida, creación del jugador, rondas, puntaje y cierre.
 *
 * Trabajo del estudiante:
 * Agrega aquí el flujo faltante del proyecto final después de entender Player
 * e InputHelper. Mantén cada responsabilidad en la clase que corresponde.
 */
public class Game {
    private Scanner scanner;
    private InputHelper inputHelper;

    public Game() {
        scanner = new Scanner(System.in);
        inputHelper = new InputHelper(scanner);
    }

    public void start() {
        GameMessage.printWelcome();

        String name = inputHelper.readText("Escribe tu nombre de jugador: ");
        Player player = new Player(name);

        System.out.println("Hola, " + player.getName() + ". Este es el inicio del proyecto final.");
        System.out.println("En este archivo se completarán rondas, reglas, intentos y puntaje.");
        System.out.println("Cada responsabilidad debe mantenerse en la clase correcta.");

        scanner.close();
    }
}
