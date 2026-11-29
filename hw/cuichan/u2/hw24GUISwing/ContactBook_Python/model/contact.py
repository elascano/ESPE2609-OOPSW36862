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
    gender: str
    hobbies: list[str] = field(default_factory=list)
    birth_date: date = field(default_factory=date.today)
    comments: str = ""

    def __str__(self) -> str:
        return (
            f"\n id={self.id}\n fullName={self.full_name}"
            f"\n email={self.email}\n cellPhoneNumber={self.cell_phone_number}"
            f"\n instagram={self.instagram},\n facebook={self.facebook}"
            f"\n isKnown={self.is_known}\n type={self.type}"
            f"\n gender={self.gender}\n hobbies={self.hobbies}"
            f"\n birthDate={self.birth_date} comments={self.comments}"
        )