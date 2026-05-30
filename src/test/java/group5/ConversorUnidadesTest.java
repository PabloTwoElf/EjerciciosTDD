package group5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConversorUnidadesTest {

    private ConversorUnidades conversor;

    @BeforeEach
    void setUp() {
        conversor = new ConversorUnidades();
    }

    // --- Ciclo 1: metrosACentimetros - Roberto Guana ---

    @Test
    void metrosACentimetros_valorValido_retornaConversionCorrecta() {
        assertEquals(100.0, conversor.metrosACentimetros(1.0), 0.001);
    }

    @Test
    void metrosACentimetros_cero_retornaCero() {
        assertEquals(0.0, conversor.metrosACentimetros(0.0), 0.001);
    }

    @Test
    void metrosACentimetros_valorNegativo_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> conversor.metrosACentimetros(-1.0));
    }

    // --- Ciclo 2: metrosAMilimetros - Andres Jimenez ---

    @Test
    void metrosAMilimetros_valorValido_retornaConversionCorrecta() {
        assertEquals(1000.0, conversor.metrosAMilimetros(1.0), 0.001);
    }

    @Test
    void metrosAMilimetros_decimales_retornaConversionCorrecta() {
        assertEquals(500.0, conversor.metrosAMilimetros(0.5), 0.001);
    }

    @Test
    void metrosAMilimetros_valorNegativo_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> conversor.metrosAMilimetros(-2.0));
    }

    // --- Ciclo 3: centimetrosAMilimetros - Galo Guevara ---

    @Test
    void centimetrosAMilimetros_valorValido_retornaConversionCorrecta() {
        assertEquals(10.0, conversor.centimetrosAMilimetros(1.0), 0.001);
    }

    @Test
    void centimetrosAMilimetros_cincuenta_retornaCincociontos() {
        assertEquals(500.0, conversor.centimetrosAMilimetros(50.0), 0.001);
    }

    @Test
    void centimetrosAMilimetros_valorNegativo_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> conversor.centimetrosAMilimetros(-5.0));
    }

    // --- Ciclo 4: milimetrosAMetros - Pablo Criollo ---

    @Test
    void milimetrosAMetros_valorValido_retornaConversionCorrecta() {
        assertEquals(1.0, conversor.milimetrosAMetros(1000.0), 0.001);
    }

    @Test
    void milimetrosAMetros_quinientos_retornaMediMetro() {
        assertEquals(0.5, conversor.milimetrosAMetros(500.0), 0.001);
    }

    @Test
    void milimetrosAMetros_valorNegativo_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> conversor.milimetrosAMetros(-100.0));
    }
}
