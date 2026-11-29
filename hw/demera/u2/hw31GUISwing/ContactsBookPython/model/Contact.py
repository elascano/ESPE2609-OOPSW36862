class Contact:
    def __init__(self, contact_id, full_name, email, cell_phone_number, instagram, facebook,
                 is_known, contact_type, gender, hobbies, birth_date, comments):
        self.contact_id=contact_id; self.full_name=full_name; self.email=email
        self.cell_phone_number=cell_phone_number; self.instagram=instagram; self.facebook=facebook
        self.is_known=is_known; self.contact_type=contact_type; self.gender=gender
        self.hobbies=hobbies; self.birth_date=birth_date; self.comments=comments

    def to_dict(self):
        return self.__dict__.copy()
