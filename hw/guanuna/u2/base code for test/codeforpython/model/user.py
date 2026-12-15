"""Entidades de usuario y roles del sistema."""

from __future__ import annotations

from dataclasses import dataclass
from datetime import datetime
from enum import Enum
from typing import Optional


class UserRole(Enum):
    """Roles disponibles en el login."""

    MANAGER = "Manager"
    FRIEND = "Friends"

    @classmethod
    def from_display_name(cls, display_name: Optional[str]) -> Optional["UserRole"]:
        if display_name is None:
            return None

        normalized = display_name.strip().casefold()
        for role in cls:
            if role.value.casefold() == normalized:
                return role
        return None

    @classmethod
    def from_name(cls, name: Optional[str]) -> Optional["UserRole"]:
        if name is None:
            return None
        try:
            return cls[name]
        except KeyError:
            return None


@dataclass
class User:
    """Usuario almacenado en MongoDB.

    ``password_hash`` siempre contiene el valor PBKDF2, nunca la contraseña
    en texto plano.
    """

    username: str
    password_hash: str
    role: UserRole
    active: bool = True
    created_at: Optional[datetime] = None
