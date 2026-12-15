"""Add / edit contact. Every field is restricted while typing and validated on focus lost and on Save."""
import tkinter as tk
from datetime import date
from tkinter import ttk

from ..model.contact import Contact
from ..utils import date_utils, validator
from . import ui_utils
from .calendar_picker import pick_date


class ContactsView(tk.Frame):
    def __init__(self, parent, app, editing=None):
        super().__init__(parent)
        self.app = app
        self.controller = app.contacts
        self.editing = editing
        self.rules = []          # (marker widget, check function returning an error or None)
        ui_utils.title_panel(self, "ADD CONTACT" if editing is None else "EDIT CONTACT").pack(fill="x")
        self._build_form()
        self._build_buttons()
        self._define_rules()
        if editing is not None:
            self._load(editing)

    # ---------------------------------------------------------------- layout
    def _row(self, form, row, label, widget, sticky="we"):
        tk.Label(form, text=label).grid(row=row, column=0, sticky="nw", pady=4, padx=(0, 10))
        widget.grid(row=row, column=1, sticky=sticky, pady=4)

    def _wrap(self, parent):
        """Frame used to draw a red border around widgets that have no background colour."""
        return tk.Frame(parent, highlightthickness=0)

    def _build_form(self):
        form = tk.Frame(self, padx=24, pady=10)
        form.pack(fill="both", expand=True)
        form.columnconfigure(1, weight=1)

        self.txt_id = tk.Entry(form, width=12)
        self.txt_full_name = tk.Entry(form, width=34)
        self.txt_email = tk.Entry(form, width=34)
        self.txt_phone = tk.Entry(form, width=16)
        self.txt_instagram = tk.Entry(form, width=26)
        self.txt_facebook = tk.Entry(form, width=26)
        self.var_known = tk.BooleanVar()
        chk_known = tk.Checkbutton(form, text="yes", variable=self.var_known)

        self.pnl_type = self._wrap(form)
        self.cmb_type = ttk.Combobox(self.pnl_type, values=["-- Select --"] + validator.CONTACT_TYPES,
                                     state="readonly", width=20)
        self.cmb_type.current(0)
        self.cmb_type.pack(anchor="w")

        self.pnl_gender = self._wrap(form)
        self.var_gender = tk.StringVar(value="")
        tk.Radiobutton(self.pnl_gender, text="Male", value="M", variable=self.var_gender).pack(side="left")
        tk.Radiobutton(self.pnl_gender, text="Female", value="F", variable=self.var_gender).pack(side="left")

        self.pnl_date = tk.Frame(form)
        self.txt_birth = tk.Entry(self.pnl_date, width=14)
        self.txt_birth.pack(side="left")
        tk.Button(self.pnl_date, text="Calendar...", command=self._pick_date).pack(side="left", padx=6)

        self.lst_hobbies = tk.Listbox(form, selectmode="multiple", height=5, exportselection=False,
                                      highlightthickness=0)
        for hobby in validator.HOBBIES:
            self.lst_hobbies.insert("end", hobby)

        comments = tk.Frame(form)
        self.txa_comments = tk.Text(comments, width=34, height=4, wrap="word")
        self.txa_comments.pack(fill="x")
        self.lbl_count = tk.Label(comments, text=f"0/{validator.MAX_COMMENTS}", anchor="e")
        self.lbl_count.pack(fill="x")
        self.txa_comments.bind("<KeyRelease>", self._on_comment_key)

        self._row(form, 0, "id:", self.txt_id, "w")
        self._row(form, 1, "Full Name:", self.txt_full_name)
        self._row(form, 2, "Email:", self.txt_email)
        self._row(form, 3, "Cell Phone Number:", self.txt_phone, "w")
        self._row(form, 4, "Instagram:", self.txt_instagram, "w")
        self._row(form, 5, "Facebook:", self.txt_facebook, "w")
        self._row(form, 6, "Known:", chk_known, "w")
        self._row(form, 7, "Type:", self.pnl_type, "w")
        self._row(form, 8, "Gender:", self.pnl_gender, "w")
        self._row(form, 9, "Birth Date:", self.pnl_date, "w")
        self._row(form, 10, "Hobbies:", self.lst_hobbies, "w")
        self._row(form, 11, "Comments:", comments)

        ui_utils.restrict_input(self.txt_id, r"[0-9]", 9)
        ui_utils.restrict_input(self.txt_full_name, r"[^\W\d_]| ", 60)
        ui_utils.restrict_input(self.txt_email, r"[A-Za-z0-9._%+@-]", 100)
        ui_utils.restrict_input(self.txt_phone, r"[0-9]", 10)
        ui_utils.restrict_input(self.txt_instagram, r"[A-Za-z0-9._]", 30)
        ui_utils.restrict_input(self.txt_facebook, r"[A-Za-z0-9.]", 50)
        ui_utils.restrict_input(self.txt_birth, r"[0-9/]", 10)

    def _build_buttons(self):
        self.lbl_status = tk.Label(self, text=" ", fg="red")
        self.lbl_status.pack(fill="x", padx=24)
        buttons = tk.Frame(self, pady=8)
        buttons.pack()
        tk.Button(buttons, text="Save", width=9, command=self.save).pack(side="left", padx=8)
        if self.editing is None:
            tk.Button(buttons, text="Clear", width=9, command=self.clear).pack(side="left", padx=8)
        tk.Button(buttons, text="Cancel", width=9, command=self.cancel).pack(side="left", padx=8)
        tk.Button(buttons, text="Menu", width=9, command=self.app.show_menu).pack(side="left", padx=8)

    # ------------------------------------------------------------ validation
    def _define_rules(self):
        ignore = self.editing.id if self.editing else -1

        def check_id():
            text = self.txt_id.get()
            if not validator.is_valid_id(text):
                return "- id: only numbers greater than 0 (max 9 digits)"
            if self.editing is None and self.controller.exists_id(int(text)):
                return "- id: this id already exists"
            return None

        def check_email():
            text = self.txt_email.get()
            if not validator.is_valid_email(text):
                return "- Email: invalid format (ex: user@espe.edu.ec)"
            return "- Email: already used by another contact" if self.controller.exists_email(text, ignore) else None

        def check_phone():
            text = self.txt_phone.get()
            if not validator.is_valid_cell_phone(text):
                return "- Cell Phone Number: 10 digits starting with 09"
            return ("- Cell Phone Number: already used by another contact"
                    if self.controller.exists_cell_phone(text, ignore) else None)

        def err(ok, message):
            return None if ok else message

        self.rules = [
            (self.txt_id, check_id),
            (self.txt_full_name, lambda: err(validator.is_valid_full_name(self.txt_full_name.get()),
                                             "- Full Name: name and last name, only letters (min. 2 each)")),
            (self.txt_email, check_email),
            (self.txt_phone, check_phone),
            (self.txt_instagram, lambda: err(validator.is_valid_instagram(self.txt_instagram.get()),
                                             "- Instagram: only letters, numbers, '.' and '_'")),
            (self.txt_facebook, lambda: err(validator.is_valid_facebook(self.txt_facebook.get()),
                                            "- Facebook: at least 5 characters (letters, numbers and '.')")),
            (self.pnl_type, lambda: err(self.cmb_type.current() > 0, "- Type: choose a type of contact")),
            (self.pnl_gender, lambda: err(self.var_gender.get() in ("M", "F"), "- Gender: choose male or female")),
            (self.txt_birth, lambda: err(validator.is_valid_birth_date(self.txt_birth.get()),
                                         "- Birth Date: real date in format dd/MM/yyyy, not in the future")),
            (self.lst_hobbies, lambda: err(len(self.lst_hobbies.curselection()) > 0,
                                           "- Hobbies: choose at least one")),
            (self.txa_comments, lambda: err(validator.is_valid_comments(self._comments_raw()),
                                            f"- Comments: maximum {validator.MAX_COMMENTS} characters")),
        ]
        for marker, check in self.rules:
            if isinstance(marker, (tk.Entry, tk.Text)):
                marker.bind("<FocusOut>", lambda e, m=marker, c=check: ui_utils.mark_invalid(m, c() is not None), add="+")

    def _validate_fields(self) -> str:
        errors, first = [], None
        for marker, check in self.rules:
            error = check()
            ui_utils.mark_invalid(marker, error is not None)
            if error:
                errors.append(error)
                first = first or marker
        if first is not None:
            try:
                first.focus_set()
            except tk.TclError:
                pass
        return "\n".join(errors)

    def _comments_raw(self):
        return self.txa_comments.get("1.0", "end-1c")

    def _on_comment_key(self, _event):
        text = self._comments_raw()
        if len(text) > validator.MAX_COMMENTS:
            self.txa_comments.delete(f"1.0+{validator.MAX_COMMENTS}c", "end")
            text = self._comments_raw()
        self.lbl_count.configure(text=f"{len(text)}/{validator.MAX_COMMENTS}")

    # --------------------------------------------------------------- actions
    def _pick_date(self):
        initial = date_utils.parse(self.txt_birth.get())
        today = date.today()
        chosen = pick_date(self, initial or date(today.year - 18, today.month, min(today.day, 28)), today)
        if chosen:
            self.txt_birth.delete(0, "end")
            self.txt_birth.insert(0, date_utils.format_date(chosen))
            ui_utils.mark_invalid(self.txt_birth, False)

    def save(self):
        errors = self._validate_fields()
        if errors:
            self.lbl_status.configure(text="Please correct the red fields.")
            ui_utils.show_warning("Invalid data", "Please correct the following fields:\n" + errors)
            return
        contact = Contact(
            id=int(self.txt_id.get()),
            full_name=validator.normalize_spaces(self.txt_full_name.get()),
            email=self.txt_email.get(),
            cell_phone_number=self.txt_phone.get(),
            instagram=self.txt_instagram.get(),
            facebook=self.txt_facebook.get(),
            is_known=self.var_known.get(),
            type=self.cmb_type.get(),
            gender=self.var_gender.get(),
            hobbies=[self.lst_hobbies.get(i) for i in self.lst_hobbies.curselection()],
            birth_date=date_utils.parse(self.txt_birth.get()),
            comments=self._comments_raw().strip())
        if self.editing is None:
            self.controller.add(contact)
            ui_utils.show_info(f"Contact saved:\n{contact}")
            self.clear()
        else:
            self.controller.update(contact)
            ui_utils.show_info(f"Contact updated:\n{contact}")
            self.app.show_search()

    def cancel(self):
        if self.editing is not None:
            self.app.show_search()
        else:
            self.app.show_menu()

    def clear(self):
        for entry in (self.txt_id, self.txt_full_name, self.txt_email, self.txt_phone,
                      self.txt_instagram, self.txt_facebook, self.txt_birth):
            entry.delete(0, "end")
        self.var_known.set(False)
        self.cmb_type.current(0)
        self.var_gender.set("")
        self.lst_hobbies.selection_clear(0, "end")
        self.txa_comments.delete("1.0", "end")
        self.lbl_count.configure(text=f"0/{validator.MAX_COMMENTS}")
        for marker, _ in self.rules:
            ui_utils.mark_invalid(marker, False)
        self.lbl_status.configure(text=" ")
        self.txt_id.focus_set()

    def _load(self, c):
        self.txt_id.insert(0, str(c.id))
        self.txt_id.configure(state="disabled")
        self.txt_full_name.insert(0, c.full_name)
        self.txt_email.insert(0, c.email)
        self.txt_phone.insert(0, c.cell_phone_number)
        self.txt_instagram.insert(0, c.instagram)
        self.txt_facebook.insert(0, c.facebook)
        self.var_known.set(c.is_known)
        self.cmb_type.set(c.type)
        self.var_gender.set(c.gender)
        self.txt_birth.insert(0, date_utils.format_date(c.birth_date))
        self.txa_comments.insert("1.0", c.comments)
        self.lbl_count.configure(text=f"{len(c.comments)}/{validator.MAX_COMMENTS}")
        for i, hobby in enumerate(validator.HOBBIES):
            if hobby in c.hobbies:
                self.lst_hobbies.selection_set(i)
