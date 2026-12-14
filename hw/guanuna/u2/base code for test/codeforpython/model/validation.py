"""Reglas de validación de contactos y usuarios.

Cada método ``validate_*`` devuelve ``None`` cuando el valor es correcto o un
mensaje de error cuando no lo es. Así la vista puede reutilizar exactamente
las mismas reglas para validar en vivo mientras el usuario escribe.
"""

from __future__ import annotations

import re
from datetime import date
from typing import Dict, List, Optional

from model.contact import Contact
from model.user import UserRole
from utils import date_utils


class ValidationResult:
    """Errores de validación asociados al nombre de cada campo."""

    def __init__(self) -> None:
        self._errors: Dict[str, str] = {}

    def add_error(self, field: str, message: str) -> None:
        self._errors[field] = message

    def get_message(self, field: str) -> Optional[str]:
        return self._errors.get(field)

    def has_error(self, field: str) -> bool:
        return field in self._errors

    def is_valid(self) -> bool:
        return not self._errors

    def get_errors(self) -> Dict[str, str]:
        return dict(self._errors)

    def get_summary(self) -> str:
        return "\n".join(f"- {message}" for message in self._errors.values())


class ContactValidator:
    """Validaciones del formulario de contacto."""

    ID = "id"
    FULL_NAME = "fullName"
    EMAIL = "email"
    CELL_PHONE = "cellPhoneNumber"
    INSTAGRAM = "instagram"
    FACEBOOK = "facebook"
    TYPE = "type"
    GENDER = "gender"
    HOBBIES = "hobbies"
    BIRTH_DATE = "birthDate"
    COMMENTS = "comments"

    CONTACT_TYPES = {"Friend", "Family", "Job Mate", "Gym Mate", "Highschool"}
    MAX_ID = 9_999_999
    MAX_NAME_LENGTH = 80
    MAX_COMMENTS_LENGTH = 500
    MAX_AGE = 120

    EMAIL_PATTERN = re.compile(r"^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$")
    PHONE_PATTERN = re.compile(r"^\+?\d{7,15}$")
    INSTAGRAM_PATTERN = re.compile(r"^[A-Za-z0-9._]{1,30}$")
    FACEBOOK_HANDLE_PATTERN = re.compile(r"^[A-Za-z0-9._-]{2,50}$")
    FACEBOOK_URL_PATTERN = re.compile(
        r"^(https?://)?(www\.)?(facebook|fb)\.com/[A-Za-z0-9._\-/?=]+$",
        re.IGNORECASE,
    )

    def validate(
        self,
        contact: Optional[Contact],
        birth_date_text: Optional[str] = None,
        id_text: Optional[str] = None,
    ) -> ValidationResult:
        result = ValidationResult()

        if contact is None:
            result.add_error("contact", "El contacto no puede estar vacío.")
            return result

        if id_text is not None:
            self._add(result, self.ID, self.validate_id_text(id_text))
        else:
            self._add(result, self.ID, self.validate_id(contact.id))

        self._add(result, self.FULL_NAME, self.validate_full_name(contact.full_name))
        self._add(result, self.EMAIL, self.validate_email(contact.email))
        self._add(result, self.CELL_PHONE, self.validate_cell_phone(contact.cell_phone_number))
        self._add(result, self.INSTAGRAM, self.validate_instagram(contact.instagram))
        self._add(result, self.FACEBOOK, self.validate_facebook(contact.facebook))
        self._add(result, self.TYPE, self.validate_type(contact.type))
        self._add(result, self.GENDER, self.validate_gender(contact.gender))
        self._add(result, self.HOBBIES, self.validate_hobbies(contact.hobbies))

        date_text = birth_date_text
        if date_text is None:
            date_text = date_utils.format_date(contact.birth_date)
        self._add(result, self.BIRTH_DATE, self.validate_birth_date(date_text))

        self._add(result, self.COMMENTS, self.validate_comments(contact.comments))
        return result

    def validate_id_text(self, text: Optional[str]) -> Optional[str]:
        if text is None or not text.strip():
            return "El ID es obligatorio."

        value = text.strip()
        if not re.fullmatch(r"\d+", value):
            return "El ID debe contener solo números."

        number = int(value)
        if number > 2_147_483_647:
            return "El ID está fuera del rango permitido."
        return self.validate_id(number)

    def validate_id(self, contact_id: int) -> Optional[str]:
        if contact_id <= 0:
            return "El ID debe ser mayor que cero."
        if contact_id > self.MAX_ID:
            return f"El ID no puede superar {self.MAX_ID}."
        return None

    def validate_full_name(self, full_name: Optional[str]) -> Optional[str]:
        if full_name is None or not full_name.strip():
            return "El nombre completo es obligatorio."

        value = full_name.strip()
        if len(value) < 3:
            return "El nombre completo debe tener al menos 3 caracteres."
        if len(value) > self.MAX_NAME_LENGTH:
            return f"El nombre completo no puede superar {self.MAX_NAME_LENGTH} caracteres."
        if not value[0].isalpha() or any(
            not (character.isalpha() or character in " .'-") for character in value
        ):
            return "El nombre solo puede contener letras, espacios, puntos, apóstrofes y guiones."
        return None

    def validate_email(self, email: Optional[str]) -> Optional[str]:
        if email is None or not email.strip():
            return "El correo electrónico es obligatorio."

        value = email.strip()
        if len(value) > 100:
            return "El correo no puede superar 100 caracteres."
        if ".." in value or not self.EMAIL_PATTERN.fullmatch(value):
            return "Ingresa un correo válido, por ejemplo nombre@dominio.com."
        return None

    def validate_cell_phone(self, cell_phone: Optional[str]) -> Optional[str]:
        if cell_phone is None or not cell_phone.strip():
            return "El número de celular es obligatorio."

        if not self.PHONE_PATTERN.fullmatch(cell_phone.strip()):
            return "El celular debe tener entre 7 y 15 dígitos (puede iniciar con +)."
        return None

    def validate_instagram(self, instagram: Optional[str]) -> Optional[str]:
        if instagram is None or not instagram.strip():
            return None

        value = instagram.strip()
        if value.startswith("@"):
            value = value[1:]
        if not self.INSTAGRAM_PATTERN.fullmatch(value):
            return "El usuario de Instagram debe tener entre 1 y 30 caracteres válidos."
        return None

    def validate_facebook(self, facebook: Optional[str]) -> Optional[str]:
        if facebook is None or not facebook.strip():
            return None

        value = facebook.strip()
        if self.FACEBOOK_URL_PATTERN.fullmatch(value) or self.FACEBOOK_HANDLE_PATTERN.fullmatch(value):
            return None
        return "Ingresa un usuario o una URL válida de Facebook."

    def validate_type(self, contact_type: Optional[str]) -> Optional[str]:
        if contact_type is None or not contact_type.strip():
            return "Selecciona un tipo de contacto."
        if contact_type.strip() not in self.CONTACT_TYPES:
            return "El tipo de contacto seleccionado no es válido."
        return None

    def validate_gender(self, gender: Optional[str]) -> Optional[str]:
        if gender not in {"M", "F"}:
            return "Selecciona un género válido."
        return None

    def validate_hobbies(self, hobbies: Optional[List[str]]) -> Optional[str]:
        if hobbies is None:
            return "La lista de pasatiempos no es válida."
        if len(hobbies) > 20:
            return "No puedes seleccionar más de 20 pasatiempos."
        return None

    def validate_birth_date(self, text: Optional[str]) -> Optional[str]:
        if text is None or not text.strip():
            return "La fecha de nacimiento es obligatoria (dd/MM/yyyy)."

        parsed = date_utils.parse_birth_date(text)
        if parsed is None:
            return "La fecha debe tener el formato dd/MM/yyyy y ser real."

        today = date.today()
        if parsed > today:
            return "La fecha de nacimiento no puede estar en el futuro."
        if parsed.year < 1900:
            return "La fecha de nacimiento no puede ser anterior a 1900."

        age = today.year - parsed.year - ((today.month, today.day) < (parsed.month, parsed.day))
        if age > self.MAX_AGE:
            return f"La fecha de nacimiento no puede superar los {self.MAX_AGE} años."
        return None

    def validate_comments(self, comments: Optional[str]) -> Optional[str]:
        if comments is None:
            return None
        if len(comments) > self.MAX_COMMENTS_LENGTH:
            return f"Los comentarios no pueden superar {self.MAX_COMMENTS_LENGTH} caracteres."
        return None

    @staticmethod
    def _add(result: ValidationResult, field: str, error: Optional[str]) -> None:
        if error is not None:
            result.add_error(field, error)


