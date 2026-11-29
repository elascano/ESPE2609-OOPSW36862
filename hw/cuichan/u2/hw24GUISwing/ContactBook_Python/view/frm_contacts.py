import os
import re
import sys
from collections.abc import Callable
from datetime import date, datetime
import tkinter as tk
from tkinter import messagebox, ttk

sys.path.append(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

from model.contact import Contact


class FrmContacts(tk.Toplevel):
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
    MIN_DATE = date(1970, 1, 1)

    def __init__(self, master: tk.Misc | None = None, on_cancel: Callable[[], None] | None = None) -> None:
        super().__init__(master)
        self.on_cancel = on_cancel
        self.title("Contacts Book")
        self.geometry("620x560")
        self.resizable(False, False)
        self._build_ui()

    def _entry(self, label: str, lx: int, ex: int, y: int, width: int = 16) -> tk.Entry:
        tk.Label(self, text=label).place(x=lx, y=y)
        entry = tk.Entry(self, width=width)
        entry.place(x=ex, y=y)
        return entry

    def _combo(self, label: str, values: list[str], lx: int, cx: int, y: int, width: int) -> ttk.Combobox:
        tk.Label(self, text=label).place(x=lx, y=y)
        cmb = ttk.Combobox(self, values=values, state="readonly", width=width)
        cmb.current(0)
        cmb.place(x=cx, y=y)
        return cmb

    def _build_ui(self) -> None:
        tk.Label(self, text="ADD CONTACT").place(x=275, y=25)
        self.txt_id = self._entry("id:", 132, 155, 80)
        self.txt_full_name = self._entry("Full Name:", 88, 155, 115)
        self.txt_email = self._entry("Email:", 112, 155, 150)
        self.txt_cell_phone_number = self._entry("Cell Phone Number:", 35, 155, 185)
        self.txt_instagram = self._entry("Instagram:", 88, 155, 220)
        self.txt_facebook = self._entry("Facebook:", 91, 155, 255)

        tk.Label(self, text="Know:").place(x=112, y=290)
        self.is_known_var = tk.BooleanVar()
        tk.Checkbutton(self, text="Yes", variable=self.is_known_var).place(x=150, y=288)

        self.cmb_type = self._combo("Type:", self.TYPES, 330, 375, 75, 14)
        self.cmb_gender = self._combo("Gender:", self.GENDERS, 318, 375, 110, 6)

        tk.Label(self, text="Hobbies:").place(x=313, y=145)
        self.list_hobbies = tk.Listbox(self, selectmode=tk.MULTIPLE, height=7, width=18, exportselection=False)
        for hobby in self.HOBBIES:
            self.list_hobbies.insert(tk.END, hobby)
        self.list_hobbies.place(x=375, y=145)

        self.txt_birth_date = self._entry("Birth Date (YYYY-MM-DD):", 235, 375, 300, 21)
        tk.Label(self, text="Comments:").place(x=300, y=340)
        self.txt_comments = tk.Text(self, width=18, height=5)
        self.txt_comments.place(x=375, y=340)

        tk.Button(self, text="Save", width=8, command=self._save).place(x=190, y=470)
        tk.Button(self, text="Cancel", width=8, command=self._handle_cancel).place(x=280, y=470)
        tk.Button(self, text="System", width=8, command=self._open_system).place(x=370, y=470)

        self._bind_input_filters()

    def _bind_input_filters(self) -> None:
        vcmd = (self.register(str.isdigit), "%S")
        self.txt_id.config(validate="key", validatecommand=vcmd)
        self.txt_cell_phone_number.config(validate="key", validatecommand=vcmd)

    def _handle_cancel(self) -> None:
        if self.on_cancel:
            self.on_cancel()
        else:
            self._reset_form()

    def _reset_form(self) -> None:
        entries = [
            self.txt_id,
            self.txt_full_name,
            self.txt_email,
            self.txt_cell_phone_number,
            self.txt_instagram,
            self.txt_facebook,
            self.txt_birth_date,
        ]
        for entry in entries:
            entry.delete(0, tk.END)
        self.txt_comments.delete("1.0", tk.END)
        self.is_known_var.set(False)
        self.cmb_type.current(0)
        self.cmb_gender.current(0)
        self.list_hobbies.selection_clear(0, tk.END)

    def _validate(self) -> str | None:
        full_name = re.sub(r"\s+", " ", self.txt_full_name.get().strip())
        today = date.today()

        rules = [
            (r"^[1-9]\d*$", self.txt_id.get().strip(), "ID must be a positive integer."),
            (r"^(?! )[A-Za-zÁÉÍÓÚáéíóúÑñ\s]{2,60}$", full_name, "Full Name must contain only letters (2 to 60 chars)."),
            (r"^[^\s@]+@[^\s@]+\.[^\s@]{2,}$", self.txt_email.get().strip(), "Invalid email format."),
            (r"^\d{7,15}$", self.txt_cell_phone_number.get().strip(), "Phone must have 7 to 15 digits."),
            (r"^(@?[A-Za-z0-9._]{1,30})?$", self.txt_instagram.get().strip(), "Invalid Instagram username."),
            (r"^([A-Za-z0-9.\s]{2,50})?$", self.txt_facebook.get().strip(), "Invalid Facebook name."),
        ]

        for pattern, value, msg in rules:
            if not re.fullmatch(pattern, value):
                return msg

        raw_date = self.txt_birth_date.get().strip()
        try:
            parsed_date = datetime.strptime(raw_date, "%Y-%m-%d").date()
            if parsed_date < self.MIN_DATE or parsed_date > today:
                return f"Birth Date must be between {self.MIN_DATE} and {today}."
        except ValueError:
            return "Birth Date must be YYYY-MM-DD."

        return None

    def _save(self) -> None:
        error = self._validate()
        if error:
            messagebox.showerror("Validation Error", error)
            return

        hobbies = [self.list_hobbies.get(i) for i in self.list_hobbies.curselection()]
        contact = Contact(
            int(self.txt_id.get().strip()),
            re.sub(r"\s+", " ", self.txt_full_name.get().strip()),
            self.txt_email.get().strip(),
            self.txt_cell_phone_number.get().strip(),
            self.txt_instagram.get().strip(),
            self.txt_facebook.get().strip(),
            self.is_known_var.get(),
            self.cmb_type.get(),
            self.cmb_gender.get()[0],
            hobbies,
            datetime.strptime(self.txt_birth_date.get().strip(), "%Y-%m-%d").date(),
            self.txt_comments.get("1.0", "end-1c").strip(),
        )
        messagebox.showinfo("Message", str(contact))

    def _open_system(self) -> None:
        from view.frm_contacts_book import FrmContactsBook

        self.withdraw()
        FrmContactsBook(self.master)


if __name__ == "__main__":
    root = tk.Tk()
    root.withdraw()
    FrmContacts(root).mainloop()