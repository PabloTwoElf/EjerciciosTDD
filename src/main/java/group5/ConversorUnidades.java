package group5;

/**
 * Ejercicio 2: Conversor de Unidades
 * Ciclo 1 (metrosACentimetros)  - Roberto Guana
 * Ciclo 2 (metrosAMilimetros)   - Andres Jimenez
 * Ciclo 3 (centimetrosAMilimetros) - Galo Guevara
 * Ciclo 4 (milimetrosAMetros)   - Pablo Criollo
 */
public class ConversorUnidades {

    // Ciclo 1 - Roberto Guana
    public double metrosACentimetros(double metros) {
        if (metros < 0) throw new IllegalArgumentException("El valor no puede ser negativo");
        return metros * 100;
    }

    // Ciclo 2 - Andres Jimenez
    public double metrosAMilimetros(double metros) {
        if (metros < 0) throw new IllegalArgumentException("El valor no puede ser negativo");
        return metros * 1000;
    }

    // Ciclo 3 - Galo Guevara
    public double centimetrosAMilimetros(double centimetros) {
        if (centimetros < 0) throw new IllegalArgumentException("El valor no puede ser negativo");
        return centimetros * 10;
    }

    // Ciclo 4 - Pablo Criollo
    public double milimetrosAMetros(double milimetros) {
        if (milimetros < 0) throw new IllegalArgumentException("El valor no puede ser negativo");
        return milimetros / 1000;
    }
}
