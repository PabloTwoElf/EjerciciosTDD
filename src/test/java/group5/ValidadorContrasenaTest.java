package group5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorContrasenaTest {

    private ValidadorContrasena validador;

    @BeforeEach
    void setUp() {
        validador = new ValidadorContrasena();
    }

    // --- Ciclo 1: esLongitudValida - Pablo Criollo ---

    @Test
    void esLongitudValida_ochCaracteres_retornaTrue() {
        assertTrue(validador.esLongitudValida("abcdefgh"));
    }

    @Test
    void esLongitudValida_menosDeOcho_retornaFalse() {
        assertFalse(validador.esLongitudValida("abc"));
    }

    @Test
    void esLongitudValida_nulo_retornaFalse() {
        assertFalse(validador.esLongitudValida(null));
    }

    // --- Ciclo 2: contieneNumero - Paul Larrea ---

    @Test
    void contieneNumero_conDigito_retornaTrue() {
        assertTrue(validador.contieneNumero("password1"));
    }

    @Test
    void contieneNumero_sinDigito_retornaFalse() {
        assertFalse(validador.contieneNumero("password"));
    }

    @Test
    void contieneNumero_nulo_retornaFalse() {
        assertFalse(validador.contieneNumero(null));
    }

    // --- Ciclo 3: contieneMayuscula - Roberto Guana ---

    @Test
    void contieneMayuscula_conMayuscula_retornaTrue() {
        assertTrue(validador.contieneMayuscula("Password"));
    }

    @Test
    void contieneMayuscula_sinMayuscula_retornaFalse() {
        assertFalse(validador.contieneMayuscula("password"));
    }

    @Test
    void contieneMayuscula_nulo_retornaFalse() {
        assertFalse(validador.contieneMayuscula(null));
    }

    // --- Ciclo 4: contieneCaracterEspecial - Andres Jimenez ---

    @Test
    void contieneCaracterEspecial_conArroba_retornaTrue() {
        assertTrue(validador.contieneCaracterEspecial("pass@word"));
    }

    @Test
    void contieneCaracterEspecial_sinEspecial_retornaFalse() {
        assertFalse(validador.contieneCaracterEspecial("password1A"));
    }

    @Test
    void contieneCaracterEspecial_nulo_retornaFalse() {
        assertFalse(validador.contieneCaracterEspecial(null));
    }
}
