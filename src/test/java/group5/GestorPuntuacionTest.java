package group5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GestorPuntuacionTest {

    private GestorPuntuacion gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorPuntuacion();
    }

    // --- Ciclo 1: sumarPuntos - Paul Larrea ---

    @Test
    void sumarPuntos_jugadorNuevo_registraPuntos() {
        gestor.sumarPuntos("Mario", 10);
        assertEquals(10, gestor.obtenerPuntos("Mario"));
    }

    @Test
    void sumarPuntos_jugadorExistente_acumulaPuntos() {
        gestor.sumarPuntos("Mario", 10);
        gestor.sumarPuntos("Mario", 5);
        assertEquals(15, gestor.obtenerPuntos("Mario"));
    }

    @Test
    void sumarPuntos_puntosNegativos_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> gestor.sumarPuntos("Mario", -5));
    }

    // --- Ciclo 2: restarPuntos - Roberto Guana ---

    @Test
    void restarPuntos_puntosSuficientes_reduceCorrectamente() {
        gestor.sumarPuntos("Luigi", 20);
        gestor.restarPuntos("Luigi", 8);
        assertEquals(12, gestor.obtenerPuntos("Luigi"));
    }

    @Test
    void restarPuntos_puntosInsuficientes_noPermiteNegativo() {
        gestor.sumarPuntos("Luigi", 5);
        gestor.restarPuntos("Luigi", 20);
        assertEquals(0, gestor.obtenerPuntos("Luigi"));
    }

    @Test
    void restarPuntos_puntosNegativos_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> gestor.restarPuntos("Luigi", -3));
    }

    // --- Ciclo 3: obtenerPuntos - Andres Jimenez ---

    @Test
    void obtenerPuntos_jugadorSinRegistro_retornaCero() {
        assertEquals(0, gestor.obtenerPuntos("Peach"));
    }

    @Test
    void obtenerPuntos_jugadorConPuntos_retornaPuntosCorrectos() {
        gestor.sumarPuntos("Peach", 30);
        assertEquals(30, gestor.obtenerPuntos("Peach"));
    }

    @Test
    void obtenerPuntos_nombreNulo_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> gestor.obtenerPuntos(null));
    }

    // --- Ciclo 4: reiniciarPuntos - Galo Guevara ---

    @Test
    void reiniciarPuntos_jugadorConPuntos_resetaACero() {
        gestor.sumarPuntos("Bowser", 100);
        gestor.reiniciarPuntos("Bowser");
        assertEquals(0, gestor.obtenerPuntos("Bowser"));
    }

    @Test
    void reiniciarPuntos_jugadorSinRegistro_dejaPuntosEnCero() {
        gestor.reiniciarPuntos("Toad");
        assertEquals(0, gestor.obtenerPuntos("Toad"));
    }

    @Test
    void reiniciarPuntos_nombreVacio_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> gestor.reiniciarPuntos(""));
    }
}
