package ec.edu.espe.contactsbook.utils;

import java.time.LocalDate;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

/**
 * Pure validation rules (no Swing). Every method returns an error message,
 * or null when the value is valid.
 *
 * @author Nacimba Mateo, Group5, @ESPE
 */
public final class Validator {

    public static final String DATE_PATTERN = "dd/MM/yyyy";
    public static final int MAX_AGE_YEARS = 120;

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private static final Pattern ID = Pattern.compile("[1-9]\\d{0,8}");
    private static final Pattern FULL_NAME = Pattern.compile("\\p{L}+(?:[ '\\-]\\p{L}+)+");
    private static final Pattern EMAIL = Pattern.compile(
            "[A-Za-z0-9]+(?:[._%+\\-][A-Za-z0-9]+)*@[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*(?:\\.[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*)*\\.[A-Za-z]{2,}");
    // Ecuadorian mobile number: 09 + 8 digits (change here if you need other countries)
    private static final Pattern CELL_PHONE = Pattern.compile("09\\d{8}");
    private static final Pattern INSTAGRAM = Pattern.compile("@?[A-Za-z0-9._]{1,30}");
    private static final Pattern FACEBOOK = Pattern.compile("[A-Za-z0-9.]{5,50}");
    private static final Pattern DATE_SHAPE = Pattern.compile("\\d{2}/\\d{2}/\\d{4}");

    private Validator() { }

    private static String clean(String value) {
        return value == null ? "" : value.trim();
    }

    public static String validateId(String value) {
        String v = clean(value);
        if (v.isEmpty()) return "Id: is required.";
        if (!ID.matcher(v).matches()) return "Id: must be a positive whole number (1 to 9 digits, no leading zeros).";
        return null;
    }

    public static String validateFullName(String value) {
        String v = clean(value);
        if (v.isEmpty()) return "Full Name: is required.";
        if (v.length() < 3 || v.length() > 60) return "Full Name: must have between 3 and 60 characters.";
        if (!FULL_NAME.matcher(v).matches())
            return "Full Name: enter at least name and surname, using only letters (single spaces, ' or - between words).";
        return null;
    }

    public static String validateEmail(String value) {
        String v = clean(value);
        if (v.isEmpty()) return "Email: is required.";
        if (v.length() > 100) return "Email: must have at most 100 characters.";
        if (!EMAIL.matcher(v).matches()) return "Email: invalid format (example: name@domain.com).";
        return null;
    }

    public static String validateCellPhone(String value) {
        String v = clean(value);
        if (v.isEmpty()) return "Cell Phone Number: is required.";
        if (!CELL_PHONE.matcher(v).matches()) return "Cell Phone Number: must have 10 digits and start with 09 (example: 0991234567).";
        return null;
    }

    /** Optional field. */
    public static String validateInstagram(String value) {
        String v = clean(value);
        if (v.isEmpty()) return null;
        if (!INSTAGRAM.matcher(v).matches())
            return "Instagram: use 1 to 30 letters, digits, dots or underscores (optional leading @).";
        return null;
    }

    /** Optional field. */
    public static String validateFacebook(String value) {
        String v = clean(value);
        if (v.isEmpty()) return null;
        if (!FACEBOOK.matcher(v).matches())
            return "Facebook: use 5 to 50 letters, digits or dots.";
        return null;
    }

    public static String validateBirthDate(String value) {
        String v = clean(value);
        if (v.isEmpty()) return "Birth Date: is required (" + DATE_PATTERN + ").";
        if (!DATE_SHAPE.matcher(v).matches()) return "Birth Date: use the format " + DATE_PATTERN + " (example: 25/12/2000).";
        LocalDate date;
        try {
            date = LocalDate.parse(v, DATE_FORMAT);
        } catch (DateTimeParseException ex) {
            return "Birth Date: that date does not exist in the calendar.";
        }
        LocalDate today = LocalDate.now();
        if (date.isAfter(today)) return "Birth Date: cannot be in the future.";
        if (date.isBefore(today.minusYears(MAX_AGE_YEARS))) return "Birth Date: cannot be more than " + MAX_AGE_YEARS + " years ago.";
        return null;
    }

    /** Optional field. */
    public static String validateComments(String value) {
        if (value != null && value.length() > 200) return "Comments: maximum 200 characters.";
        return null;
    }

    /** Call only after validateBirthDate returned null. */
    public static LocalDate parseBirthDate(String value) {
        return LocalDate.parse(clean(value), DATE_FORMAT);
    }
}
