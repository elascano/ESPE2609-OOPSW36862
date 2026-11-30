"""Validation rules (no GUI). Every validate_* function returns an error message,
or None when the value is valid.   Author: Nacimba Mateo, Group5, @ESPE"""
import re
from datetime import date, datetime

DATE_PATTERN = "dd/MM/yyyy"
MAX_AGE_YEARS = 120

_ID = re.compile(r"[1-9]\d{0,8}")
_FULL_NAME = re.compile(r"[^\W\d_]+(?:[ '\-][^\W\d_]+)+")          # letters only, >= 2 words
_EMAIL = re.compile(
    r"[A-Za-z0-9]+(?:[._%+\-][A-Za-z0-9]+)*@[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*"
    r"(?:\.[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*)*\.[A-Za-z]{2,}"
)
# Ecuadorian mobile number: 09 + 8 digits (change here if you need other countries)
_CELL_PHONE = re.compile(r"09\d{8}")
_INSTAGRAM = re.compile(r"@?[A-Za-z0-9._]{1,30}")
_FACEBOOK = re.compile(r"[A-Za-z0-9.]{5,50}")
_DATE_SHAPE = re.compile(r"\d{2}/\d{2}/\d{4}")


def _clean(value) -> str:
    return "" if value is None else str(value).strip()


def validate_id(value):
    v = _clean(value)
    if not v:
        return "Id: is required."
    if not _ID.fullmatch(v):
        return "Id: must be a positive whole number (1 to 9 digits, no leading zeros)."
    return None


def validate_full_name(value):
    v = _clean(value)
    if not v:
        return "Full Name: is required."
    if len(v) < 3 or len(v) > 60:
        return "Full Name: must have between 3 and 60 characters."
    if not _FULL_NAME.fullmatch(v):
        return "Full Name: enter at least name and surname, using only letters (single spaces, ' or - between words)."
    return None


def validate_email(value):
    v = _clean(value)
    if not v:
        return "Email: is required."
    if len(v) > 100:
        return "Email: must have at most 100 characters."
    if not _EMAIL.fullmatch(v):
        return "Email: invalid format (example: name@domain.com)."
    return None


def validate_cell_phone(value):
    v = _clean(value)
    if not v:
        return "Cell Phone Number: is required."
    if not _CELL_PHONE.fullmatch(v):
        return "Cell Phone Number: must have 10 digits and start with 09 (example: 0991234567)."
    return None


def validate_instagram(value):
    """Optional field."""
    v = _clean(value)
    if not v:
        return None
    if not _INSTAGRAM.fullmatch(v):
        return "Instagram: use 1 to 30 letters, digits, dots or underscores (optional leading @)."
    return None


def validate_facebook(value):
    """Optional field."""
    v = _clean(value)
    if not v:
        return None
    if not _FACEBOOK.fullmatch(v):
        return "Facebook: use 5 to 50 letters, digits or dots."
    return None


def _years_ago(today: date, years: int) -> date:
    try:
        return today.replace(year=today.year - years)
    except ValueError:                      # today is 29/02
        return today.replace(year=today.year - years, day=28)


def validate_birth_date(value):
    v = _clean(value)
    if not v:
        return f"Birth Date: is required ({DATE_PATTERN})."
    if not _DATE_SHAPE.fullmatch(v):
        return f"Birth Date: use the format {DATE_PATTERN} (example: 25/12/2000)."
    try:
        d = datetime.strptime(v, "%d/%m/%Y").date()
    except ValueError:
        return "Birth Date: that date does not exist in the calendar."
    today = date.today()
    if d > today:
        return "Birth Date: cannot be in the future."
    if d < _years_ago(today, MAX_AGE_YEARS):
        return f"Birth Date: cannot be more than {MAX_AGE_YEARS} years ago."
    return None


def validate_comments(value):
    """Optional field."""
    if value is not None and len(value) > 200:
        return "Comments: maximum 200 characters."
    return None


def parse_birth_date(value) -> date:
    """Call only after validate_birth_date returned None."""
    return datetime.strptime(_clean(value), "%d/%m/%Y").date()


# ---- Rules for "text that is allowed while typing" (they accept partial values) ----
def _rule(pattern: str):
    rx = re.compile(pattern)
    return lambda text: rx.fullmatch(text) is not None


class InputRules:
    ID = staticmethod(_rule(r"|[1-9]\d{0,8}"))
    FULL_NAME = staticmethod(_rule(r"(?! )(?!.*  )(?:[^\W\d_]| |'|-){0,60}"))
    EMAIL = staticmethod(_rule(r"[A-Za-z0-9._%+\-@]{0,100}"))
    CELL_PHONE = staticmethod(_rule(r"|0|09\d{0,8}"))
    INSTAGRAM = staticmethod(_rule(r"@?[A-Za-z0-9._]{0,30}"))
    FACEBOOK = staticmethod(_rule(r"[A-Za-z0-9.]{0,50}"))
    BIRTH_DATE = staticmethod(_rule(r"[0-9/]{0,10}"))
    COMMENTS = staticmethod(lambda text: len(text) <= 200)
