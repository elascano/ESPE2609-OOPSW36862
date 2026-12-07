# Reglas de validación de un contacto. No depende de Tkinter, así que se puede
# probar con unittest y reutilizar en otros formularios.
# @author Andrés Pachacama, ByteWorks, @ESPE
import re
from datetime import date, datetime


class ContactValidator:
    ID_MAX_LENGTH = 9
    NAME_MAX_LENGTH = 60
    PHONE_LENGTH = 10
    EMAIL_MAX_LENGTH = 80
    MIN_AGE = 18
    MAX_AGE = 100
    DATE_FORMAT = "%d/%m/%Y"

    # Palabras de solo letras separadas por un único espacio
    _NAME_PATTERN = re.compile(r"^[^\W\d_]+( [^\W\d_]+)*$")
    # Celular ecuatoriano: 10 dígitos que empiezan con 09
    _PHONE_PATTERN = re.compile(r"^09\d{8}$")
    _ID_PATTERN = re.compile(r"^[1-9]\d{0," + str(ID_MAX_LENGTH - 1) + r"}$")
    _EMAIL_PATTERN = re.compile(
        r"^[A-Za-z0-9+_-]+(\.[A-Za-z0-9+_-]+)*@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}$")
    _DATE_SHAPE = re.compile(r"^\d{2}/\d{2}/\d{4}$")

    @staticmethod
    def is_valid_id(id: str) -> bool:
        return id is not None and ContactValidator._ID_PATTERN.match(id) is not None

    @staticmethod
    def is_valid_name(name: str) -> bool:
        return name is not None and ContactValidator._NAME_PATTERN.match(name) is not None

    @staticmethod
    def is_valid_phone(phone: str) -> bool:
        return phone is not None and ContactValidator._PHONE_PATTERN.match(phone) is not None

    @staticmethod
    def is_valid_email(email: str) -> bool:
        return (email is not None
                and len(email) <= ContactValidator.EMAIL_MAX_LENGTH
                and ContactValidator._EMAIL_PATTERN.match(email) is not None)

    @staticmethod
    def parse_birth_date(text: str) -> date:
        """Convierte dd/MM/aaaa en date y aplica las reglas de la fecha de nacimiento.
        Lanza ValueError con el mensaje exacto para el usuario."""
        text = (text or "").strip()
        if not any(character.isdigit() for character in text):
            raise ValueError("La Fecha de nacimiento es obligatoria.")
        if not ContactValidator._DATE_SHAPE.match(text):
            raise ValueError("La Fecha de nacimiento está incompleta. Use el formato dd/MM/aaaa.")
        try:
            birth_date = datetime.strptime(text, ContactValidator.DATE_FORMAT).date()
        except ValueError:
            raise ValueError("La fecha " + text + " no existe en el calendario.") from None
        if birth_date > date.today():
            raise ValueError("La Fecha de nacimiento no puede ser una fecha futura.")
        age = ContactValidator.calculate_age(birth_date)
        if age < ContactValidator.MIN_AGE or age > ContactValidator.MAX_AGE:
            raise ValueError(f"La edad calculada es {age} años; debe estar entre "
                             f"{ContactValidator.MIN_AGE} y {ContactValidator.MAX_AGE} años.")
        return birth_date

    @staticmethod
    def calculate_age(birth_date: date) -> int:
        today = date.today()
        had_birthday = (today.month, today.day) >= (birth_date.month, birth_date.day)
        return today.year - birth_date.year - (0 if had_birthday else 1)

    @staticmethod
    def format_date(value: date) -> str:
        return value.strftime(ContactValidator.DATE_FORMAT)
