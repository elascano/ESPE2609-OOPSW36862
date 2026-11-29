import os
import re
import sys

sys.path.append(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

from datetime import datetime
import tkinter as tk
from tkinter import messagebox, ttk
from model.contact import Contact


class FrmContacts(tk.Tk):
    TYPES = ["Friend", "Family", "Job Mate", "Team Mate", "High School"]
    GENDERS = ["M", "F"]
    HOBBIES = [
        "Play the guitar",
        "Watch movies",
        "Play soccer",
        "Play Basketball",
        "Reading",
        "Cooking",
        "Swiming",
    ]

    def __init__(self) -> None:
        super().__init__()
        self.title("Contacts Book")
        self.geometry("620x610")
        self.resizable(False, False)
        self._build_ui()

    def _build_ui(self) -> None:
        tk.Label(self, text="ADD CONTACT").place(x=275, y=25)

        tk.Label(self, text="id:").place(x=132, y=80)
        self.txt_id = tk.Entry(self, width=16)
        self.txt_id.place(x=155, y=80)

        tk.Label(self, text="Full Name:").place(x=88, y=115)
        self.txt_full_name = tk.Entry(self, width=16)
        self.txt_full_name.place(x=155, y=115)

        tk.Label(self, text="Email:").place(x=112, y=150)
        self.txt_email = tk.Entry(self, width=16)
        self.txt_email.place(x=155, y=150)

        tk.Label(self, text="Cell Phone Number:").place(x=35, y=185)
        self.txt_cell_phone_number = tk.Entry(self, width=16)
        self.txt_cell_phone_number.place(x=155, y=185)

        tk.Label(self, text="Instagram:").place(x=88, y=220)
        self.txt_instagram = tk.Entry(self, width=16)
        self.txt_instagram.place(x=155, y=220)

        tk.Label(self, text="Facebook:").place(x=91, y=255)
        self.txt_facebook = tk.Entry(self, width=16)
        self.txt_facebook.place(x=155, y=255)

        tk.Label(self, text="Know:").place(x=112, y=290)
        self.is_known_var = tk.BooleanVar()
        self.chk_is_known = tk.Checkbutton(self, text="Yes", variable=self.is_known_var)
        self.chk_is_known.place(x=150, y=288)

        tk.Label(self, text="Type:").place(x=330, y=75)
        self.cmb_type = ttk.Combobox(self, values=self.TYPES, state="readonly", width=14)
        self.cmb_type.current(0)
        self.cmb_type.place(x=375, y=75)

        tk.Label(self, text="Gender:").place(x=318, y=110)
        self.cmb_gender = ttk.Combobox(self, values=self.GENDERS, state="readonly", width=6)
        self.cmb_gender.current(0)
        self.cmb_gender.place(x=375, y=110)

        tk.Label(self, text="Hobbies:").place(x=313, y=145)
        hobbies_frame = tk.Frame(self)
        hobbies_frame.place(x=375, y=145)
        hobbies_scroll = tk.Scrollbar(hobbies_frame, orient=tk.VERTICAL)
        self.list_hobbies = tk.Listbox(
            hobbies_frame,
            selectmode=tk.MULTIPLE,
            height=8,
            width=18,
            exportselection=False,
            yscrollcommand=hobbies_scroll.set,
        )
        hobbies_scroll.config(command=self.list_hobbies.yview)
        for hobby in self.HOBBIES:
            self.list_hobbies.insert(tk.END, hobby)
        self.list_hobbies.pack(side=tk.LEFT)
        hobbies_scroll.pack(side=tk.RIGHT, fill=tk.Y)

        tk.Label(self, text="Birth Date (YYYY-MM-DD):").place(x=235, y=300)
        self.txt_birth_date = tk.Entry(self, width=21)
        self.txt_birth_date.place(x=375, y=300)

        tk.Label(self, text="Comments:").place(x=300, y=340)
        comments_frame = tk.Frame(self)
        comments_frame.place(x=375, y=340)
        comments_scroll = tk.Scrollbar(comments_frame, orient=tk.VERTICAL)
        self.txt_comments = tk.Text(
            comments_frame,
            width=16,
            height=5,
            yscrollcommand=comments_scroll.set,
        )
        comments_scroll.config(command=self.txt_comments.yview)
        self.txt_comments.pack(side=tk.LEFT)
        comments_scroll.pack(side=tk.RIGHT, fill=tk.Y)

        self.btn_save = tk.Button(self, text="Save", width=8, command=self._btn_save_action_performed)
        self.btn_save.place(x=235, y=490)

        self.btn_cancel = tk.Button(self, text="Cancel", width=8, command=self.destroy)
        self.btn_cancel.place(x=325, y=490)

    def _validate_fields(self) -> str | None:
        raw_id = self.txt_id.get().strip()
        if not raw_id.isdigit() or int(raw_id) <= 0:
            return "ID must be a positive integer."

        full_name = self.txt_full_name.get().strip()
        if not full_name or not re.fullmatch(r"[A-Za-zÁÉÍÓÚáéíóúÑñ\s]{2,60}", full_name):
            return "Full Name must contain only letters and spaces (2 to 60 characters)."

        email = self.txt_email.get().strip()
        if not re.fullmatch(r"[^@\s]+@[^@\s]+\.[^@\s]+", email):
            return "Email format is invalid (example: user@domain.com)."

        phone = self.txt_cell_phone_number.get().strip()
        if not re.fullmatch(r"\d{7,15}", phone):
            return "Cell Phone Number must contain only digits (7 to 15 numbers)."

        instagram = self.txt_instagram.get().strip()
        if instagram and not re.fullmatch(r"@?[A-Za-z0-9._]{1,30}", instagram):
            return "Instagram username contains invalid characters."

        facebook = self.txt_facebook.get().strip()
        if facebook and not re.fullmatch(r"[A-Za-z0-9.\s]{2,50}", facebook):
            return "Facebook name contains invalid characters."

        raw_birth_date = self.txt_birth_date.get().strip()
        try:
            parsed_date = datetime.strptime(raw_birth_date, "%Y-%m-%d").date()
            if parsed_date > datetime.now().date():
                return "Birth Date cannot be in the future."
        except ValueError:
            return "Birth Date must follow YYYY-MM-DD format (example: 2002-05-14)."

        return None

    def _btn_save_action_performed(self) -> None:
        error = self._validate_fields()
        if error:
            messagebox.showerror("Validation Error", error)
            return

        id_value = int(self.txt_id.get().strip())
        full_name = self.txt_full_name.get().strip()
        email = self.txt_email.get().strip()
        cell_phone_number = self.txt_cell_phone_number.get().strip()
        instagram = self.txt_instagram.get().strip()
        facebook = self.txt_facebook.get().strip()
        is_known = self.is_known_var.get()
        contact_type = self.cmb_type.get()
        gender = self.cmb_gender.get()[0]
        hobbies = [self.list_hobbies.get(i) for i in self.list_hobbies.curselection()]
        birth_date = datetime.strptime(self.txt_birth_date.get().strip(), "%Y-%m-%d").date()
        comments = self.txt_comments.get("1.0", "end-1c").strip()

        contact = Contact(
            id_value,
            full_name,
            email,
            cell_phone_number,
            instagram,
            facebook,
            is_known,
            contact_type,
            gender,
            hobbies,
            birth_date,
            comments,
        )

        messagebox.showinfo("Message", str(contact))


if __name__ == "__main__":
    FrmContacts().mainloop()