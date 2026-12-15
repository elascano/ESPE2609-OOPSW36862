package ec.edu.espe.codeforjava.controller;

import ec.edu.espe.codeforjava.model.Contact;
import ec.edu.espe.codeforjava.model.ValidationResult;

/**
 * Resultado de guardar un contacto.
 */
public final class ContactSaveResult {

    private final boolean success;
    private final String message;
    private final ValidationResult validation;
    private final Contact contact;

    private ContactSaveResult(boolean success, String message,
            ValidationResult validation, Contact contact) {
        this.success = success;
        this.message = message;
        this.validation = validation;
        this.contact = contact;
    }

    public static ContactSaveResult success(Contact contact) {
        return new ContactSaveResult(true, "Contacto guardado correctamente en MongoDB.",
                new ValidationResult(), contact);
    }

    public static ContactSaveResult validationFailure(ValidationResult validation) {
        return new ContactSaveResult(false, "Corrige los campos marcados en rojo.", validation, null);
    }

    public static ContactSaveResult error(String message) {
        return new ContactSaveResult(false, message, new ValidationResult(), null);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public ValidationResult getValidation() {
        return validation;
    }

    public Contact getContact() {
        return contact;
    }
}
