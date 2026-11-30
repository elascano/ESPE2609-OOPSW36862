"""Keeps the contacts in memory and shares them between the windows.
Author: Nacimba Mateo, Group5, @ESPE"""
from ec.edu.espe.contactsbook.model.contact import Contact


class ContactController:
    def __init__(self) -> None:
        self._contacts: list[Contact] = []

    def exists_id(self, contact_id: int) -> bool:
        return any(c.id == contact_id for c in self._contacts)

    def add(self, contact: Contact) -> None:
        if self.exists_id(contact.id):
            raise ValueError(f"A contact with id {contact.id} already exists.")
        self._contacts.append(contact)

    def remove_by_id(self, contact_id: int) -> bool:
        before = len(self._contacts)
        self._contacts = [c for c in self._contacts if c.id != contact_id]
        return len(self._contacts) < before

    def get_all(self) -> list[Contact]:
        return list(self._contacts)

    def count(self) -> int:
        return len(self._contacts)
