/**
 * Controlador de contactos.
 */
import { DatabaseBootstrap } from "./databaseBootstrap.js";
import {
  ContactSaveResult,
  contactSaveError,
  contactSaveInvalid,
  contactSaveOk,
} from "./results.js";
import { Contact } from "../model/contact.js";
import {
  ContactRepository,
  DataAccessException,
  DuplicateContactException,
} from "../model/repositories.js";
import { ContactValidator, ValidationResult } from "../model/validation.js";

export class ContactController {
  constructor(
    private readonly contactRepository: ContactRepository,
    private readonly contactValidator: ContactValidator,
    private readonly databaseBootstrap: DatabaseBootstrap,
  ) {}

  validate(
    contact: Contact,
    birthDateText?: string | null,
    idText?: string | null,
  ): ValidationResult {
    return this.contactValidator.validate(contact, birthDateText, idText);
  }

  async save(
    contact: Contact,
    birthDateText?: string | null,
    idText?: string | null,
  ): Promise<ContactSaveResult> {
    const validation = this.validate(contact, birthDateText, idText);
    if (!validation.isValid()) {
      return contactSaveInvalid(validation);
    }

    try {
      await this.databaseBootstrap.ensureReady();

      if (await this.contactRepository.existsById(contact.id)) {
        validation.addError(
          ContactValidator.ID,
          `Ya existe un contacto con el ID ${contact.id}.`,
        );
        return contactSaveInvalid(validation);
      }

      await this.contactRepository.save(contact);
      return contactSaveOk(contact);
    } catch (error) {
      if (error instanceof DuplicateContactException) {
        validation.addError(
          ContactValidator.ID,
          `Ya existe un contacto con el ID ${contact.id}.`,
        );
        return contactSaveInvalid(validation);
      }
      if (error instanceof DataAccessException) {
        return contactSaveError(
          "No se pudo guardar el contacto en MongoDB. Revisa tu conexión a Internet.",
        );
      }
      throw error;
    }
  }
}
