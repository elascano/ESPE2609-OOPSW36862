package ec.edu.espe.contactsbook.utils;

import java.time.LocalDate;
import java.time.MonthDay;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoUnit;
import java.util.Date;

/**
 * Date helpers (format dd/MM/yyyy).
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public final class DateUtils {

    public static final DateTimeFormatter FORMAT
            = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private DateUtils() {
    }

    public static LocalDate parse(String text) {
        try {
            return LocalDate.parse(text, FORMAT);
        } catch (DateTimeParseException | NullPointerException exception) {
            return null;
        }
    }

    public static String format(LocalDate date) {
        return date == null ? "" : date.format(FORMAT);
    }

    public static String format(Date date) {
        return date == null ? "" : format(toLocalDate(date));
    }

    public static LocalDate toLocalDate(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public static Date toDate(LocalDate date) {
        return Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public static int age(Date birthDate) {
        return (int) ChronoUnit.YEARS.between(toLocalDate(birthDate), LocalDate.now());
    }

    /** Next birthday on or after {@code from}. */
    public static LocalDate nextBirthday(Date birthDate, LocalDate from) {
        MonthDay md = MonthDay.from(toLocalDate(birthDate));
        LocalDate next = md.atYear(from.getYear());
        return next.isBefore(from) ? md.atYear(from.getYear() + 1) : next;
    }
}
