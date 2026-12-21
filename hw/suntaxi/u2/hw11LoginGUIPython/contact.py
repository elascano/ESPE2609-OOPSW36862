# @author Javi
class Contact:
    def __init__(self, id, full_name, email, cell_phone_number, instagram, facebook,
                 is_known, contact_type, gender, hobbies, birth_date, comments):
        self.id = id
        self.full_name = full_name
        self.email = email
        self.cell_phone_number = cell_phone_number
        self.instagram = instagram
        self.facebook = facebook
        self.is_known = is_known
        self.type = contact_type
        self.gender = gender
        self.hobbies = hobbies
        self.birth_date = birth_date
        self.comments = comments

    def __str__(self):
        return "\n".join([
            f"id={self.id}",
            f"fullName={self.full_name}",
            f"email={self.email}",
            f"cellPhoneNumber={self.cell_phone_number}",
            f"instagram={self.instagram}",
            f"facebook={self.facebook}",
            f"isKnown={str(self.is_known).lower()}",
            f"type={self.type}",
            f"gender={self.gender}",
            f"hobbies=[{', '.join(self.hobbies)}]",
            f"birthDate={self.birth_date}",
            f"comments={self.comments}"
        ])
