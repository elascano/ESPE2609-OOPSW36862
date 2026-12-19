package ec.edu.espe.codeforjava.model;


import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Reglas de validación para el inicio de sesión y para crear usuarios.
 */
public class UserValidator implements Validator<UserValidator.Credentials> {

    public static final String USERNAME = "username";
    public static final String PASSWORD = "password";
    public static final String ROLE = "role";

    private static final Pattern USERNAME_PATTERN =
            Pattern.compile("^[A-Za-z0-9._-]{3,30}$");

    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d).{8,128}$");

    @Override
    public ValidationResult validate(Credentials credentials) {
        ValidationResult result = new ValidationResult();
        addIfError(result, USERNAME, validateUsername(credentials.username()));
        addIfError(result, PASSWORD, validateLoginPassword(credentials.password()));
        addIfError(result, ROLE, validateRole(credentials.roleDisplayName()));
        return result;
    }

    public String validateUsername(String username) {
        if (username == null || username.isBlank()) {
            return "El usuario es obligatorio.";
        }
        if (!USERNAME_PATTERN.matcher(username.trim()).matches()) {
            return "El usuario debe tener de 3 a 30 caracteres: letras, números, punto, guion o guion bajo.";
        }
        return null;
    }

    public String validateLoginPassword(String password) {
        if (password == null || password.isEmpty()) {
            return "La contraseña es obligatoria.";
        }
        if (password.length() > 128) {
            return "La contraseña no puede superar 128 caracteres.";
        }
        return null;
    }

    public String validateNewPassword(String password) {
        if (password == null || password.isEmpty()) {
            return "La contraseña es obligatoria.";
        }
        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            return "La contraseña debe tener al menos 8 caracteres, una letra y un número.";
        }
        return null;
    }

    public String validateRole(String roleDisplayName) {
        Optional<UserRole> role = UserRole.fromDisplayName(roleDisplayName);
        if (role.isEmpty()) {
            return "Selecciona un tipo de usuario válido.";
        }
        return null;
    }

    private void addIfError(ValidationResult result, String field, String error) {
        if (error != null) {
            result.addError(field, error);
        }
    }

    public record Credentials(String username, String password, String roleDisplayName) {

    }
}
