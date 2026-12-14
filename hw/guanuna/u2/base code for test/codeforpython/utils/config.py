"""Configuración de la aplicación.

Los valores se pueden cambiar con variables de entorno sin tocar el código.
La base de datos es distinta a la del proyecto Java: ``contactsbook_python``.
"""

from __future__ import annotations

import os


class AppConfig:
    """Carga la configuración de MongoDB y de los usuarios iniciales."""

    def __init__(self) -> None:
        self.mongo_uri = os.getenv(
            "MONGODB_URI",
            "mongodb+srv://cjguanuna_db_user:YKE0slhtagPBw2YD@cluster0.ncpcmb6.mongodb.net/"
            "?retryWrites=true&w=majority&appName=codeforpython",
        )
        self.database_name = os.getenv("MONGODB_DB", "contactsbook_python")
        self.users_collection = os.getenv("MONGODB_USERS_COLLECTION", "users")
        self.contacts_collection = os.getenv("MONGODB_CONTACTS_COLLECTION", "contacts")

        self.seed_enabled = os.getenv("APP_SEED_ENABLED", "true").strip().lower() in {
            "1",
            "true",
            "yes",
            "si",
            "sí",
        }
        self.seed_manager_username = os.getenv("APP_SEED_MANAGER_USERNAME", "admin")
        self.seed_manager_password = os.getenv("APP_SEED_MANAGER_PASSWORD", "1234")
        self.seed_friend_username = os.getenv("APP_SEED_FRIEND_USERNAME", "friend")
        self.seed_friend_password = os.getenv("APP_SEED_FRIEND_PASSWORD", "1234")
