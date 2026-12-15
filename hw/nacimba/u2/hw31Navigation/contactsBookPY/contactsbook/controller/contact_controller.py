"""Stores the contacts in data/contacts.csv (one per line, fields separated by '|').

The file format is the same used by the Java version.
"""
from datetime import date
from pathlib import Path

from ..model.contact import Contact
from ..utils import date_utils

DEFAULT_DATA_DIR = Path(__file__).resolve().parents[2] / "data"


def _esc(text: str) -> str:
    return text.replace("\\", "\\\\").replace("|", "\\p").replace("\n", "\\n").replace("\r", "\\r")


def _unesc(text: str) -> str:
    out, i = [], 0
    while i < len(text):
        ch = text[i]
        if ch == "\\" and i + 1 < len(text):
            i += 1
            out.append({"p": "|", "n": "\n", "r": "\r"}.get(text[i], text[i]))
        else:
            out.append(ch)
        i += 1
    return "".join(out)


class ContactController:
    def __init__(self, data_dir=None):
        self._file = Path(data_dir or DEFAULT_DATA_DIR) / "contacts.csv"
        self._contacts = []
        self._load()

    # ------------------------------------------------------------------ CRUD
    def find_all(self):
        return sorted(self._contacts, key=lambda c: c.id)

    def find_by_id(self, contact_id: int):
        return next((c for c in self._contacts if c.id == contact_id), None)

    def exists_id(self, contact_id: int) -> bool:
        return self.find_by_id(contact_id) is not None

    def exists_email(self, email: str, ignore_id: int = -1) -> bool:
        return any(c.id != ignore_id and c.email.lower() == email.lower() for c in self._contacts)

    def exists_cell_phone(self, phone: str, ignore_id: int = -1) -> bool:
        return any(c.id != ignore_id and c.cell_phone_number == phone for c in self._contacts)

    def add(self, contact: Contact):
        self._contacts.append(contact)
        self._save()

    def update(self, contact: Contact):
        for i, current in enumerate(self._contacts):
            if current.id == contact.id:
                self._contacts[i] = contact
                self._save()
                return

    def delete(self, contact_id: int) -> bool:
        before = len(self._contacts)
        self._contacts = [c for c in self._contacts if c.id != contact_id]
        removed = len(self._contacts) != before
        if removed:
            self._save()
        return removed

    def search(self, field="All fields", text="", contact_type=None, gender=None):
        """field: All fields / ID / Full Name / Email / Cell Phone; gender: 'M', 'F' or None."""
        needle = text.strip().lower()
        result = []
        for c in self.find_all():
            if contact_type and contact_type != c.type:
                continue
            if gender and gender != c.gender:
                continue
            if not needle or self._matches(c, field, needle):
                result.append(c)
        return result

    @staticmethod
    def _matches(c, field, needle) -> bool:
        cid, name, email, phone = str(c.id), c.full_name.lower(), c.email.lower(), c.cell_phone_number
        if field == "ID":
            return cid == needle
        if field == "Full Name":
            return needle in name
        if field == "Email":
            return needle in email
        if field == "Cell Phone":
            return needle in phone
        return cid == needle or needle in name or needle in email or needle in phone

    def upcoming_birthdays(self, limit: int):
        today = date.today()
        ordered = sorted(self.find_all(), key=lambda c: date_utils.next_birthday(c.birth_date, today))
        return ordered[:limit]

    # ----------------------------------------------------------- persistence
    def _load(self):
        if not self._file.exists():
            self._seed()
            self._save()
            return
        for line in self._file.read_text(encoding="utf-8").splitlines():
            contact = self._from_line(line)
            if contact:
                self._contacts.append(contact)

    def _save(self):
        self._file.parent.mkdir(parents=True, exist_ok=True)
        lines = [self._to_line(c) for c in self.find_all()]
        self._file.write_text("\n".join(lines) + ("\n" if lines else ""), encoding="utf-8")

    @staticmethod
    def _to_line(c: Contact) -> str:
        return "|".join([str(c.id), _esc(c.full_name), _esc(c.email), _esc(c.cell_phone_number),
                         _esc(c.instagram), _esc(c.facebook), "true" if c.is_known else "false",
                         _esc(c.type), c.gender, _esc(";".join(c.hobbies)),
                         date_utils.format_date(c.birth_date), _esc(c.comments)])

    @staticmethod
    def _from_line(line: str):
        p = line.split("|")
        if len(p) != 12:
            return None
        try:
            hobbies = [h for h in _unesc(p[9]).split(";") if h]
            return Contact(int(p[0]), _unesc(p[1]), _unesc(p[2]), _unesc(p[3]), _unesc(p[4]),
                           _unesc(p[5]), p[6].lower() == "true", _unesc(p[7]), p[8][0], hobbies,
                           date_utils.parse(p[10]), _unesc(p[11]))
        except (ValueError, IndexError):
            return None

    def _seed(self):
        self._contacts = [
            Contact(1, "Mateo Nacimba", "mateo.nacimba@espe.edu.ec", "0991234567", "mateo.nacimba",
                    "mateo.nacimba", True, "Friend", "M", ["Play soccer", "Reading"],
                    date(2006, 12, 3), "Project partner"),
            Contact(2, "Matias Paucar", "matias.paucar@espe.edu.ec", "0987654321", "matias.paucar",
                    "", True, "Team mate", "M", ["Play the guitar", "Watch movies"],
                    date(2007, 3, 25), ""),
            Contact(3, "Daniela Torres", "daniela.torres@gmail.com", "0991112233", "dani_torres",
                    "daniela.torres", True, "High School", "F", ["Cooking", "Swimming"],
                    date(2006, 11, 30), "Math classmate"),
            Contact(4, "Carlos Andrade", "carlos.andrade@hotmail.com", "0974445566", "", "",
                    False, "Gym", "M", ["Running", "Play Basketball"], date(1999, 7, 14),
                    "Met at the gym"),
            Contact(5, "Lucia Mendoza", "lucia.mendoza@outlook.com", "0963332211", "lucia.m",
                    "lucia.mendoza", True, "Family", "F", ["Cooking", "Reading", "Watch movies"],
                    date(1985, 1, 20), "Aunt"),
            Contact(6, "Jorge Salazar", "jorge.salazar@empresa.com", "0958887766", "jorge_sal", "",
                    False, "Job", "M", ["Play soccer"], date(1992, 9, 9), "Coworker"),
        ]
