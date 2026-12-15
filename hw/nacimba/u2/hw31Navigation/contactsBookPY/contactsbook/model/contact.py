"""Contact model."""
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
    type: str          # Family / High School / Job / Team mate / Gym / Friend
    gender: str        # 'M' (male) / 'F' (female)
    hobbies: list = field(default_factory=list)
    birth_date: date = None
    comments: str = ""

    @property
    def gender_name(self) -> str:
        return "Male" if self.gender == "M" else "Female"

    def __str__(self) -> str:
        return (f"id={self.id}\n fullName={self.full_name}\n  email={self.email}\n"
                f"  cellPhoneNumber={self.cell_phone_number}\n  instagram={self.instagram}\n"
                f"  facebook={self.facebook}\n  isKnown={self.is_known}\n  type={self.type}\n"
                f"  gender={self.gender}\n  hobbies={self.hobbies}\n"
                f"  birthDate={self.birth_date:%d/%m/%Y}\n  comments={self.comments}")
