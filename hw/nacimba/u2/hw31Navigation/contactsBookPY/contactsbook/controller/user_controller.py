"""Reads the users from data/users.csv (line format: user|sha256|type).

The file is created with two default users the first time.
"""
import hashlib
from pathlib import Path

from ..model.user import FRIEND, MANAGER, User

DEFAULT_DATA_DIR = Path(__file__).resolve().parents[2] / "data"


def hash_password(password: str) -> str:
    return hashlib.sha256(password.encode("utf-8")).hexdigest()


class UserController:
    def __init__(self, data_dir=None):
        self._file = Path(data_dir or DEFAULT_DATA_DIR) / "users.csv"
        self._users = []
        self._load()

    def authenticate(self, user_name: str, password: str, user_type: str):
        """Returns the User when the three values match, otherwise None."""
        hashed = hash_password(password)
        for user in self._users:
            if (user.user_name == user_name and user.password_hash == hashed
                    and user.type == user_type):
                return user
        return None

    def _load(self):
        if not self._file.exists():
            self._users = [User("Mateo", hash_password("Nacimba"), MANAGER),
                           User("Matias", hash_password("Paucar"), FRIEND)]
            self._save()
            return
        for line in self._file.read_text(encoding="utf-8").splitlines():
            parts = line.split("|")
            if len(parts) == 3:
                self._users.append(User(*parts))

    def _save(self):
        self._file.parent.mkdir(parents=True, exist_ok=True)
        lines = [f"{u.user_name}|{u.password_hash}|{u.type}" for u in self._users]
        self._file.write_text("\n".join(lines) + "\n", encoding="utf-8")
