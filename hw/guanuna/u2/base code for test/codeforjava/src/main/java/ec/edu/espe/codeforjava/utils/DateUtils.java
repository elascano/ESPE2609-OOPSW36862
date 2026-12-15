package ec.edu.espe.codeforjava.utils;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Date;
import java.util.Optional;

/**
 * Utilidades para convertir fechas entre la interfaz y el modelo.
 */
public final class DateUtils {

    private static final DateTimeFormatter DISPLAY_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter FLEXIBLE_FORMAT =
            DateTimeFormatter.ofPattern("d/M/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private DateUtils() {
        // Clase de utilidades: no se instancia.
    }

    public static Optional<LocalDate> parseBirthDate(String text) {
        if (text == null || text.isBlank()) {
            return Optional.empty();
        }

        String value = text.trim();
        for (DateTimeFormatter formatter : new DateTimeFormatter[]{DISPLAY_FORMAT, FLEXIBLE_FORMAT,
            DateTimeFormatter.ISO_LOCAL_DATE}) {
            try {
                return Optional.of(LocalDate.parse(value, formatter));
            } catch (DateTimeParseException ignored) {
                // Se intenta con el siguiente formato.
            }
        }
        return Optional.empty();
    }

    public static Date toDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public static String format(Date date) {
        if (date == null) {
            return "";
        }
        LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        return DISPLAY_FORMAT.format(localDate);
    }
}
