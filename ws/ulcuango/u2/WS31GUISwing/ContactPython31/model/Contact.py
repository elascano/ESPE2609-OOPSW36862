class Contacts:
    def __init__(
        self,
        id: int,
        fullName: str,
        email: str,
        cellPhoneNumber: str,
        instagram: str,
        facebook: str,
        isKnown: bool,
        type: str,
        gender: str,
        hobbies: list[str],
        birthDate: str,
        comments: str,
    ):
        self.id = id
        self.fullName = fullName
        self.email = email
        self.cellPhoneNumber = cellPhoneNumber
        self.instagram = instagram
        self.facebook = facebook
        self.isKnown = isKnown
        self.type = type
        self.gender = gender
        self.hobbies = hobbies
        self.birthDate = birthDate
        self.comments = comments

    def __str__(self) -> str:
        return (
            f"ID: {self.id}\n"
            f"Full Name: {self.fullName}\n"
            f"E-mail: {self.email}\n"
            f"Cell Phone: {self.cellPhoneNumber}\n"
            f"Instagram: {self.instagram}\n"
            f"Facebook: {self.facebook}\n"
            f"Known: {'Yes' if self.isKnown else 'No'}\n"
            f"Type: {self.type}\n"
            f"Gender: {self.gender}\n"
            f"Hobbies: {', '.join(self.hobbies) if self.hobbies else 'None'}\n"
            f"Birth Date: {self.birthDate}\n"
            f"Comments: {self.comments}"
        )