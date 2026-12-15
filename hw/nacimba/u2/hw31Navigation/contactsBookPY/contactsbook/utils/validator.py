"""Central place for every validation rule of the application."""
import re
from datetime import date, timedelta

from . import date_utils

CONTACT_TYPES = ["Family", "High School", "Job", "Team mate", "Gym", "Friend"]
HOBBIES = ["Play the guitar", "Watch movies", "Play soccer", "Play Basketball",
           "Reading", "Cooking", "Running", "Swimming"]
MAX_COMMENTS = 200

LETTER = r"[^\W\d_]"  # any unicode letter


def normalize_spaces(text) -> str:
    return re.sub(r"\s+", " ", (text or "").strip())


def _full(pattern: str, text) -> bool:
    return isinstance(text, str) and re.fullmatch(pattern, text) is not None


# ------------------------------------------------------------------ login
def is_valid_user_name(text) -> bool:
    return _full(r"[A-Za-z0-9_]{3,20}", text)


def is_valid_password(text) -> bool:
    return _full(r"\S{4,20}", text)


# ---------------------------------------------------------------- contact
def is_valid_id(text) -> bool:
    return _full(r"[0-9]{1,9}", text) and int(text) > 0


def is_valid_full_name(text) -> bool:
    return _full(LETTER + r"{2,}( " + LETTER + r"{2,})+", normalize_spaces(text))


def is_valid_email(text) -> bool:
    return _full(r"[A-Za-z0-9_%+-]+(\.[A-Za-z0-9_%+-]+)*@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}", text)


def is_valid_cell_phone(text) -> bool:
    return _full(r"09[0-9]{8}", text)


def is_valid_instagram(text) -> bool:
    """Optional field."""
    return text == "" or _full(r"[A-Za-z0-9._]{1,30}", text)


def is_valid_facebook(text) -> bool:
    """Optional field."""
    return text == "" or _full(r"[A-Za-z0-9.]{5,50}", text)


def is_valid_birth_date(text) -> bool:
    value = date_utils.parse(text)
    today = date.today()
    return (value is not None and value <= today
            and value >= today - timedelta(days=int(120 * 365.25)))


def is_valid_comments(text) -> bool:
    return isinstance(text, str) and len(text) <= MAX_COMMENTS


# ----------------------------------------------------------------- search
def is_valid_search_text(text) -> bool:
    return _full(r"[\w ._@%+\-]{0,60}", text)
