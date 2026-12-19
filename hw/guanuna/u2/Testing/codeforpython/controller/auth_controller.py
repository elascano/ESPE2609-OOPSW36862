"""Controlador de inicio de sesión."""

from __future__ import annotations

from controller.results import LoginResult
from model.repositories import DataAccessException, UserRepository
from model.user import UserRole
from model.validation import UserValidator
from utils.security import Pbkdf2PasswordEncryptor


class AuthController:
    """Coordina validación, acceso a datos y verificación de contraseña."""

    def __init__(
        self,
        user_repository: UserRepository,
        password_encryptor: Pbkdf2PasswordEncryptor,
        user_validator: UserValidator,
        database_bootstrap,
    ) -> None:
        self._user_repository = user_repository
        self._password_encryptor = password_encryptor
        self._user_validator = user_validator
        self._database_bootstrap = database_bootstrap

    def login(self, username: str, password: str, role_display_name: str) -> LoginResult:
        validation = self._user_validator.validate(username, password, role_display_name)
        if not validation.is_valid():
            return LoginResult.invalid(validation)

        try:
            self._database_bootstrap.ensure_ready()

            normalized_username = username.strip().lower()
            user = self._user_repository.find_by_username(normalized_username)
            if user is None or not user.active:
                return LoginResult.auth_failed()

            if not self._password_encryptor.matches(password, user.password_hash):
                return LoginResult.auth_failed()

            selected_role = UserRole.from_display_name(role_display_name)
            if selected_role is None or selected_role != user.role:
                return LoginResult.role_mismatch()

            return LoginResult.ok(user)
        except DataAccessException:
            return LoginResult.error(
                "No se pudo conectar con MongoDB. Revisa tu conexión a Internet."
            )
