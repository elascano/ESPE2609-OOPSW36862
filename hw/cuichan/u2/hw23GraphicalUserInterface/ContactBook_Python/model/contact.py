from dataclasses import dataclass, field
from datetime import date


@dataclass
class Contact:
    """
    @author Leslye Cuichan, Byte & Fabric Devs, @ESPE
    """

    id: int
    full_name: str
    email: str
    cell_phone_number: str
    instagram: str
    facebook: str
    is_known: bool
    contact_type: str  # family / highschool / Job / Team / Gym / Friend
    gender: str        # M / F
    birth_date: date
    hobbies: list[str] = field(default_factory=list)
    comments: str = ""

    def __post_init__(self) -> None:
       self.gender = self.gender[0].upper() if self.gender else ""

    def __str__(self) -> str:
        return (
            f"id={self.id}\n"
            f"fullName={self.full_name}\n"
            f"email={self.email}\n"
            f"cellPhoneNumber={self.cell_phone_number}\n"
            f"instagram={self.instagram}\n"
            f"facebook={self.facebook}\n"
            f"isKnown={self.is_known}\n"
            f"type={self.contact_type}\n"
            f"gender={self.gender}\n"
            f"hobbies={self.hobbies}\n"
            f"birthDate={self.birth_date}\n"
            f"comments={self.comments}"
        )