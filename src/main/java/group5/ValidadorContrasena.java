package group5;

/**
 * Ejercicio 4: Validador de Contrasenas
 * Ciclo 1 (esLongitudValida)       - Pablo Criollo
 * Ciclo 2 (contieneNumero)         - Paul Larrea
 * Ciclo 3 (contieneMayuscula)      - Roberto Guana
 * Ciclo 4 (contieneCaracterEspecial) - Andres Jimenez
 */
public class ValidadorContrasena {

    // Ciclo 1 - Pablo Criollo
    public boolean esLongitudValida(String contrasena) {
        if (contrasena == null) return false;
        return contrasena.length() >= 8;
    }

    // Ciclo 2 - Paul Larrea
    public boolean contieneNumero(String contrasena) {
        if (contrasena == null) return false;
        return contrasena.chars().anyMatch(Character::isDigit);
    }

    // Ciclo 3 - Roberto Guana
    public boolean contieneMayuscula(String contrasena) {
        if (contrasena == null) return false;
        return contrasena.chars().anyMatch(Character::isUpperCase);
    }

    // Ciclo 4 - Andres Jimenez
    public boolean contieneCaracterEspecial(String contrasena) {
        if (contrasena == null) return false;
        return contrasena.chars().anyMatch(c -> "!@#$%^&*()_+-=[]{}|;':\",./<>?".indexOf(c) >= 0);
    }
}
