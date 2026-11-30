"""Contact model. Author: Nacimba Mateo, Group5, @ESPE"""
from dataclasses import dataclass, field
from datetime import date


@dataclass
class Contact:
    id: int
    full_name: str
    email: str
    cell_phone_number: str
    instagram: str
    facebook: str
    is_known: bool
    type: str
    gender: str                      # one letter: "F" or "M"
    hobbies: list[str] = field(default_factory=list)
    birth_date: date = None
    comments: str = ""

    def __str__(self) -> str:
        birth = self.birth_date.strftime("%d/%m/%Y") if self.birth_date else ""
        return (
            f"id={self.id}\n fullName={self.full_name}"
            f"\n email={self.email}\n cellPhoneNumber={self.cell_phone_number}"
            f"\n instagram={self.instagram}\n facebook={self.facebook}"
            f"\nisKnown={self.is_known}\n type={self.type}\n gender={self.gender}"
            f"\n hobbies={self.hobbies}\n birthDate={birth}\n comments={self.comments}"
        )
