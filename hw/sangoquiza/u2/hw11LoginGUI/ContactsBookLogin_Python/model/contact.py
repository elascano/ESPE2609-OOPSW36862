from datetime import date
from typing import List


class Contact:
    def __init__(
        self,
        id: int,
        full_name: str,
        email: str,
        cell_phone_number: str,
        instagram: str,
        facebook: str,
        is_known: bool,
        type: str,
        gender: str,
        hobbies: List[str],
        birth_date: date,
        comments: str,
    ):
        self.id = id
        self.full_name = full_name
        self.email = email
        self.cell_phone_number = cell_phone_number
        self.instagram = instagram
        self.facebook = facebook
        self.is_known = is_known
        self.type = type          # Friend / Gym / High School / Job
        self.gender = gender[0] if gender else ""  # 'M' o 'F'
        self.hobbies = hobbies
        self.birth_date = birth_date
        self.comments = comments

    def __str__(self) -> str:
        birth_str = self.birth_date.strftime("%d/%m/%Y") if self.birth_date else ""
        return (
            f"id={self.id}\n"
            f" fullName={self.full_name}\n"
            f"  email={self.email}\n"
            f"  cellPhoneNumber={self.cell_phone_number}\n"
            f"  instagram={self.instagram}\n"
            f"  facebook={self.facebook}\n"
            f"  isKnown={self.is_known}\n"
            f"  type={self.type}\n"
            f"  gender={self.gender}\n"
            f"  hobbies={self.hobbies}\n"
            f"  birthDate={birth_str}\n"
            f"  comments={self.comments}"
        )
