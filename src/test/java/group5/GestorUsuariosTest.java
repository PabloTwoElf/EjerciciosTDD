package group5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GestorUsuariosTest {

    private GestorUsuarios gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorUsuarios();
    }

    // --- Ciclo 1: agregarUsuario - Galo Guevara ---

    @Test
    void agregarUsuario_datosValidos_registraCorrectamente() {
        gestor.agregarUsuario("Pablo", "pablo@udla.edu.ec");
        assertTrue(gestor.existeUsuario("Pablo"));
    }

    @Test
    void agregarUsuario_correoInvalido_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> gestor.agregarUsuario("Pablo", "correo-invalido"));
    }

    @Test
    void agregarUsuario_usuarioDuplicado_lanzaExcepcion() {
        gestor.agregarUsuario("Pablo", "pablo@udla.edu.ec");
        assertThrows(IllegalStateException.class,
                () -> gestor.agregarUsuario("Pablo", "pablo2@udla.edu.ec"));
    }

    // --- Ciclo 2: esCorreoValido - Pablo Criollo ---

    @Test
    void esCorreoValido_formatoCorrecto_retornaTrue() {
        assertTrue(gestor.esCorreoValido("usuario@dominio.com"));
    }

    @Test
    void esCorreoValido_sinArroba_retornaFalse() {
        assertFalse(gestor.esCorreoValido("usuariodominio.com"));
    }

    @Test
    void esCorreoValido_nulo_retornaFalse() {
        assertFalse(gestor.esCorreoValido(null));
    }

    @Test
    void esCorreoValido_sinDominio_retornaFalse() {
        assertFalse(gestor.esCorreoValido("usuario@"));
    }

    // --- Ciclo 3: actualizarCorreo - Paul Larrea ---

    @Test
    void actualizarCorreo_usuarioExistente_actualizaCorrectamente() {
        gestor.agregarUsuario("Andres", "andres@old.com");
        gestor.actualizarCorreo("Andres", "andres@new.com");
        assertEquals("andres@new.com", gestor.obtenerCorreo("Andres"));
    }

    @Test
    void actualizarCorreo_usuarioInexistente_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> gestor.actualizarCorreo("Fantasma", "fantasma@test.com"));
    }

    @Test
    void actualizarCorreo_nuevoCorreoInvalido_lanzaExcepcion() {
        gestor.agregarUsuario("Galo", "galo@test.com");
        assertThrows(IllegalArgumentException.class,
                () -> gestor.actualizarCorreo("Galo", "invalido"));
    }

    // --- Ciclo 4: eliminarUsuario - Roberto Guana ---

    @Test
    void eliminarUsuario_usuarioExistente_eliminaCorrectamente() {
        gestor.agregarUsuario("Roberto", "roberto@test.com");
        gestor.eliminarUsuario("Roberto");
        assertFalse(gestor.existeUsuario("Roberto"));
    }

    @Test
    void eliminarUsuario_usuarioInexistente_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> gestor.eliminarUsuario("Nadie"));
    }
}
