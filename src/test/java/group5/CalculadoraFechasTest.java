package group5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraFechasTest {

    private CalculadoraFechas calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraFechas();
    }

    // --- Ciclo 1: sumarDias - Andres Jimenez ---

    @Test
    void sumarDias_fechaValida_retornaFechaCorrecta() {
        LocalDate fecha = LocalDate.of(2024, 1, 1);
        LocalDate resultado = calculadora.sumarDias(fecha, 10);
        assertEquals(LocalDate.of(2024, 1, 11), resultado);
    }

    @Test
    void sumarDias_cero_retornaMismaFecha() {
        LocalDate fecha = LocalDate.of(2024, 6, 15);
        assertEquals(fecha, calculadora.sumarDias(fecha, 0));
    }

    @Test
    void sumarDias_fechaNula_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.sumarDias(null, 5));
    }

    // --- Ciclo 2: restarDias - Galo Guevara ---

    @Test
    void restarDias_fechaValida_retornaFechaCorrecta() {
        LocalDate fecha = LocalDate.of(2024, 1, 11);
        LocalDate resultado = calculadora.restarDias(fecha, 10);
        assertEquals(LocalDate.of(2024, 1, 1), resultado);
    }

    @Test
    void restarDias_cero_retornaMismaFecha() {
        LocalDate fecha = LocalDate.of(2024, 3, 20);
        assertEquals(fecha, calculadora.restarDias(fecha, 0));
    }

    @Test
    void restarDias_fechaNula_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.restarDias(null, 5));
    }

    // --- Ciclo 3: diasEntre - Pablo Criollo ---

    @Test
    void diasEntre_fechasDistintas_retornaDiferenciaCorrrecta() {
        LocalDate f1 = LocalDate.of(2024, 1, 1);
        LocalDate f2 = LocalDate.of(2024, 1, 11);
        assertEquals(10, calculadora.diasEntre(f1, f2));
    }

    @Test
    void diasEntre_mismaFecha_retornaCero() {
        LocalDate fecha = LocalDate.of(2024, 5, 1);
        assertEquals(0, calculadora.diasEntre(fecha, fecha));
    }

    @Test
    void diasEntre_ordenInvertido_retornaValorAbsoluto() {
        LocalDate f1 = LocalDate.of(2024, 1, 11);
        LocalDate f2 = LocalDate.of(2024, 1, 1);
        assertEquals(10, calculadora.diasEntre(f1, f2));
    }

    // --- Ciclo 4: esAnterior - Paul Larrea ---

    @Test
    void esAnterior_fecha1AntesQueFecha2_retornaTrue() {
        LocalDate f1 = LocalDate.of(2024, 1, 1);
        LocalDate f2 = LocalDate.of(2024, 12, 31);
        assertTrue(calculadora.esAnterior(f1, f2));
    }

    @Test
    void esAnterior_fecha1DespuesQueFecha2_retornaFalse() {
        LocalDate f1 = LocalDate.of(2025, 1, 1);
        LocalDate f2 = LocalDate.of(2024, 1, 1);
        assertFalse(calculadora.esAnterior(f1, f2));
    }

    @Test
    void esAnterior_fechasIguales_retornaFalse() {
        LocalDate fecha = LocalDate.of(2024, 6, 1);
        assertFalse(calculadora.esAnterior(fecha, fecha));
    }

    @Test
    void esAnterior_fechaNula_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.esAnterior(null, LocalDate.now()));
    }
}
