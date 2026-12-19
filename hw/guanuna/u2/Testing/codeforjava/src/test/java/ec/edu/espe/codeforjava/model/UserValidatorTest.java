package ec.edu.espe.codeforjava.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserValidatorTest {

    private final UserValidator validator = new UserValidator();

    @Test
    void aceptaCredencialesValidas() {
        ValidationResult result = validator.validate(
                new UserValidator.Credentials("admin", "1234", "Manager"));

        assertTrue(result.isValid(), result.getSummary());
    }

    @Test
    void rechazaUsuarioCorto() {
        assertNotNull(validator.validateUsername("ab"));
    }

    @Test
    void rechazaUsuarioConEspacios() {
        assertNotNull(validator.validateUsername("admin user"));
    }

    @Test
    void rechazaPasswordVacio() {
        assertNotNull(validator.validateLoginPassword(""));
    }

    @Test
    void rechazaRolDesconocido() {
        assertNotNull(validator.validateRole("SuperAdmin"));
    }

    @Test
    void aceptaPasswordNuevaSegura() {
        assertNull(validator.validateNewPassword("Clave2026"));
    }

    @Test
    void rechazaPasswordNuevaSinNumero() {
        assertNotNull(validator.validateNewPassword("sololetras"));
    }

    @Test
    void reportaCredencialesInvalidas() {
        ValidationResult result = validator.validate(
                new UserValidator.Credentials("", "", "Otro"));

        assertFalse(result.isValid());
        assertTrue(result.hasError(UserValidator.USERNAME));
        assertTrue(result.hasError(UserValidator.PASSWORD));
        assertTrue(result.hasError(UserValidator.ROLE));
    }
}
