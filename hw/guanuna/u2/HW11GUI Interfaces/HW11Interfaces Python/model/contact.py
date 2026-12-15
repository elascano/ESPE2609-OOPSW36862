class Contact:
    def __init__(self, id_contact, full_name, email, cell_phone, instagram, facebook, is_known, type_contact, gender, hobbies, birth_date, comments):
        self.id = id_contact
        self.full_name = full_name
        self.email = email
        self.cell_phone = cell_phone
        self.instagram = instagram
        self.facebook = facebook
        self.is_known = is_known
        self.type = type_contact
        self.gender = gender
        self.hobbies = hobbies
        self.birth_date = birth_date
        self.comments = comments

    def __str__(self):
        fecha = self.birth_date.strftime('%d/%m/%Y') if self.birth_date else "N/A"
        return (f"Contact Details:\n"
                f" - ID: {self.id}\n"
                f" - Full Name: {self.full_name}\n"
                f" - Email: {self.email}\n"
                f" - Cell Phone: {self.cell_phone}\n"
                f" - Instagram: {self.instagram}\n"
                f" - Facebook: {self.facebook}\n"
                f" - Known: {'Yes' if self.is_known else 'No'}\n"
                f" - Type: {self.type}\n"
                f" - Gender: {self.gender}\n"
                f" - Hobbies: {', '.join(self.hobbies)}\n"
                f" - Birth Date: {fecha}\n"
                f" - Comments: {self.comments}")