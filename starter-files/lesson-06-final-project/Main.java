/*
 * Lección 06: Proyecto final
 *
 * Objetivo:
 * Mantener pequeño el punto de entrada. Main solo inicia el programa.
 *
 * Contexto:
 * Un proyecto completo de consola puede volverse difícil de leer si toda la
 * lógica se escribe en main. Este archivo delega el flujo real a Game.
 *
 * Trabajo del estudiante:
 * Normalmente no hace falta cambiar este archivo. Si algo falla, revisa primero
 * Game.
 */

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
}
