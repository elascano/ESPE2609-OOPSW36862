"""Conexión a MongoDB y repositorios de usuarios y contactos."""

from __future__ import annotations

from datetime import datetime, time, timezone
from typing import Optional

from pymongo import MongoClient
from pymongo.errors import DuplicateKeyError, PyMongoError

from model.contact import Contact
from model.user import User, UserRole


class DataAccessException(RuntimeError):
    """Error controlado de la capa de persistencia."""


class DuplicateContactException(DataAccessException):
    """Ya existe un contacto con el mismo ID."""


class MongoConnection:
    """Cliente de MongoDB y base de datos seleccionada."""

    def __init__(self, uri: str, database_name: str) -> None:
        self._client = MongoClient(uri, serverSelectionTimeoutMS=10_000)
        self._database = self._client[database_name]

    @property
    def database(self):
        return self._database

    def ping(self) -> None:
        self._client.admin.command("ping")

    def close(self) -> None:
        self._client.close()


def contact_to_document(contact: Contact) -> dict:
    """Convierte un contacto al documento que se guarda en MongoDB."""

    birth_date = None
    if contact.birth_date is not None:
        birth_date = datetime.combine(contact.birth_date, time.min)

    return {
        "id": contact.id,
        "fullName": contact.full_name,
        "email": contact.email,
        "cellPhoneNumber": contact.cell_phone_number,
        "instagram": contact.instagram,
        "facebook": contact.facebook,
        "isKnow": contact.is_known,
        "type": contact.type,
        "gender": contact.gender,
        "hobbies": list(contact.hobbies or []),
        "birthDate": birth_date,
        "comments": contact.comments,
    }


def contact_from_document(document: Optional[dict]) -> Optional[Contact]:
    """Convierte un documento de MongoDB a un contacto."""

    if not document:
        return None

    stored_birth_date = document.get("birthDate")
    birth_date = stored_birth_date.date() if isinstance(stored_birth_date, datetime) else None

    return Contact(
        id=int(document.get("id", 0)),
        full_name=document.get("fullName") or "",
        email=document.get("email") or "",
        cell_phone_number=document.get("cellPhoneNumber") or "",
        instagram=document.get("instagram") or "",
        facebook=document.get("facebook") or "",
        is_known=bool(document.get("isKnow", False)),
        type=document.get("type") or "",
        gender=document.get("gender") or "",
        hobbies=list(document.get("hobbies") or []),
        birth_date=birth_date,
        comments=document.get("comments") or "",
    )


def user_to_document(user: User) -> dict:
    """Convierte un usuario al documento que se guarda en MongoDB."""

    return {
        "username": user.username,
        "passwordHash": user.password_hash,
        "role": user.role.name,
        "active": user.active,
        "createdAt": user.created_at or datetime.now(timezone.utc),
    }


def user_from_document(document: Optional[dict]) -> Optional[User]:
    """Convierte un documento de MongoDB a un usuario."""

    if not document:
        return None

    role = UserRole.from_name(document.get("role"))
    if role is None:
        raise DataAccessException(f"Rol de usuario desconocido: {document.get('role')!r}")

    created_at = document.get("createdAt")
    if isinstance(created_at, datetime) and created_at.tzinfo is None:
        created_at = created_at.replace(tzinfo=timezone.utc)

    return User(
        username=document.get("username") or "",
        password_hash=document.get("passwordHash") or "",
        role=role,
        active=not (document.get("active") is False),
        created_at=created_at,
    )


class UserRepository:
    """Acceso a la colección de usuarios."""

    def __init__(self, database, collection_name: str) -> None:
        self._collection = database[collection_name]

    def count(self) -> int:
        try:
            return self._collection.count_documents({})
        except PyMongoError as exc:
            raise DataAccessException("No se pudieron contar los usuarios.") from exc

    def exists_by_username(self, username: str) -> bool:
        try:
            return self._collection.count_documents({"username": username}, limit=1) > 0
        except PyMongoError as exc:
            raise DataAccessException("No se pudo consultar el usuario.") from exc

    def find_by_username(self, username: str) -> Optional[User]:
        try:
            document = self._collection.find_one({"username": username})
        except PyMongoError as exc:
            raise DataAccessException("No se pudo consultar el usuario.") from exc
        return user_from_document(document)

    def save(self, user: User) -> None:
        try:
            self._collection.insert_one(user_to_document(user))
        except PyMongoError as exc:
            raise DataAccessException("No se pudo guardar el usuario.") from exc


class ContactRepository:
    """Acceso a la colección de contactos."""

    def __init__(self, database, collection_name: str) -> None:
        self._collection = database[collection_name]

    def exists_by_id(self, contact_id: int) -> bool:
        try:
            return self._collection.count_documents({"id": contact_id}, limit=1) > 0
        except PyMongoError as exc:
            raise DataAccessException("No se pudo consultar el contacto.") from exc

    def save(self, contact: Contact) -> None:
        try:
            self._collection.insert_one(contact_to_document(contact))
        except DuplicateKeyError as exc:
            raise DuplicateContactException(
                f"Ya existe un contacto con el ID {contact.id}."
            ) from exc
        except PyMongoError as exc:
            raise DataAccessException("No se pudo guardar el contacto.") from exc

    def find_all(self) -> list[Contact]:
        try:
            return [
                contact
                for document in self._collection.find().sort("id", 1)
                if (contact := contact_from_document(document)) is not None
            ]
        except PyMongoError as exc:
            raise DataAccessException("No se pudieron leer los contactos.") from exc
