"""Keeps the user who is logged in."""
_current_user = None


def get_user():
    return _current_user


def set_user(user):
    global _current_user
    _current_user = user


def is_manager() -> bool:
    return _current_user is not None and _current_user.is_manager
