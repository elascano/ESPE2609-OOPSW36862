"""Add-contact form with validation.   Author: Nacimba Mateo, Group5, @ESPE"""
import tkinter as tk
from tkinter import messagebox, ttk

from ec.edu.espe.contactsbook.controller.contact_controller import ContactController
from ec.edu.espe.contactsbook.model.contact import Contact
from ec.edu.espe.contactsbook.utils import validator as v

TYPES = ["Friend", "Gym", "High School", "Family", "Work"]
GENDERS = ["F", "M"]
HOBBIES = ["Play the Guitar", "Watch movies", "Play soccer", "Reading", "Swimming"]


class FrmContacts(tk.Toplevel):
    def __init__(self, parent, controller: ContactController, on_close=None):
        super().__init__(parent)
        self.controller = controller
        self.on_close = on_close
        self.title("Add Contact")
        self.resizable(False, False)
        self.protocol("WM_DELETE_WINDOW", self.close)

        self.entries: dict[str, ttk.Entry] = {}
        self.error_labels: dict[str, ttk.Label] = {}
        self._build_ui()
        self._center()
        self.entries["id"].focus_set()

    # ------------------------------------------------------------------ UI
    def _build_ui(self) -> None:
        ttk.Label(self, text="ADD CONTACT", font=("TkDefaultFont", 16, "bold")).pack(pady=(14, 6))

        body = ttk.Frame(self, padding=(16, 4))
        body.pack(fill="both", expand=True)
        left = ttk.Frame(body)
        right = ttk.Frame(body)
        left.grid(row=0, column=0, sticky="n", padx=(0, 24))
        right.grid(row=0, column=1, sticky="n")

        # Text fields: (key, label, live-typing rule, width)
        fields = [
            ("id", "Id:", v.InputRules.ID, 12),
            ("full_name", "Full Name:", v.InputRules.FULL_NAME, 30),
            ("email", "Email:", v.InputRules.EMAIL, 30),
            ("cell_phone", "Cell Phone Number:", v.InputRules.CELL_PHONE, 14),
            ("instagram", "Instagram:", v.InputRules.INSTAGRAM, 24),
            ("facebook", "Facebook:", v.InputRules.FACEBOOK, 24),
            ("birth_date", "Birth Date (dd/MM/yyyy):", v.InputRules.BIRTH_DATE, 14),
        ]
        for row, (key, label, rule, width) in enumerate(fields):
            ttk.Label(left, text=label).grid(row=row * 2, column=0, sticky="w", pady=(6, 0))
            # validate="key": the character is rejected if the new text breaks the rule
            vcmd = (self.register(lambda proposed, r=rule: r(proposed)), "%P")
            entry = ttk.Entry(left, width=width, validate="key", validatecommand=vcmd)
            entry.grid(row=row * 2, column=1, sticky="w", padx=(8, 0), pady=(6, 0))
            entry.bind("<KeyRelease>", lambda e, k=key: self._on_edit(k, e))
            self.entries[key] = entry
            err = ttk.Label(left, text="", foreground="#c62828", font=("TkDefaultFont", 8))
            err.grid(row=row * 2 + 1, column=1, sticky="w", padx=(8, 0))
            self.error_labels[key] = err

        # Right side
        self.var_known = tk.BooleanVar(value=False)
        ttk.Label(right, text="Known:").grid(row=0, column=0, sticky="w", pady=6)
        ttk.Checkbutton(right, text="Yes", variable=self.var_known).grid(row=0, column=1, sticky="w", padx=8)

        ttk.Label(right, text="Type:").grid(row=1, column=0, sticky="w", pady=6)
        self.cmb_type = ttk.Combobox(right, values=TYPES, state="readonly", width=16)
        self.cmb_type.current(0)
        self.cmb_type.grid(row=1, column=1, sticky="w", padx=8)

        ttk.Label(right, text="Gender:").grid(row=2, column=0, sticky="w", pady=6)
        self.cmb_gender = ttk.Combobox(right, values=GENDERS, state="readonly", width=6)
        self.cmb_gender.current(0)
        self.cmb_gender.grid(row=2, column=1, sticky="w", padx=8)

        ttk.Label(right, text="Hobbies:").grid(row=3, column=0, sticky="nw", pady=6)
        self.lst_hobbies = tk.Listbox(right, selectmode=tk.MULTIPLE, height=5, width=18, exportselection=False)
        for h in HOBBIES:
            self.lst_hobbies.insert(tk.END, h)
        self.lst_hobbies.grid(row=3, column=1, sticky="w", padx=8, pady=6)

        ttk.Label(right, text="Comments:").grid(row=4, column=0, sticky="nw", pady=6)
        self.txa_comments = tk.Text(right, width=24, height=5, wrap="word")
        self.txa_comments.grid(row=4, column=1, sticky="w", padx=8, pady=6)
        self.txa_comments.bind("<KeyRelease>", self._limit_comments)
        self.txa_comments.bind("<<Paste>>", lambda e: self.after_idle(self._limit_comments))

        # Buttons
        buttons = ttk.Frame(self, padding=(16, 10))
        buttons.pack(fill="x")
        ttk.Button(buttons, text="Cancel", command=self.close).pack(side="right")
        ttk.Button(buttons, text="Save", command=self.save).pack(side="right", padx=10)

        style = ttk.Style(self)
        style.configure("Invalid.TEntry", fieldbackground="#fdecea", bordercolor="#c62828")

    def _center(self) -> None:
        self.update_idletasks()
        w, h = self.winfo_reqwidth(), self.winfo_reqheight()
        x = (self.winfo_screenwidth() - w) // 2
        y = (self.winfo_screenheight() - h) // 3
        self.geometry(f"+{x}+{y}")

    # ------------------------------------------------------------ helpers
    def _on_edit(self, key: str, event) -> None:
        if event.keysym in ("Tab", "ISO_Left_Tab", "Shift_L", "Shift_R", "Control_L", "Control_R",
                            "Left", "Right", "Home", "End", "Return"):
            return                                   # navigation keys do not edit the text
        entry = event.widget
        text = entry.get()
        # birth date: add "/" automatically after day and month
        if (key == "birth_date" and event.char and event.char.isdigit()
                and entry.index(tk.INSERT) == len(text) and len(text) in (2, 5)):
            entry.insert(tk.END, "/")
        # the field is being fixed: remove the red mark
        self._mark(key, None)

    def _limit_comments(self, _event=None) -> None:
        text = self.txa_comments.get("1.0", "end-1c")
        if len(text) > 200:
            self.txa_comments.delete("1.0+200c", "end")

    def _mark(self, key: str, error) -> None:
        entry = self.entries[key]
        entry.configure(style="Invalid.TEntry" if error else "TEntry")
        self.error_labels[key].configure(text=error or "")

    def _clear_form(self) -> None:
        for key, entry in self.entries.items():
            entry.delete(0, tk.END)
            self._mark(key, None)
        self.var_known.set(False)
        self.cmb_type.current(0)
        self.cmb_gender.current(0)
        self.lst_hobbies.selection_clear(0, tk.END)
        self.txa_comments.delete("1.0", tk.END)
        self.entries["id"].focus_set()

    # ---------------------------------------------------------------- save
    def save(self) -> None:
        text = {k: e.get() for k, e in self.entries.items()}
        errors = {
            "id": v.validate_id(text["id"]),
            "full_name": v.validate_full_name(text["full_name"]),
            "email": v.validate_email(text["email"]),
            "cell_phone": v.validate_cell_phone(text["cell_phone"]),
            "instagram": v.validate_instagram(text["instagram"]),
            "facebook": v.validate_facebook(text["facebook"]),
            "birth_date": v.validate_birth_date(text["birth_date"]),
        }
        comments_error = v.validate_comments(self.txa_comments.get("1.0", "end-1c"))

        first_invalid = None
        messages = []
        for key, error in errors.items():
            self._mark(key, error)
            if error:
                messages.append("- " + error)
                first_invalid = first_invalid or self.entries[key]
        if comments_error:
            messages.append("- " + comments_error)

        if messages:
            messagebox.showwarning("Invalid data", "Please fix the following:\n\n" + "\n".join(messages), parent=self)
            if first_invalid is not None:
                first_invalid.focus_set()
            return

        contact_id = int(text["id"].strip())
        if self.controller.exists_id(contact_id):
            self._mark("id", "Id already exists.")
            messagebox.showwarning("Invalid data", f"Id: a contact with id {contact_id} already exists.", parent=self)
            self.entries["id"].focus_set()
            return

        contact = Contact(
            id=contact_id,
            full_name=text["full_name"].strip(),
            email=text["email"].strip().lower(),
            cell_phone_number=text["cell_phone"].strip(),
            instagram=text["instagram"].strip(),
            facebook=text["facebook"].strip(),
            is_known=self.var_known.get(),
            type=self.cmb_type.get(),
            gender=self.cmb_gender.get()[0],
            hobbies=[self.lst_hobbies.get(i) for i in self.lst_hobbies.curselection()],
            birth_date=v.parse_birth_date(text["birth_date"]),   # the date typed by the user
            comments=self.txa_comments.get("1.0", "end-1c").strip(),
        )
        self.controller.add(contact)
        messagebox.showinfo("Contact saved", str(contact), parent=self)
        self._clear_form()

    def close(self) -> None:
        self.destroy()
        if self.on_close:
            self.on_close()