class UserValidator:
    """Validaciones del login y de la creación de usuarios."""

    USERNAME = "username"
    PASSWORD = "password"
    ROLE = "role"

    USERNAME_PATTERN = re.compile(r"^[A-Za-z0-9._-]{3,30}$")
    PASSWORD_PATTERN = re.compile(r"^(?=.*[A-Za-z])(?=.*\d).{8,128}$")

    def validate(self, username: Optional[str], password: Optional[str], role_display_name: Optional[str]) -> ValidationResult:
        result = ValidationResult()
        self._add(result, self.USERNAME, self.validate_username(username))
        self._add(result, self.PASSWORD, self.validate_login_password(password))
        self._add(result, self.ROLE, self.validate_role(role_display_name))
        return result

    def validate_username(self, username: Optional[str]) -> Optional[str]:
        if username is None or not username.strip():
            return "El usuario es obligatorio."
        if not self.USERNAME_PATTERN.fullmatch(username.strip()):
            return "El usuario debe tener de 3 a 30 caracteres: letras, números, punto, guion o guion bajo."
        return None

    def validate_login_password(self, password: Optional[str]) -> Optional[str]:
        if password is None or password == "":
            return "La contraseña es obligatoria."
        if len(password) > 128:
            return "La contraseña no puede superar 128 caracteres."
        return None

    def validate_new_password(self, password: Optional[str]) -> Optional[str]:
        if password is None or password == "":
            return "La contraseña es obligatoria."
        if not self.PASSWORD_PATTERN.fullmatch(password):
            return "La contraseña debe tener al menos 8 caracteres, una letra y un número."
        return None

    def validate_role(self, role_display_name: Optional[str]) -> Optional[str]:
        if UserRole.from_display_name(role_display_name) is None:
            return "Selecciona un tipo de usuario válido."
        return None

    @staticmethod
    def _add(result: ValidationResult, field: str, error: Optional[str]) -> None:
        if error is not None:
            result.add_error(field, error)
