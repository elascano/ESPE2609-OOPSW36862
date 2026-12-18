# @author Paucar Matias, ByteWorks, @ESPE
from dataclasses import dataclass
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
    hobbies: list[str]
    birth_date: date
    comments: str

    def __str__(self):
        return (
            f"id={self.id}\nfullName={self.full_name}\nemail={self.email}"
            f"\ncellPhoneNumber={self.cell_phone_number}\ninstagram={self.instagram}"
            f"\nfacebook={self.facebook}\nisKnown={self.is_known}\ntype={self.type}"
            f"\ngender={self.gender}\nhobbies={', '.join(self.hobbies)}"
            f"\nbirthDate={self.birth_date:%d/%m/%Y}\ncomments={self.comments}"
        )
