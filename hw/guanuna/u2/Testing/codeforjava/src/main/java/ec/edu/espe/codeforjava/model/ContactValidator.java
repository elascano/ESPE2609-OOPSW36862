package ec.edu.espe.codeforjava.model;

import ec.edu.espe.codeforjava.utils.DateUtils;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Reglas de validación de un contacto.
 *
 * <p>Los métodos {@code validateXxx} devuelven {@code null} cuando el valor es
 * correcto o un mensaje de error cuando no lo es. Así la vista puede reutilizar
 * la misma regla para validar en vivo mientras el usuario escribe.</p>
 */
public class ContactValidator implements Validator<Contact> {

    public static final String ID = "id";
    public static final String FULL_NAME = "fullName";
    public static final String EMAIL = "email";
    public static final String CELL_PHONE = "cellPhoneNumber";
    public static final String INSTAGRAM = "instagram";
    public static final String FACEBOOK = "facebook";
    public static final String TYPE = "type";
    public static final String GENDER = "gender";
    public static final String HOBBIES = "hobbies";
    public static final String BIRTH_DATE = "birthDate";
    public static final String COMMENTS = "comments";

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern FULL_NAME_PATTERN =
            Pattern.compile("^[\\p{L}][\\p{L} .'\\-]*$");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\+?\\d{7,15}$");

    private static final Pattern INSTAGRAM_PATTERN =
            Pattern.compile("^[A-Za-z0-9._]{1,30}$");

    private static final Pattern FACEBOOK_HANDLE_PATTERN =
            Pattern.compile("^[A-Za-z0-9._-]{2,50}$");

    private static final Pattern FACEBOOK_URL_PATTERN =
            Pattern.compile("^(https?://)?(www\\.)?(facebook|fb)\\.com/[A-Za-z0-9._\\-/?=]+$",
                    Pattern.CASE_INSENSITIVE);

    private static final Set<String> CONTACT_TYPES = Set.of(
            "Friend", "Family", "Job Mate", "Gym Mate", "Highschool");

    private static final int MAX_ID = 9_999_999;
    private static final int MAX_NAME_LENGTH = 80;
    private static final int MAX_COMMENTS_LENGTH = 500;
    private static final int MAX_AGE = 120;

    @Override
    public ValidationResult validate(Contact contact) {
        ValidationResult result = new ValidationResult();

        if (contact == null) {
            result.addError("contact", "El contacto no puede estar vacío.");
            return result;
        }

        addIfError(result, ID, validateId(contact.getId()));
        addIfError(result, FULL_NAME, validateFullName(contact.getFullName()));
        addIfError(result, EMAIL, validateEmail(contact.getEmail()));
        addIfError(result, CELL_PHONE, validateCellPhone(contact.getCellPhoneNumber()));
        addIfError(result, INSTAGRAM, validateInstagram(contact.getInstagram()));
        addIfError(result, FACEBOOK, validateFacebook(contact.getFacebook()));
        addIfError(result, TYPE, validateType(contact.getType()));
        addIfError(result, GENDER, validateGender(contact.getGender()));
        addIfError(result, HOBBIES, validateHobbies(contact.getHobbies()));
        addIfError(result, BIRTH_DATE, validateBirthDate(DateUtils.format(contact.getBirthDate())));
        addIfError(result, COMMENTS, validateComments(contact.getComments()));

        return result;
    }

    public String validateIdText(String text) {
        if (text == null || text.isBlank()) {
            return "El ID es obligatorio.";
        }
        String value = text.trim();
        if (!value.matches("\\d+")) {
            return "El ID debe contener solo números.";
        }
        try {
            return validateId(Integer.parseInt(value));
        } catch (NumberFormatException ex) {
            return "El ID está fuera del rango permitido.";
        }
    }

    public String validateId(int id) {
        if (id <= 0) {
            return "El ID debe ser mayor que cero.";
        }
        if (id > MAX_ID) {
            return "El ID no puede superar " + MAX_ID + ".";
        }
        return null;
    }

