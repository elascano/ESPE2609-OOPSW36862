"""Prueba rápida del backend sin abrir la interfaz gráfica.

Ejecutar desde la carpeta ``codeforpython``:

    python smoke_test.py

Crea y elimina un contacto temporal en la base ``contactsbook_python``.
"""

from __future__ import annotations

import logging
import os
import sys
from datetime import date

PROJECT_ROOT = os.path.dirname(os.path.abspath(__file__))
if PROJECT_ROOT not in sys.path:
    sys.path.insert(0, PROJECT_ROOT)

# La consola de Windows puede usar una codificación que no soporta acentos.
if hasattr(sys.stdout, "reconfigure"):
    sys.stdout.reconfigure(encoding="utf-8")
if hasattr(sys.stderr, "reconfigure"):
    sys.stderr.reconfigure(encoding="utf-8")

from controller.app_context import AppContext  # noqa: E402
from model.contact import Contact  # noqa: E402
from model.validation import ContactValidator  # noqa: E402
from utils.security import Pbkdf2PasswordEncryptor  # noqa: E402


def main() -> None:
    logging.basicConfig(level=logging.INFO, format="%(levelname)s %(name)s: %(message)s")

    encryptor = Pbkdf2PasswordEncryptor()
    password_hash = encryptor.encrypt("1234")
    assert encryptor.matches("1234", password_hash)
    assert not encryptor.matches("otra", password_hash)
    assert password_hash.startswith("pbkdf2_sha256$")
    print("Hash PBKDF2: OK")

    validator = ContactValidator()
    assert validator.validate_email("correo-sin-arroba") is not None
    assert validator.validate_email("nombre@dominio.com") is None
    assert validator.validate_birth_date("31/02/2020") is not None
    assert validator.validate_birth_date("15/05/2004") is None
    print("Validaciones: OK")

    context = AppContext.get_instance()
    test_id = 9_000_001

    try:
        context.initialize_database()

        login = context.auth_controller.login("admin", "1234", "Manager")
        assert login.success, login.message
        print(f"Login admin: OK ({login.message})")

        bad_login = context.auth_controller.login("admin", "incorrecta", "Manager")
        assert not bad_login.success and bad_login.authentication_failure
        print("Login incorrecto rechazado: OK")

        contacts = context.connection.database[context.config.contacts_collection]
        contacts.delete_one({"id": test_id})

        contact = Contact(
            id=test_id,
            full_name="Prueba Python",
            email="python@example.com",
            cell_phone_number="0987654321",
            instagram="@python",
            facebook="python.test",
            is_known=True,
            type="Friend",
            gender="M",
            hobbies=["Reading"],
            birth_date=date(2004, 5, 15),
            comments="Prueba automática",
        )

        saved = context.contact_controller.save(
            contact,
            birth_date_text="15/05/2004",
            id_text=str(test_id),
        )
        assert saved.success, saved.message
        print(f"Guardado en MongoDB: OK ({saved.message})")

        duplicated = context.contact_controller.save(
            contact,
            birth_date_text="15/05/2004",
            id_text=str(test_id),
        )
        assert not duplicated.success
        assert duplicated.validation.has_error(ContactValidator.ID)
        print("ID duplicado rechazado: OK")

        document = contacts.find_one({"id": test_id})
        assert document is not None
        assert document["fullName"] == "Prueba Python"
        assert document["email"] == "python@example.com"
        assert "birthDate" in document
        print("Documento verificado en MongoDB: OK")

        user_document = context.connection.database[context.config.users_collection].find_one(
            {"username": "admin"}
        )
        assert user_document is not None
        assert user_document["passwordHash"] != "1234"
        assert user_document["passwordHash"].startswith("pbkdf2_sha256$")
        print("Usuario admin con contrasena hasheada: OK")

        contacts.delete_one({"id": test_id})
        print("Contacto temporal eliminado: OK")
    finally:
        context.close()


if __name__ == "__main__":
    main()
