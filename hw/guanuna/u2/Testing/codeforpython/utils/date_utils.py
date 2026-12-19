"""Conversión y formato de fechas.

Formatos aceptados para la fecha de nacimiento:
``dd/MM/yyyy``, ``d/M/yyyy`` y ``yyyy-MM-dd``.
"""

from __future__ import annotations

from datetime import date, datetime, time
from typing import Optional, Union

DISPLAY_FORMAT = "%d/%m/%Y"
ISO_FORMAT = "%Y-%m-%d"


def parse_birth_date(text: Optional[str]) -> Optional[date]:
    """Devuelve la fecha o ``None`` si el texto no es una fecha válida."""

    if text is None:
        return None

    value = text.strip()
    if not value:
        return None

    for date_format in (DISPLAY_FORMAT, ISO_FORMAT):
        try:
            return datetime.strptime(value, date_format).date()
        except ValueError:
            continue
    return None


def to_datetime(value: Optional[date]) -> Optional[datetime]:
    """Convierte una fecha al ``datetime`` que se guarda en MongoDB."""

    if value is None:
        return None
    return datetime.combine(value, time.min)


def format_date(value: Optional[Union[date, datetime]]) -> str:
    """Formatea una fecha para mostrarla en la interfaz."""

    if value is None:
        return ""
    if isinstance(value, datetime):
        return value.date().strftime(DISPLAY_FORMAT)
    return value.strftime(DISPLAY_FORMAT)
