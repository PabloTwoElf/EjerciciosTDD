package group5;

import java.util.HashMap;
import java.util.Map;

/**
 * Ejercicio 3: Sistema de Puntuacion
 * Ciclo 1 (sumarPuntos)     - Paul Larrea
 * Ciclo 2 (restarPuntos)    - Roberto Guana
 * Ciclo 3 (obtenerPuntos)   - Andres Jimenez
 * Ciclo 4 (reiniciarPuntos) - Galo Guevara
 */
public class GestorPuntuacion {

    private final Map<String, Integer> puntuaciones = new HashMap<>();

    // Ciclo 1 - Paul Larrea
    public void sumarPuntos(String jugador, int puntos) {
        if (jugador == null || jugador.isBlank()) {
            throw new IllegalArgumentException("Nombre de jugador invalido");
        }
        if (puntos < 0) throw new IllegalArgumentException("Los puntos no pueden ser negativos");
        puntuaciones.merge(jugador, puntos, Integer::sum);
    }

    // Ciclo 2 - Roberto Guana
    public void restarPuntos(String jugador, int puntos) {
        if (jugador == null || jugador.isBlank()) {
            throw new IllegalArgumentException("Nombre de jugador invalido");
        }
        if (puntos < 0) throw new IllegalArgumentException("Los puntos no pueden ser negativos");
        int actual = puntuaciones.getOrDefault(jugador, 0);
        puntuaciones.put(jugador, Math.max(0, actual - puntos));
    }

    // Ciclo 3 - Andres Jimenez
    public int obtenerPuntos(String jugador) {
        if (jugador == null || jugador.isBlank()) {
            throw new IllegalArgumentException("Nombre de jugador invalido");
        }
        return puntuaciones.getOrDefault(jugador, 0);
    }

    // Ciclo 4 - Galo Guevara
    public void reiniciarPuntos(String jugador) {
        if (jugador == null || jugador.isBlank()) {
            throw new IllegalArgumentException("Nombre de jugador invalido");
        }
        puntuaciones.put(jugador, 0);
    }
}
