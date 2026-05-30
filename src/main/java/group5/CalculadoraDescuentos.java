package group5;

/**
 * Ejercicio 1: Calculadora de Descuentos
 * Ciclo 1 (aplicarDescuentoPorcentaje) - Andres Jimenez
 * Ciclo 2 (aplicarDescuentoFijo)        - Galo Guevara
 * Ciclo 3 (aplicarDescuentoAcumulado)   - Pablo Criollo
 * Ciclo 4 (obtenerPrecioFinal)          - Paul Larrea
 */
public class CalculadoraDescuentos {

    // Ciclo 1 - Andres Jimenez
    public double aplicarDescuentoPorcentaje(double monto, double porcentaje) {
        if (monto < 0 || porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("Monto o porcentaje invalido");
        }
        return monto - (monto * porcentaje / 100);
    }

    // Ciclo 2 - Galo Guevara
    public double aplicarDescuentoFijo(double monto, double descuento) {
        if (monto < 0 || descuento < 0) {
            throw new IllegalArgumentException("Monto o descuento invalido");
        }
        double resultado = monto - descuento;
        return resultado < 0 ? 0 : resultado;
    }

    // Ciclo 3 - Pablo Criollo
    public double aplicarDescuentoAcumulado(double monto, double porcentaje, double descuento) {
        if (monto < 0 || porcentaje < 0 || porcentaje > 100 || descuento < 0) {
            throw new IllegalArgumentException("Parametros invalidos");
        }
        double despuesPorcentaje = aplicarDescuentoPorcentaje(monto, porcentaje);
        return aplicarDescuentoFijo(despuesPorcentaje, descuento);
    }

    // Ciclo 4 - Paul Larrea
    public double obtenerPrecioFinal(double monto, double porcentaje, double descuentoFijo) {
        return aplicarDescuentoAcumulado(monto, porcentaje, descuentoFijo);
    }
}
