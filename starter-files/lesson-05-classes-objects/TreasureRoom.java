/*
 * Lección 05: Clase de apoyo
 *
 * Objetivo:
 * Leer una clase ya completada y usarla desde Main.
 *
 * Contexto:
 * Este archivo está casi completo de forma intencional. Su propósito es mostrar
 * que un programa puede tener más de una clase. Player representa a una persona
 * o participante; TreasureRoom representa un lugar con nombre y límite.
 *
 * Trabajo del estudiante:
 * Usa esta clase desde Main después de que Player funcione. Observa cómo el
 * constructor recibe los datos necesarios para crear un objeto útil.
 */

public class TreasureRoom {
    String roomName;
    int secretLimit;

    public TreasureRoom(String roomName, int secretLimit) {
        this.roomName = roomName;
        this.secretLimit = secretLimit;
    }

    public String getDescription() {
        return "Sala: " + roomName + " | Números posibles: 1 a " + secretLimit;
    }
}
