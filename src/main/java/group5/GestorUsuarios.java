package group5;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Ejercicio 5: Registro de Usuarios
 * Ciclo 1 (agregarUsuario)    - Galo Guevara
 * Ciclo 2 (esCorreoValido)    - Pablo Criollo
 * Ciclo 3 (actualizarCorreo)  - Paul Larrea
 * Ciclo 4 (eliminarUsuario)   - Roberto Guana
 */
public class GestorUsuarios {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$");

    private final Map<String, String> usuarios = new HashMap<>();

    // Ciclo 1 - Galo Guevara
    public void agregarUsuario(String nombre, String correo) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre invalido");
        }
        if (!esCorreoValido(correo)) {
            throw new IllegalArgumentException("Correo invalido");
        }
        if (usuarios.containsKey(nombre)) {
            throw new IllegalStateException("El usuario ya existe");
        }
        usuarios.put(nombre, correo);
    }

    // Ciclo 2 - Pablo Criollo
    public boolean esCorreoValido(String correo) {
        if (correo == null) return false;
        return EMAIL_PATTERN.matcher(correo).matches();
    }

    // Ciclo 3 - Paul Larrea
    public void actualizarCorreo(String nombre, String nuevoCorreo) {
        if (!usuarios.containsKey(nombre)) {
            throw new IllegalArgumentException("Usuario no encontrado: " + nombre);
        }
        if (!esCorreoValido(nuevoCorreo)) {
            throw new IllegalArgumentException("Correo invalido");
        }
        usuarios.put(nombre, nuevoCorreo);
    }

    // Ciclo 4 - Roberto Guana
    public void eliminarUsuario(String nombre) {
        if (!usuarios.containsKey(nombre)) {
            throw new IllegalArgumentException("Usuario no encontrado: " + nombre);
        }
        usuarios.remove(nombre);
    }

    public boolean existeUsuario(String nombre) {
        return usuarios.containsKey(nombre);
    }

    public String obtenerCorreo(String nombre) {
        return usuarios.get(nombre);
    }
}
