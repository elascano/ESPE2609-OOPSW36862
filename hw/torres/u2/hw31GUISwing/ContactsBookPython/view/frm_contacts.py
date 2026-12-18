# @author Paucar Matias, ByteWorks, @ESPE
import tkinter as tk
from tkinter import messagebox, ttk

from model.contact import Contact
from utils import input_validator as validator

TYPES = ["Friend", "Gym", "High School", "Job"]
GENDERS = ["Male", "Female"]
HOBBIES = ["Play the guitar", "Watch movies", "Play soccer", "Play Basketball",
           "Reading", "Cooking", "Running", "Swimming"]
TEXT_FIELDS = {
    "id": "id:",
    "full_name": "Full Name:",
    "email": "Email:",
    "cell_phone_number": "Cell Phone Number:",
    "instagram": "Instagram:",
    "facebook": "Facebook:",
    "birth_date": "Birth Date (dd/MM/yyyy):",
}
INVALID_FIELD_COLOR = "#ffcdcd"


class FrmContacts(tk.Toplevel):
    def __init__(self, contacts_book):
        super().__init__(contacts_book)
        self.contacts_book = contacts_book
        self.protocol("WM_DELETE_WINDOW", self.go_to_system)
        self.title("Contacts Book")
        self.resizable(False, False)
        self.entries = {}
        self.create_title()
        self.create_data()
        self.create_buttons()

    def create_title(self):
        tk.Label(self, text="ADD CONTACT", font=("Segoe UI", 16, "bold")).pack(pady=10)

    def create_data(self):
        self.pnl_data = tk.Frame(self, padx=20)
        self.pnl_data.pack()
        check_input = self.register(validator.is_input_allowed)
        for field, label in TEXT_FIELDS.items():
            entry = tk.Entry(self.pnl_data, width=35)
            entry.config(validate="key", validatecommand=(check_input, field, "%P"))
            self.add_row(label, entry)
            self.entries[field] = entry

        self.is_known = tk.BooleanVar(self)
        self.add_row("Known:", tk.Checkbutton(self.pnl_data, text="yes", variable=self.is_known))
        self.cmb_type = ttk.Combobox(self.pnl_data, values=TYPES, state="readonly")
        self.add_row("Type:", self.cmb_type)
        self.cmb_gender = ttk.Combobox(self.pnl_data, values=GENDERS, state="readonly")
        self.add_row("Gender:", self.cmb_gender)
        self.lst_hobbies = tk.Listbox(self.pnl_data, selectmode="multiple", height=5, exportselection=False)
        self.lst_hobbies.insert("end", *HOBBIES)
        self.add_row("Hobbies:", self.lst_hobbies)
        self.txa_comments = tk.Text(self.pnl_data, width=35, height=4)
        self.add_row("Comments:", self.txa_comments)
        self.cmb_type.current(0)
        self.cmb_gender.current(0)

    def add_row(self, label, widget):
        row = self.pnl_data.grid_size()[1]
        tk.Label(self.pnl_data, text=label).grid(row=row, column=0, sticky="ne", padx=5, pady=3)
        widget.grid(row=row, column=1, sticky="w", pady=3)

    def create_buttons(self):
        pnl_buttons = tk.Frame(self)
        pnl_buttons.pack(pady=10)
        tk.Button(pnl_buttons, text="Save", width=10, command=self.save).pack(side="left", padx=5)
        tk.Button(pnl_buttons, text="Cancel", width=10, command=self.clear).pack(side="left", padx=5)
        tk.Button(pnl_buttons, text="System", width=10, command=self.go_to_system).pack(side="left", padx=5)

    def save(self):
        data = {field: entry.get() for field, entry in self.entries.items()}
        invalid_fields = validator.find_invalid_fields(data)
        self.mark_fields(invalid_fields)
        if invalid_fields:
            messages = "\n".join(validator.MESSAGES[field] for field in invalid_fields)
            messagebox.showwarning("Invalid data", "Please correct the following fields:\n" + messages, parent=self)
            return

        contact = Contact(
            id=int(data["id"]),
            full_name=validator.normalize_spaces(data["full_name"]),
            email=data["email"],
            cell_phone_number=data["cell_phone_number"],
            instagram=data["instagram"],
            facebook=data["facebook"],
            is_known=self.is_known.get(),
            type=self.cmb_type.get(),
            gender=self.cmb_gender.get()[0],
            hobbies=[HOBBIES[i] for i in self.lst_hobbies.curselection()],
            birth_date=validator.parse_date(data["birth_date"]),
            comments=self.txa_comments.get("1.0", "end").strip(),
        )
        messagebox.showinfo("Contact", str(contact), parent=self)

    def mark_fields(self, invalid_fields):
        for field, entry in self.entries.items():
            entry.config(bg=INVALID_FIELD_COLOR if field in invalid_fields else "white")
        if invalid_fields:
            self.entries[invalid_fields[0]].focus_set()

    def clear(self):
        for entry in self.entries.values():
            entry.delete(0, "end")
        self.is_known.set(False)
        self.cmb_type.current(0)
        self.cmb_gender.current(0)
        self.lst_hobbies.selection_clear(0, "end")
        self.txa_comments.delete("1.0", "end")
        self.mark_fields([])

    def go_to_system(self):
        self.destroy()
        self.contacts_book.deiconify()
