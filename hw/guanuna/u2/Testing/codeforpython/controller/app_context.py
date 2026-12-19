"""Composición de dependencias de la aplicación."""

from __future__ import annotations

from controller.auth_controller import AuthController
from controller.contact_controller import ContactController
from controller.database_bootstrap import DatabaseBootstrap
from model.repositories import (
    ContactRepository,
    MongoConnection,
    UserRepository,
)
from model.validation import ContactValidator, UserValidator
from utils.config import AppConfig
from utils.security import Pbkdf2PasswordEncryptor


class AppContext:
    """Crea una sola vez las implementaciones y las inyecta."""

    _instance: "AppContext | None" = None

    @classmethod
    def get_instance(cls) -> "AppContext":
        if cls._instance is None:
            cls._instance = cls()
        return cls._instance

    def __init__(self) -> None:
        self.config = AppConfig()
        self.connection = MongoConnection(self.config.mongo_uri, self.config.database_name)
        self.user_repository = UserRepository(
            self.connection.database,
            self.config.users_collection,
        )
        self.contact_repository = ContactRepository(
            self.connection.database,
            self.config.contacts_collection,
        )
        self.password_encryptor = Pbkdf2PasswordEncryptor()
        self.user_validator = UserValidator()
        self.contact_validator = ContactValidator()

        self.database_bootstrap = DatabaseBootstrap(
            self.connection,
            self.user_repository,
            self.password_encryptor,
            self.config,
        )
        self.auth_controller = AuthController(
            self.user_repository,
            self.password_encryptor,
            self.user_validator,
            self.database_bootstrap,
        )
        self.contact_controller = ContactController(
            self.contact_repository,
            self.contact_validator,
            self.database_bootstrap,
        )

    def initialize_database(self) -> None:
        self.database_bootstrap.ensure_ready()

    def close(self) -> None:
        self.connection.close()
