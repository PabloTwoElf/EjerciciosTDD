package group5;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Ejercicio 6: Calculadora de Fechas
 * Ciclo 1 (sumarDias)    - Andres Jimenez
 * Ciclo 2 (restarDias)   - Galo Guevara
 * Ciclo 3 (diasEntre)    - Pablo Criollo
 * Ciclo 4 (esAnterior)   - Paul Larrea
 */
public class CalculadoraFechas {

    // Ciclo 1 - Andres Jimenez
    public LocalDate sumarDias(LocalDate fecha, int dias) {
        if (fecha == null) throw new IllegalArgumentException("La fecha no puede ser nula");
        if (dias < 0) throw new IllegalArgumentException("Los dias no pueden ser negativos");
        return fecha.plusDays(dias);
    }

    // Ciclo 2 - Galo Guevara
    public LocalDate restarDias(LocalDate fecha, int dias) {
        if (fecha == null) throw new IllegalArgumentException("La fecha no puede ser nula");
        if (dias < 0) throw new IllegalArgumentException("Los dias no pueden ser negativos");
        return fecha.minusDays(dias);
    }

    // Ciclo 3 - Pablo Criollo
    public long diasEntre(LocalDate fecha1, LocalDate fecha2) {
        if (fecha1 == null || fecha2 == null) {
            throw new IllegalArgumentException("Las fechas no pueden ser nulas");
        }
        return Math.abs(ChronoUnit.DAYS.between(fecha1, fecha2));
    }

    // Ciclo 4 - Paul Larrea
    public boolean esAnterior(LocalDate fecha1, LocalDate fecha2) {
        if (fecha1 == null || fecha2 == null) {
            throw new IllegalArgumentException("Las fechas no pueden ser nulas");
        }
        return fecha1.isBefore(fecha2);
    }
}
