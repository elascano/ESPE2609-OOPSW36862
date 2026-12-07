# @author Andrés Pachacama, ByteWorks, @ESPE
from datetime import date

from utils.contact_validator import ContactValidator


class Contact:

    def __init__(self, id: int, full_name: str, email: str, cell_phone_number: str,
                 instagram: str, facebook: str, is_know: bool, type: str, gender: str,
                 hobbies: list[str], birth_day: date, comments: str):
        self._id = id
        self._full_name = full_name
        self._email = email
        self._cell_phone_number = cell_phone_number
        self._instagram = instagram
        self._facebook = facebook
        self._is_know = is_know
        self._type = type
        self._gender = gender
        self._hobbies = hobbies
        self._birth_day = birth_day
        self._comments = comments

    def __str__(self) -> str:
        return ("id=" + str(self.id) + ",\n fullName=" + self.full_name
                + ",\n email=" + self.email + ",\n cellPhoneNumber=" + self.cell_phone_number
                + ",\n instagram=" + self.instagram + ", facebook=" + self.facebook
                + ",\n isKnow=" + str(self.is_know).lower() + ",\n type=" + self.type
                + ",\n gender=" + self.gender + ",\n hobbies=[" + ", ".join(self.hobbies) + "]"
                + ",\n birthDay=" + ContactValidator.format_date(self.birth_day)
                + ",\n age=" + str(self.age) + ",\n comments=" + self.comments)

    @property
    def age(self) -> int:
        return ContactValidator.calculate_age(self._birth_day)

    @property
    def id(self) -> int:
        return self._id

    @id.setter
    def id(self, id: int):
        self._id = id

    @property
    def full_name(self) -> str:
        return self._full_name

    @full_name.setter
    def full_name(self, full_name: str):
        self._full_name = full_name

    @property
    def email(self) -> str:
        return self._email

    @email.setter
    def email(self, email: str):
        self._email = email

    @property
    def cell_phone_number(self) -> str:
        return self._cell_phone_number

    @cell_phone_number.setter
    def cell_phone_number(self, cell_phone_number: str):
        self._cell_phone_number = cell_phone_number

    @property
    def instagram(self) -> str:
        return self._instagram

    @instagram.setter
    def instagram(self, instagram: str):
        self._instagram = instagram

    @property
    def facebook(self) -> str:
        return self._facebook

    @facebook.setter
    def facebook(self, facebook: str):
        self._facebook = facebook

    @property
    def is_know(self) -> bool:
        return self._is_know

    @is_know.setter
    def is_know(self, is_know: bool):
        self._is_know = is_know

    @property
    def type(self) -> str:
        return self._type

    @type.setter
    def type(self, type: str):
        self._type = type

    @property
    def gender(self) -> str:
        return self._gender

    @gender.setter
    def gender(self, gender: str):
        self._gender = gender

    @property
    def hobbies(self) -> list[str]:
        return self._hobbies

    @hobbies.setter
    def hobbies(self, hobbies: list[str]):
        self._hobbies = hobbies

    @property
    def birth_day(self) -> date:
        return self._birth_day

    @birth_day.setter
    def birth_day(self, birth_day: date):
        self._birth_day = birth_day

    @property
    def comments(self) -> str:
        return self._comments

    @comments.setter
    def comments(self, comments: str):
        self._comments = comments
