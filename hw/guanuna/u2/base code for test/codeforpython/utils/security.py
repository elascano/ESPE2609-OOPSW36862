"""Protección de contraseñas con PBKDF2-HMAC-SHA256.

El formato guardado en MongoDB es el mismo que usa el proyecto Java:

``pbkdf2_sha256$iteraciones$salBase64$hashBase64``

La contraseña nunca se guarda en texto plano y no se puede desencriptar:
solo se compara el hash calculado con el hash almacenado.
"""

from __future__ import annotations

import base64
import binascii
import hashlib
import hmac
import secrets

PREFIX = "pbkdf2_sha256"
ITERATIONS = 210_000
KEY_LENGTH = 32
SALT_LENGTH = 16


class Pbkdf2PasswordEncryptor:
    """Genera y verifica hashes PBKDF2 con sal aleatoria."""

    def encrypt(self, plain_password: str) -> str:
        if not plain_password:
            raise ValueError("La contraseña no puede estar vacía.")

        salt = secrets.token_bytes(SALT_LENGTH)
        derived = hashlib.pbkdf2_hmac(
            "sha256",
            plain_password.encode("utf-8"),
            salt,
            ITERATIONS,
            dklen=KEY_LENGTH,
        )
        salt_b64 = base64.b64encode(salt).decode("ascii")
        hash_b64 = base64.b64encode(derived).decode("ascii")
        return f"{PREFIX}${ITERATIONS}${salt_b64}${hash_b64}"

    def matches(self, plain_password: str, encrypted_password: str) -> bool:
        if not plain_password or not encrypted_password:
            return False

        parts = encrypted_password.split("$")
        if len(parts) != 4 or parts[0] != PREFIX:
            return False

        try:
            iterations = int(parts[1])
            salt = base64.b64decode(parts[2], validate=True)
            expected_hash = base64.b64decode(parts[3], validate=True)
        except (ValueError, TypeError, binascii.Error):
            return False

        if iterations <= 0 or not salt or not expected_hash:
            return False

        actual_hash = hashlib.pbkdf2_hmac(
            "sha256",
            plain_password.encode("utf-8"),
            salt,
            iterations,
            dklen=len(expected_hash),
        )
        return hmac.compare_digest(expected_hash, actual_hash)
