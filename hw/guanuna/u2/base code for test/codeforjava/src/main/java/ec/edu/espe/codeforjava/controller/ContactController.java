package ec.edu.espe.codeforjava.controller;

import ec.edu.espe.codeforjava.model.DataAccessException;
import ec.edu.espe.codeforjava.model.DuplicateContactException;
import ec.edu.espe.codeforjava.model.Contact;
import ec.edu.espe.codeforjava.model.ContactRepository;
import ec.edu.espe.codeforjava.model.ContactValidator;
import ec.edu.espe.codeforjava.model.ValidationResult;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controlador de contactos.
 *
 * <p>Valida el contacto, comprueba que el ID no esté repetido y delega el
 * guardado en el repositorio.</p>
 */
public class ContactController {

    private static final Logger LOGGER = Logger.getLogger(ContactController.class.getName());

    private final ContactRepository contactRepository;
    private final ContactValidator contactValidator;
    private final DatabaseBootstrap databaseBootstrap;

    public ContactController(ContactRepository contactRepository, ContactValidator contactValidator,
            DatabaseBootstrap databaseBootstrap) {
        this.contactRepository = contactRepository;
        this.contactValidator = contactValidator;
        this.databaseBootstrap = databaseBootstrap;
    }

    public ValidationResult validate(Contact contact) {
        return contactValidator.validate(contact);
    }

    public ContactSaveResult save(Contact contact) {
        ValidationResult validation = contactValidator.validate(contact);
        if (!validation.isValid()) {
            return ContactSaveResult.validationFailure(validation);
        }

        try {
            databaseBootstrap.ensureReady();

            if (contactRepository.existsById(contact.getId())) {
                validation.addError(ContactValidator.ID,
                        "Ya existe un contacto con el ID " + contact.getId() + ".");
                return ContactSaveResult.validationFailure(validation);
            }

            contactRepository.save(contact);
            return ContactSaveResult.success(contact);
        } catch (DuplicateContactException ex) {
            validation.addError(ContactValidator.ID,
                    "Ya existe un contacto con el ID " + contact.getId() + ".");
            return ContactSaveResult.validationFailure(validation);
        } catch (DataAccessException ex) {
            LOGGER.log(Level.SEVERE, "Error de acceso a MongoDB al guardar el contacto.", ex);
            return ContactSaveResult.error(
                    "No se pudo guardar el contacto en MongoDB. Revisa tu conexión a Internet.");
        }
    }

    public ContactValidator getValidator() {
        return contactValidator;
    }
}
