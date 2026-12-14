package ec.edu.espe.contactsbook.utils;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Date;
import java.util.regex.Pattern;

/**
 * Validation rules of the contact data.
 *
 * @author Enrique Ayala, LogicalLords, @ESPE
 */
public final class Validator {

    private static final int MAXIMUM_AGE = 120;
    private static final Pattern ID = Pattern.compile("[1-9]\\d{0,8}");
    private static final Pattern FULL_NAME = Pattern.compile("(?=.{3,60}$)\\p{L}+(['-]\\p{L}+)*( \\p{L}+(['-]\\p{L}+)*)+");
    private static final Pattern EMAIL = Pattern.compile("[A-Za-z0-9_+-]+(\\.[A-Za-z0-9_+-]+)*@([A-Za-z0-9]([A-Za-z0-9-]*[A-Za-z0-9])?\\.)+[A-Za-z]{2,}");
    private static final Pattern CELL_PHONE = Pattern.compile("(09|\\+5939)\\d{8}");
    private static final Pattern INSTAGRAM = Pattern.compile("(?!\\.)(?!.*\\.\\.)(?!.*\\.$)[A-Za-z0-9._]{1,30}");
    private static final Pattern FACEBOOK = Pattern.compile("[A-Za-z0-9.]{5,50}");
    // "uuuu" with STRICT style rejects dates that do not exist, such as 31/02/2000
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    private Validator() {
    }

    public static boolean isValidId(String text) {
        return ID.matcher(text).matches();
    }

    public static boolean isValidFullName(String text) {
        return FULL_NAME.matcher(text).matches();
    }

    public static boolean isValidEmail(String text) {
        return text.length() <= 80 && EMAIL.matcher(text).matches();
    }

    public static boolean isValidCellPhone(String text) {
        return CELL_PHONE.matcher(text).matches();
    }

    /** Instagram is optional, so an empty text is accepted. */
    public static boolean isValidInstagram(String text) {
        return text.isEmpty() || INSTAGRAM.matcher(text).matches();
    }

    /** Facebook is optional, so an empty text is accepted. */
    public static boolean isValidFacebook(String text) {
        return text.isEmpty() || FACEBOOK.matcher(text).matches();
    }

    /**
     * @param text date written as dd/mm/yyyy
     * @return the birth date, or null if the date does not exist, is in the
     * future or is more than 120 years ago
     */
    public static Date parseBirthDate(String text) {
        try {
            LocalDate date = LocalDate.parse(text, DATE_FORMAT);
            LocalDate today = LocalDate.now();
            if (date.isAfter(today) || date.isBefore(today.minusYears(MAXIMUM_AGE))) {
                return null;
            }
            return Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
        } catch (DateTimeParseException exception) {
            return null;
        }
    }

    public static String formatDate(Date date) {
        return DATE_FORMAT.format(date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
    }
}
