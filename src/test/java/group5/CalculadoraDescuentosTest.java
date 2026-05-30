package group5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraDescuentosTest {

    private CalculadoraDescuentos calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraDescuentos();
    }

    // --- Ciclo 1: aplicarDescuentoPorcentaje - Andres Jimenez ---

    @Test
    void aplicarDescuentoPorcentaje_montoValido_retornaMontoReducido() {
        double resultado = calculadora.aplicarDescuentoPorcentaje(100.0, 10.0);
        assertEquals(90.0, resultado, 0.001);
    }

    @Test
    void aplicarDescuentoPorcentaje_cero_retornaMismoMonto() {
        double resultado = calculadora.aplicarDescuentoPorcentaje(100.0, 0.0);
        assertEquals(100.0, resultado, 0.001);
    }

    @Test
    void aplicarDescuentoPorcentaje_porcentajeInvalido_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.aplicarDescuentoPorcentaje(100.0, 150.0));
    }

    // --- Ciclo 2: aplicarDescuentoFijo - Galo Guevara ---

    @Test
    void aplicarDescuentoFijo_montoValido_retornaMontoReducido() {
        double resultado = calculadora.aplicarDescuentoFijo(100.0, 5.0);
        assertEquals(95.0, resultado, 0.001);
    }

    @Test
    void aplicarDescuentoFijo_descuentoMayorAlMonto_retornaCero() {
        double resultado = calculadora.aplicarDescuentoFijo(3.0, 10.0);
        assertEquals(0.0, resultado, 0.001);
    }

    @Test
    void aplicarDescuentoFijo_descuentoNegativo_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.aplicarDescuentoFijo(100.0, -5.0));
    }

    // --- Ciclo 3: aplicarDescuentoAcumulado - Pablo Criollo ---

    @Test
    void aplicarDescuentoAcumulado_ambosDescuentos_retornaResultadoCorrecto() {
        // 200 - 10% = 180 - 5 = 175
        double resultado = calculadora.aplicarDescuentoAcumulado(200.0, 10.0, 5.0);
        assertEquals(175.0, resultado, 0.001);
    }

    @Test
    void aplicarDescuentoAcumulado_sinPorcentaje_aplicaSoloFijo() {
        double resultado = calculadora.aplicarDescuentoAcumulado(100.0, 0.0, 10.0);
        assertEquals(90.0, resultado, 0.001);
    }

    @Test
    void aplicarDescuentoAcumulado_parametrosInvalidos_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.aplicarDescuentoAcumulado(-50.0, 10.0, 5.0));
    }

    // --- Ciclo 4: obtenerPrecioFinal - Paul Larrea ---

    @Test
    void obtenerPrecioFinal_descuentosCombinados_retornaPrecioFinal() {
        double resultado = calculadora.obtenerPrecioFinal(150.0, 20.0, 10.0);
        // 150 - 20% = 120 - 10 = 110
        assertEquals(110.0, resultado, 0.001);
    }

    @Test
    void obtenerPrecioFinal_sinDescuentos_retornaMismoMonto() {
        double resultado = calculadora.obtenerPrecioFinal(100.0, 0.0, 0.0);
        assertEquals(100.0, resultado, 0.001);
    }
}
