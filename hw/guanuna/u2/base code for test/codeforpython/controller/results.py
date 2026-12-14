"""Resultados que devuelven los controladores a la vista."""

from __future__ import annotations

from dataclasses import dataclass
from typing import Optional

from model.contact import Contact
from model.user import User
from model.validation import ValidationResult


@dataclass
class LoginResult:
    success: bool
    user: Optional[User]
    message: str
    validation: ValidationResult
    authentication_failure: bool = False

    @classmethod
    def ok(cls, user: User) -> "LoginResult":
        return cls(True, user, f"Bienvenido, {user.username}.", ValidationResult())

    @classmethod
    def invalid(cls, validation: ValidationResult) -> "LoginResult":
        return cls(False, None, "Corrige los campos marcados en rojo.", validation)

    @classmethod
    def auth_failed(cls) -> "LoginResult":
        return cls(
            False,
            None,
            "Usuario o contraseña incorrectos.",
            ValidationResult(),
            authentication_failure=True,
        )

    @classmethod
    def role_mismatch(cls) -> "LoginResult":
        return cls(
            False,
            None,
            "El usuario no corresponde al tipo de usuario seleccionado.",
            ValidationResult(),
            authentication_failure=True,
        )

    @classmethod
    def error(cls, message: str) -> "LoginResult":
        return cls(False, None, message, ValidationResult())


@dataclass
class ContactSaveResult:
    success: bool
    message: str
    validation: ValidationResult
    contact: Optional[Contact]

    @classmethod
    def ok(cls, contact: Contact) -> "ContactSaveResult":
        return cls(
            True,
            "Contacto guardado correctamente en MongoDB.",
            ValidationResult(),
            contact,
        )

    @classmethod
    def invalid(cls, validation: ValidationResult) -> "ContactSaveResult":
        return cls(False, "Corrige los campos marcados en rojo.", validation, None)

    @classmethod
    def error(cls, message: str) -> "ContactSaveResult":
        return cls(False, message, ValidationResult(), None)
