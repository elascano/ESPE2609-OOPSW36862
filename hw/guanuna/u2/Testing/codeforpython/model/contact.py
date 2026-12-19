"""Entidad de dominio que representa un contacto."""

from __future__ import annotations

from dataclasses import dataclass, field
from datetime import date
from typing import List, Optional


@dataclass
class Contact:
    """Datos de un contacto de la agenda.

    No conoce Tkinter ni MongoDB. La conversión a documento se hace en el
    repositorio.
    """

    id: int
    full_name: str
    email: str
    cell_phone_number: str
    instagram: str
    facebook: str
    is_known: bool
    type: str
    gender: str
    hobbies: List[str] = field(default_factory=list)
    birth_date: Optional[date] = None
    comments: str = ""

    def to_display_text(self) -> str:
        """Texto legible para mostrar después de guardar."""

        return (
            "Detalle del contacto:\n"
            f" - ID: {self.id}\n"
            f" - Nombre completo: {self.full_name}\n"
            f" - Correo: {self.email}\n"
            f" - Celular: {self.cell_phone_number}\n"
            f" - Instagram: {self.instagram}\n"
            f" - Facebook: {self.facebook}\n"
            f" - Conocido: {'Si' if self.is_known else 'No'}\n"
            f" - Tipo: {self.type}\n"
            f" - Genero: {self.gender}\n"
            f" - Pasatiempos: {', '.join(self.hobbies)}\n"
            f" - Fecha de nacimiento: {self.birth_date.strftime('%d/%m/%Y') if self.birth_date else ''}\n"
            f" - Comentarios: {self.comments}"
        )
