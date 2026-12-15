"""Date helpers (format dd/MM/yyyy)."""
import re
from datetime import date, datetime

FORMAT = "%d/%m/%Y"


def parse(text):
    """Strict parse of dd/MM/yyyy. Returns a date or None."""
    if not isinstance(text, str) or not re.fullmatch(r"\d{2}/\d{2}/\d{4}", text):
        return None
    try:
        return datetime.strptime(text, FORMAT).date()
    except ValueError:
        return None


def format_date(value) -> str:
    return value.strftime(FORMAT) if value else ""


def age(birth: date, today: date = None) -> int:
    today = today or date.today()
    return today.year - birth.year - ((today.month, today.day) < (birth.month, birth.day))


def birthday_in_year(birth: date, year: int) -> date:
    try:
        return birth.replace(year=year)
    except ValueError:  # 29 February in a non leap year
        return date(year, 2, 28)


def next_birthday(birth: date, from_date: date) -> date:
    """Next birthday on or after from_date."""
    candidate = birthday_in_year(birth, from_date.year)
    return candidate if candidate >= from_date else birthday_in_year(birth, from_date.year + 1)
