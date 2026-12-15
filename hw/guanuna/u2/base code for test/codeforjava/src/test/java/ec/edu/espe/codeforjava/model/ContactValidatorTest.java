package ec.edu.espe.codeforjava.model;

import ec.edu.espe.codeforjava.utils.DateUtils;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ContactValidatorTest {

    private final ContactValidator validator = new ContactValidator();

    @Test
    void aceptaUnContactoValido() {
        Contact contact = validContact();

        ValidationResult result = validator.validate(contact);

        assertTrue(result.isValid(), result.getSummary());
    }

    @Test
    void rechazaCorreoConFormatoIncorrecto() {
        Contact contact = validContact();
        contact.setEmail("correo-sin-arroba");

        ValidationResult result = validator.validate(contact);

        assertFalse(result.isValid());
        assertNotNull(result.getMessage(ContactValidator.EMAIL));
    }

    @Test
    void rechazaNombreConNumeros() {
        Contact contact = validContact();
        contact.setFullName("Cristopher 123");

        ValidationResult result = validator.validate(contact);

        assertNotNull(result.getMessage(ContactValidator.FULL_NAME));
    }

    @Test
    void rechazaCelularConLetras() {
        Contact contact = validContact();
        contact.setCellPhoneNumber("09ABC12345");

        assertNotNull(validator.validateCellPhone(contact.getCellPhoneNumber()));
    }

    @Test
    void rechazaFechaDeNacimientoEnElFuturo() {
        String futureDate = DateUtils.format(DateUtils.toDate(LocalDate.now().plusDays(1)));

        assertNotNull(validator.validateBirthDate(futureDate));
    }

    @Test
    void rechazaFechaInexistente() {
        assertNotNull(validator.validateBirthDate("31/02/2020"));
    }

    @Test
    void aceptaFechaConFormatoEstandar() {
        assertNull(validator.validateBirthDate("15/05/2004"));
    }

    @Test
    void rechazaIdCero() {
        assertNotNull(validator.validateId(0));
    }

    @Test
    void rechazaInstagramConEspacios() {
        assertNotNull(validator.validateInstagram("cris topher"));
    }

    @Test
    void aceptaInstagramConArroba() {
        assertNull(validator.validateInstagram("@cristopher_espe"));
    }

    @Test
    void rechazaComentariosDemasiadoLargos() {
        assertNotNull(validator.validateComments("x".repeat(501)));
    }

    @Test
    void reportaTodosLosCamposInvalidos() {
        Contact contact = new Contact(0, "", "correo", "abc", "con espacio",
                "no url con espacios", false, "Desconocido", 'X',
                new ArrayList<>(), null, "x".repeat(501));

        ValidationResult result = validator.validate(contact);

        assertTrue(result.hasError(ContactValidator.ID));
        assertTrue(result.hasError(ContactValidator.FULL_NAME));
        assertTrue(result.hasError(ContactValidator.EMAIL));
        assertTrue(result.hasError(ContactValidator.CELL_PHONE));
        assertTrue(result.hasError(ContactValidator.INSTAGRAM));
        assertTrue(result.hasError(ContactValidator.FACEBOOK));
        assertTrue(result.hasError(ContactValidator.TYPE));
        assertTrue(result.hasError(ContactValidator.GENDER));
        assertTrue(result.hasError(ContactValidator.BIRTH_DATE));
        assertTrue(result.hasError(ContactValidator.COMMENTS));
        assertEquals(10, result.getErrors().size());
    }

    private Contact validContact() {
        return new Contact(1, "Cristopher Guañuna", "cristopher@example.com",
                "+593987654321", "@cris_espe", "cristopher.guanuna", true,
                "Friend", 'M', new ArrayList<>(List.of("Reading")),
                DateUtils.toDate(LocalDate.of(2004, 5, 15)), "Comentario");
    }
}
