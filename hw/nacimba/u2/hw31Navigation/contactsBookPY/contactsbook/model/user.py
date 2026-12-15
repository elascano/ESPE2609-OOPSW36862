"""Application user (login)."""
from dataclasses import dataclass

MANAGER = "Manager"
FRIEND = "Friend"


@dataclass(frozen=True)
class User:
    user_name: str
    password_hash: str
    type: str

    @property
    def is_manager(self) -> bool:
        """The Manager can add, edit and delete contacts; the Friend can only read."""
        return self.type == MANAGER
