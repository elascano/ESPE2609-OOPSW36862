from datetime import date
from typing import List, Optional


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
        birth_date: Optional[date],
        comments: str,
    ):
        self.id = id
        self.full_name = full_name
        self.email = email
        self.cell_phone_number = cell_phone_number
        self.instagram = instagram
        self.facebook = facebook
        self.is_known = is_known
        self.type = type          # Friend / Family / Job Mate / Team Mate / High School / Gym
        self.gender = gender      # Male / Female
        self.hobbies = hobbies
        self.birth_date = birth_date
        self.comments = comments

    def __str__(self) -> str:
        return (
            f"id={self.id}\n"
            f" fullName={self.full_name}\n"
            f" email={self.email}\n"
            f" cellPhoneNumber={self.cell_phone_number}\n"
            f" instagram={self.instagram}\n"
            f" facebook={self.facebook}\n"
            f" isKnown={self.is_known}\n"
            f" type={self.type}\n"
            f" gender={self.gender}\n"
            f" hobbies={self.hobbies}\n"
            f" birthDate={self.birth_date}\n"
            f" comments={self.comments}}}"
        )
