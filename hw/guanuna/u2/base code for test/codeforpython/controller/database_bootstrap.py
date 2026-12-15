"""Preparación inicial de la base de datos."""

from __future__ import annotations

import logging
from datetime import datetime, timezone

from pymongo.errors import PyMongoError

from model.repositories import (
    DataAccessException,
    MongoConnection,
    UserRepository,
)
from model.user import User, UserRole
from utils.config import AppConfig
from utils.security import Pbkdf2PasswordEncryptor

LOGGER = logging.getLogger(__name__)


class DatabaseBootstrap:
    """Crea índices y los usuarios iniciales la primera vez."""

    def __init__(
        self,
        connection: MongoConnection,
        user_repository: UserRepository,
        password_encryptor: Pbkdf2PasswordEncryptor,
        config: AppConfig,
    ) -> None:
        self._connection = connection
        self._user_repository = user_repository
        self._password_encryptor = password_encryptor
        self._config = config
        self._ready = False

    def ensure_ready(self) -> None:
        if self._ready:
            return

        self._create_indexes()
        self._seed_initial_users()
        self._ready = True

    def _create_indexes(self) -> None:
        try:
            self._connection.database[self._config.users_collection].create_index(
                "username",
                unique=True,
                name="ux_users_username",
            )
            self._connection.database[self._config.contacts_collection].create_index(
                "id",
                unique=True,
                name="ux_contacts_id",
            )
        except PyMongoError as exc:
            # Si ya hay datos duplicados el índice no se puede crear.
            LOGGER.warning("No se pudieron crear todos los índices de MongoDB: %s", exc)

    def _seed_initial_users(self) -> None:
        if not self._config.seed_enabled:
            return

        try:
            if self._user_repository.count() > 0:
                return

            self._seed_user(
                self._config.seed_manager_username,
                self._config.seed_manager_password,
                UserRole.MANAGER,
            )
            self._seed_user(
                self._config.seed_friend_username,
                self._config.seed_friend_password,
                UserRole.FRIEND,
            )
            LOGGER.info("Usuarios iniciales creados en MongoDB.")
        except DataAccessException as exc:
            raise DataAccessException("No se pudieron preparar los usuarios iniciales.") from exc

    def _seed_user(self, username: str, plain_password: str, role: UserRole) -> None:
        normalized_username = username.strip().lower()
        if self._user_repository.exists_by_username(normalized_username):
            return

        user = User(
            username=normalized_username,
            password_hash=self._password_encryptor.encrypt(plain_password),
            role=role,
            active=True,
            created_at=datetime.now(timezone.utc),
        )
        self._user_repository.save(user)
        LOGGER.info("Usuario inicial creado: %s", normalized_username)
