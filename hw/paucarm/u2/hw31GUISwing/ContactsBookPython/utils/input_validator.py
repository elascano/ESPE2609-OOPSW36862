# @author Paucar Matias, ByteWorks, @ESPE
import re
from datetime import date, datetime

LETTER = r"[^\W\d_]"

# what the user can type in each field: (allowed characters, maximum length)
ALLOWED_INPUT = {
    "id": (r"[0-9]*", 9),
    "full_name": (rf"(?:{LETTER}| )*", 60),
    "email": (r"[A-Za-z0-9._%+@-]*", 100),
    "cell_phone_number": (r"[0-9]*", 10),
    "instagram": (r"[A-Za-z0-9._]*", 30),
    "facebook": (r"[A-Za-z0-9.]*", 50),
    "birth_date": (r"[0-9/]*", 10),
}

MESSAGES = {
    "id": "- id: only numbers greater than 0",
    "full_name": "- Full Name: name and last name, only letters",
    "email": "- Email: invalid format (ex: user@espe.edu.ec)",
    "cell_phone_number": "- Cell Phone Number: 10 digits starting with 09",
    "instagram": "- Instagram: only letters, numbers, '.' and '_'",
    "facebook": "- Facebook: at least 5 characters (letters, numbers and '.')",
    "birth_date": "- Birth Date: real date in format dd/MM/yyyy, not in the future",
}


def is_input_allowed(field, text):
    pattern, max_length = ALLOWED_INPUT[field]
    return len(text) <= max_length and re.fullmatch(pattern, text) is not None


def normalize_spaces(text):
    return " ".join(text.split())


def parse_date(text):
    if not re.fullmatch(r"[0-9]{2}/[0-9]{2}/[0-9]{4}", text):
        return None
    try:
        return datetime.strptime(text, "%d/%m/%Y").date()
    except ValueError:
        return None


def is_valid_birth_date(text):
    birth_date = parse_date(text)
    today = date.today()
    return birth_date is not None and birth_date <= today and today.year - birth_date.year <= 120


def find_invalid_fields(data):
    """Returns the names of the fields with wrong data."""
    valid = {
        "id": re.fullmatch(r"[0-9]{1,9}", data["id"]) is not None and int(data["id"]) > 0,
        "full_name": re.fullmatch(
            rf"{LETTER}{{2,}}( {LETTER}{{2,}})+", normalize_spaces(data["full_name"])),
        "email": re.fullmatch(
            r"[A-Za-z0-9_%+-]+(\.[A-Za-z0-9_%+-]+)*@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}",
            data["email"]),
        "cell_phone_number": re.fullmatch(r"09[0-9]{8}", data["cell_phone_number"]),
        "instagram": re.fullmatch(r"[A-Za-z0-9._]{0,30}", data["instagram"]),
        "facebook": re.fullmatch(r"([A-Za-z0-9.]{5,50})?", data["facebook"]),
        "birth_date": is_valid_birth_date(data["birth_date"]),
    }
    return [field for field, is_valid in valid.items() if not is_valid]
