"""Controlador de contactos."""

from __future__ import annotations

from controller.results import ContactSaveResult
from model.contact import Contact
from model.repositories import ContactRepository, DataAccessException, DuplicateContactException
from model.validation import ContactValidator, ValidationResult


class ContactController:
    """Valida el contacto, comprueba el ID y delega el guardado."""

    def __init__(
        self,
        contact_repository: ContactRepository,
        contact_validator: ContactValidator,
        database_bootstrap,
    ) -> None:
        self._contact_repository = contact_repository
        self._contact_validator = contact_validator
        self._database_bootstrap = database_bootstrap

    def validate(
        self,
        contact: Contact,
        birth_date_text: str | None = None,
        id_text: str | None = None,
    ) -> ValidationResult:
        return self._contact_validator.validate(
            contact,
            birth_date_text=birth_date_text,
            id_text=id_text,
        )

    def save(
        self,
        contact: Contact,
        birth_date_text: str | None = None,
        id_text: str | None = None,
    ) -> ContactSaveResult:
        validation = self.validate(contact, birth_date_text=birth_date_text, id_text=id_text)
        if not validation.is_valid():
            return ContactSaveResult.invalid(validation)

        try:
            self._database_bootstrap.ensure_ready()

            if self._contact_repository.exists_by_id(contact.id):
                validation.add_error(
                    ContactValidator.ID,
                    f"Ya existe un contacto con el ID {contact.id}.",
                )
                return ContactSaveResult.invalid(validation)

            self._contact_repository.save(contact)
            return ContactSaveResult.ok(contact)
        except DuplicateContactException:
            validation.add_error(
                ContactValidator.ID,
                f"Ya existe un contacto con el ID {contact.id}.",
            )
            return ContactSaveResult.invalid(validation)
        except DataAccessException:
            return ContactSaveResult.error(
                "No se pudo guardar el contacto en MongoDB. Revisa tu conexión a Internet."
            )
