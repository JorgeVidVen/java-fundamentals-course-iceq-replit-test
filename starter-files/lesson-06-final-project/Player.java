/*
 * Lección 06: Player encapsulado
 *
 * Objetivo:
 * Proteger los datos del objeto con campos private y exponer comportamiento
 * mediante métodos.
 *
 * Contexto:
 * Encapsulación significa que otras clases no deben cambiar directamente los
 * datos internos de Player. Game puede pedir a Player que agregue puntos, pero
 * Player decide si el cambio es válido.
 *
 * Trabajo del estudiante:
 * 1. Completa el constructor.
 * 2. Mantén name y score como private.
 * 3. Devuelve datos mediante getters.
 * 4. Cambia score solo mediante addScore.
 * 5. Ignora puntos negativos para que el objeto proteja su propio estado.
 */

public class Player {
    private String name;
    private int score;

    public Player(String name) {
        // TODO 1: Asigna el parámetro name a this.name.
        // TODO 2: Inicializa score con 0.
        
    }

    public String getName() {
        return this.name;
    }

    public void addScore(int points) {
        // TODO 3: Suma points a score solo cuando points sea mayor que 0.
        
    }
}
