package model;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

public final class ReglasPrestamo {
    public static final int EDAD_MINIMA = 18;
    public static final double PROMEDIO_MINIMO = 3000000;

    private static final DateTimeFormatter FORMATO =
        DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private ReglasPrestamo() {}

    public static LocalDate parsearFecha(String texto) throws DateTimeParseException {
        return LocalDate.parse(texto, FORMATO);
    }

    public static int calcularEdad(LocalDate nacimiento, LocalDate hoy) {
        return Period.between(nacimiento, hoy).getYears();
    }

    public static String motivoRechazo(int edad, double promedio) {
        if (edad < EDAD_MINIMA) {
            return "menor de " + EDAD_MINIMA + " años (edad: " + edad + ")";
        }
        if (promedio <= PROMEDIO_MINIMO) {
            return "el promedio no supera " + pesos(PROMEDIO_MINIMO);
        }
        return null;
    }

    public static String pesos(double valor) {
        return String.format(new Locale("es", "CO"), "$%,.0f", valor);
    }
}