    public String validateFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            return "El nombre completo es obligatorio.";
        }
        String value = fullName.trim();
        if (value.length() < 3) {
            return "El nombre completo debe tener al menos 3 caracteres.";
        }
        if (value.length() > MAX_NAME_LENGTH) {
            return "El nombre completo no puede superar " + MAX_NAME_LENGTH + " caracteres.";
        }
        if (!FULL_NAME_PATTERN.matcher(value).matches()) {
            return "El nombre solo puede contener letras, espacios, puntos, apóstrofes y guiones.";
        }
        return null;
    }

    public String validateEmail(String email) {
        if (email == null || email.isBlank()) {
            return "El correo electrónico es obligatorio.";
        }
        String value = email.trim();
        if (value.length() > 100) {
            return "El correo no puede superar 100 caracteres.";
        }
        if (value.contains("..") || !EMAIL_PATTERN.matcher(value).matches()) {
            return "Ingresa un correo válido, por ejemplo nombre@dominio.com.";
        }
        return null;
    }

    public String validateCellPhone(String cellPhone) {
        if (cellPhone == null || cellPhone.isBlank()) {
            return "El número de celular es obligatorio.";
        }
        String value = cellPhone.trim();
        if (!PHONE_PATTERN.matcher(value).matches()) {
            return "El celular debe tener entre 7 y 15 dígitos (puede iniciar con +).";
        }
        return null;
    }

    public String validateInstagram(String instagram) {
        if (instagram == null || instagram.isBlank()) {
            return null;
        }
        String value = instagram.trim();
        if (value.startsWith("@")) {
            value = value.substring(1);
        }
        if (!INSTAGRAM_PATTERN.matcher(value).matches()) {
            return "El usuario de Instagram debe tener entre 1 y 30 caracteres válidos.";
        }
        return null;
    }

    public String validateFacebook(String facebook) {
        if (facebook == null || facebook.isBlank()) {
            return null;
        }
        String value = facebook.trim();
        if (FACEBOOK_URL_PATTERN.matcher(value).matches()
                || FACEBOOK_HANDLE_PATTERN.matcher(value).matches()) {
            return null;
        }
        return "Ingresa un usuario o una URL válida de Facebook.";
    }

    public String validateType(String type) {
        if (type == null || type.isBlank()) {
            return "Selecciona un tipo de contacto.";
        }
        if (!CONTACT_TYPES.contains(type.trim())) {
            return "El tipo de contacto seleccionado no es válido.";
        }
        return null;
    }

    public String validateGender(char gender) {
        if (gender != 'M' && gender != 'F') {
            return "Selecciona un género válido.";
        }
        return null;
    }

    public String validateHobbies(List<String> hobbies) {
        if (hobbies == null) {
            return "La lista de pasatiempos no es válida.";
        }
        if (hobbies.size() > 20) {
            return "No puedes seleccionar más de 20 pasatiempos.";
        }
        return null;
    }

    public String validateBirthDate(String text) {
        if (text == null || text.isBlank()) {
            return "La fecha de nacimiento es obligatoria (dd/MM/yyyy).";
        }
        Optional<LocalDate> parsed = DateUtils.parseBirthDate(text);
        if (parsed.isEmpty()) {
            return "La fecha debe tener el formato dd/MM/yyyy y ser real.";
        }

        LocalDate birthDate = parsed.get();
        LocalDate today = LocalDate.now();
        if (birthDate.isAfter(today)) {
            return "La fecha de nacimiento no puede estar en el futuro.";
        }
        if (birthDate.getYear() < 1900) {
            return "La fecha de nacimiento no puede ser anterior a 1900.";
        }
        int age = Period.between(birthDate, today).getYears();
        if (age > MAX_AGE) {
            return "La fecha de nacimiento no puede superar los " + MAX_AGE + " años.";
        }
        return null;
    }

    public String validateComments(String comments) {
        if (comments == null) {
            return null;
        }
        if (comments.length() > MAX_COMMENTS_LENGTH) {
            return "Los comentarios no pueden superar " + MAX_COMMENTS_LENGTH + " caracteres.";
        }
        return null;
    }

    private void addIfError(ValidationResult result, String field, String error) {
        if (error != null) {
            result.addError(field, error);
        }
    }
}
