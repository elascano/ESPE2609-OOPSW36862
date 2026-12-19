package ec.edu.espe.codeforjava.controller;

import ec.edu.espe.codeforjava.model.User;
import ec.edu.espe.codeforjava.model.ValidationResult;

/**
 * Resultado de un intento de inicio de sesión.
 */
public final class LoginResult {

    private final boolean success;
    private final User user;
    private final String message;
    private final ValidationResult validation;
    private final boolean authenticationFailure;

    private LoginResult(boolean success, User user, String message,
            ValidationResult validation, boolean authenticationFailure) {
        this.success = success;
        this.user = user;
        this.message = message;
        this.validation = validation;
        this.authenticationFailure = authenticationFailure;
    }

    public static LoginResult success(User user) {
        return new LoginResult(true, user, "Bienvenido, " + user.getUsername() + ".",
                new ValidationResult(), false);
    }

    public static LoginResult validationFailure(ValidationResult validation) {
        return new LoginResult(false, null,
                "Corrige los campos marcados en rojo.", validation, false);
    }

    public static LoginResult authenticationFailure() {
        return new LoginResult(false, null, "Usuario o contraseña incorrectos.",
                new ValidationResult(), true);
    }

    public static LoginResult roleMismatch() {
        return new LoginResult(false, null,
                "El usuario no corresponde al tipo de usuario seleccionado.",
                new ValidationResult(), true);
    }

    public static LoginResult error(String message) {
        return new LoginResult(false, null, message, new ValidationResult(), false);
    }

    public boolean isSuccess() {
        return success;
    }

    public User getUser() {
        return user;
    }

    public String getMessage() {
        return message;
    }

    public ValidationResult getValidation() {
        return validation;
    }

    public boolean isAuthenticationFailure() {
        return authenticationFailure;
    }
}
