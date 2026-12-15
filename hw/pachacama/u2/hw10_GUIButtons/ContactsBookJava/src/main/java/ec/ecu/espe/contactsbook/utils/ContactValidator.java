package ec.ecu.espe.contactsbook.utils;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Pattern;

/**
 * Reglas de validación de un contacto. No depende de Swing, así que se puede
 * probar con JUnit y reutilizar en otros formularios.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public final class ContactValidator {

    public static final int ID_MAX_LENGTH = 9;
    public static final int NAME_MAX_LENGTH = 60;
    public static final int PHONE_LENGTH = 10;
    public static final int EMAIL_MAX_LENGTH = 80;
    public static final int MIN_AGE = 18;
    public static final int MAX_AGE = 100;
    public static final String DATE_MASK = "##/##/####";
    public static final char DATE_PLACEHOLDER = '_';

    /** Palabras de solo letras separadas por un único espacio. */
    private static final Pattern NAME_PATTERN = Pattern.compile("^\\p{L}+( \\p{L}+)*$");

    /** Celular ecuatoriano: 10 dígitos que empiezan con 09. */
    private static final Pattern PHONE_PATTERN = Pattern.compile("^09\\d{8}$");

    private static final Pattern ID_PATTERN = Pattern.compile("^[1-9]\\d{0," + (ID_MAX_LENGTH - 1) + "}$");

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_-]+(\\.[A-Za-z0-9+_-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$");

    /**
     * "uuuu" + ResolverStyle.STRICT hace que 31/02/2000 lance una excepción en
     * lugar de convertirse en silencio a 29/02/2000 (que es lo que pasa con
     * el modo SMART por defecto).
     */
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter
            .ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    private ContactValidator() {
    }

    public static boolean isValidId(String id) {
        return id != null && ID_PATTERN.matcher(id).matches();
    }

    public static boolean isValidName(String name) {
        return name != null && NAME_PATTERN.matcher(name).matches();
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }

    public static boolean isValidEmail(String email) {
        return email != null
                && email.length() <= EMAIL_MAX_LENGTH
                && EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Convierte el texto dd/MM/aaaa en LocalDate y aplica todas las reglas de
     * negocio de la fecha de nacimiento.
     *
     * @param text texto del campo (puede contener el carácter de relleno '_')
     * @return la fecha válida
     * @throws IllegalArgumentException con el mensaje exacto para el usuario
     */
    public static LocalDate parseBirthDate(String text) {
        requireCompleteDate(text);
        LocalDate birthDate = parseExistingDate(text);
        requireNotInFuture(birthDate);
        requireAgeInRange(birthDate);
        return birthDate;
    }

    public static int calculateAge(LocalDate birthDate) {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    public static String formatDate(LocalDate date) {
        return date.format(DATE_FORMATTER);
    }

    private static void requireCompleteDate(String text) {
        if (text == null || text.replace("/", "").replace(String.valueOf(DATE_PLACEHOLDER), "").isBlank()) {
            throw new IllegalArgumentException("La Fecha de nacimiento es obligatoria.");
        }
        if (text.indexOf(DATE_PLACEHOLDER) >= 0) {
            throw new IllegalArgumentException("La Fecha de nacimiento está incompleta. Use el formato dd/MM/aaaa.");
        }
    }

    private static LocalDate parseExistingDate(String text) {
        try {
            return LocalDate.parse(text, DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("La fecha " + text + " no existe en el calendario.", e);
        }
    }

    private static void requireNotInFuture(LocalDate birthDate) {
        if (birthDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La Fecha de nacimiento no puede ser una fecha futura.");
        }
    }

    private static void requireAgeInRange(LocalDate birthDate) {
        int age = calculateAge(birthDate);
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException("La edad calculada es " + age + " años; debe estar entre "
                    + MIN_AGE + " y " + MAX_AGE + " años.");
        }
    }
}
