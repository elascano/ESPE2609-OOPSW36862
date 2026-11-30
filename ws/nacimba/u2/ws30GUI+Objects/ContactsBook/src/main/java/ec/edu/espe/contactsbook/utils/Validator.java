package ec.edu.espe.contactsbook.utils;

import java.time.LocalDate;

/**
 * Central place for every validation rule of the application.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public final class Validator {

    public static final String[] CONTACT_TYPES
            = {"Family", "High School", "Job", "Team mate", "Gym", "Friend"};
    public static final String[] HOBBIES
            = {"Play the guitar", "Watch movies", "Play soccer", "Play Basketball",
                "Reading", "Cooking", "Running", "Swimming"};
    public static final int MAX_COMMENTS = 200;

    private Validator() {
    }

    public static String normalizeSpaces(String text) {
        return text == null ? "" : text.trim().replaceAll("\\s+", " ");
    }

    // ---------------------------------------------------------------- login
    public static boolean isValidUserName(String text) {
        return text != null && text.matches("[A-Za-z0-9_]{3,20}");
    }

    public static boolean isValidPassword(String text) {
        return text != null && text.matches("\\S{4,20}");
    }

    // -------------------------------------------------------------- contact
    public static boolean isValidId(String text) {
        return text != null && text.matches("[0-9]{1,9}") && Integer.parseInt(text) > 0;
    }

    public static boolean isValidFullName(String text) {
        return normalizeSpaces(text).matches("\\p{L}{2,}( \\p{L}{2,})+");
    }

    public static boolean isValidEmail(String text) {
        return text != null && text.matches(
                "[A-Za-z0-9_%+-]+(\\.[A-Za-z0-9_%+-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}");
    }

    public static boolean isValidCellPhone(String text) {
        return text != null && text.matches("09[0-9]{8}");
    }

    /** Optional field. */
    public static boolean isValidInstagram(String text) {
        return text != null && (text.isEmpty() || text.matches("[A-Za-z0-9._]{1,30}"));
    }

    /** Optional field. */
    public static boolean isValidFacebook(String text) {
        return text != null && (text.isEmpty() || text.matches("[A-Za-z0-9.]{5,50}"));
    }

    public static boolean isValidBirthDate(String text) {
        LocalDate date = DateUtils.parse(text);
        LocalDate today = LocalDate.now();
        return date != null && !date.isAfter(today) && !date.isBefore(today.minusYears(120));
    }

    public static boolean isValidComments(String text) {
        return text != null && text.length() <= MAX_COMMENTS;
    }

    // --------------------------------------------------------------- search
    public static boolean isValidSearchText(String text) {
        return text != null && text.matches("[\\p{L}0-9 ._@%+\\-]{0,60}");
    }
}
