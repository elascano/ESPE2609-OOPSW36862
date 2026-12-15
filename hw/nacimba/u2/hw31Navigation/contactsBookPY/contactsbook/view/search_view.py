"""Search screen: filters, results in a table, view / edit / delete."""
import tkinter as tk
from tkinter import ttk

from ..utils import date_utils, session, validator
from . import ui_utils

COLUMNS = ("ID", "Full Name", "Email", "Cell Phone", "Instagram", "Facebook", "Known", "Type",
           "Gender", "Birth Date", "Hobbies")
WIDTHS = (40, 130, 180, 90, 100, 100, 50, 80, 60, 80, 170)


class SearchView(tk.Frame):
    def __init__(self, parent, app):
        super().__init__(parent)
        self.app = app
        self.controller = app.contacts
        ui_utils.title_panel(self, "SEARCH CONTACTS").pack(fill="x")

        filters = tk.Frame(self, padx=10, pady=8)
        filters.pack(fill="x")
        tk.Label(filters, text="Search:").pack(side="left")
        self.txt_search = tk.Entry(filters, width=20)
        self.txt_search.pack(side="left", padx=4)
        ui_utils.restrict_input(self.txt_search, r"[\w ._@%+\-]", 60)
        tk.Label(filters, text="in").pack(side="left")
        self.cmb_field = ttk.Combobox(filters, state="readonly", width=11,
                                      values=["All fields", "ID", "Full Name", "Email", "Cell Phone"])
        self.cmb_field.current(0)
        self.cmb_field.pack(side="left", padx=4)
        self.cmb_type = ttk.Combobox(filters, state="readonly", width=11,
                                     values=["All types"] + validator.CONTACT_TYPES)
        self.cmb_type.current(0)
        self.cmb_type.pack(side="left", padx=4)
        self.cmb_gender = ttk.Combobox(filters, state="readonly", width=11,
                                       values=["All genders", "Male", "Female"])
        self.cmb_gender.current(0)
        self.cmb_gender.pack(side="left", padx=4)
        tk.Button(filters, text="Search", command=self.search).pack(side="left", padx=4)
        tk.Button(filters, text="Clear", command=self.clear).pack(side="left", padx=4)
        self.txt_search.bind("<Return>", lambda e: self.search())

        info = tk.Frame(self, padx=10)
        info.pack(fill="x")
        self.lbl_message = tk.Label(info, text=" ", fg="red")
        self.lbl_message.pack(side="left")
        self.lbl_count = tk.Label(info, text=" ")
        self.lbl_count.pack(side="right")

        frame, self.tree = ui_utils.make_tree(self, COLUMNS, WIDTHS, height=14)
        frame.pack(fill="both", expand=True, padx=10, pady=4)
        self.tree.bind("<<TreeviewSelect>>", lambda e: self._update_buttons())
        self.tree.bind("<Double-1>", lambda e: self.view_selected())

        buttons = tk.Frame(self, pady=8)
        buttons.pack()
        self.btn_view = tk.Button(buttons, text="View details", command=self.view_selected)
        self.btn_view.pack(side="left", padx=8)
        self.btn_edit = tk.Button(buttons, text="Edit", command=self.edit_selected)
        self.btn_delete = tk.Button(buttons, text="Delete", command=self.delete_selected)
        if session.is_manager():
            self.btn_edit.pack(side="left", padx=8)
            self.btn_delete.pack(side="left", padx=8)
        tk.Button(buttons, text="Menu", command=app.show_menu).pack(side="left", padx=8)
        self._update_buttons()
        self.search()

    def _update_buttons(self):
        state = "normal" if self.tree.selection() else "disabled"
        for button in (self.btn_view, self.btn_edit, self.btn_delete):
            button.configure(state=state)

    def search(self):
        text = self.txt_search.get().strip()
        field = self.cmb_field.get()
        error = None
        if not validator.is_valid_search_text(text):
            error = "Search text has invalid characters."
        elif field == "ID" and text and not text.isdigit():
            error = "To search by ID type only numbers."
        elif field == "Cell Phone" and text and not text.isdigit():
            error = "To search by Cell Phone type only numbers."
        ui_utils.mark_invalid(self.txt_search, error is not None)
        self.lbl_message.configure(text=error or " ")
        if error:
            self.txt_search.focus_set()
            return
        contact_type = None if self.cmb_type.current() == 0 else self.cmb_type.get()
        gender = {0: None, 1: "M", 2: "F"}[self.cmb_gender.current()]
        contacts = self.controller.search(field, text, contact_type, gender)
        ui_utils.fill_tree(self.tree, [
            (c.id, c.full_name, c.email, c.cell_phone_number, c.instagram, c.facebook,
             "Yes" if c.is_known else "No", c.type, c.gender_name,
             date_utils.format_date(c.birth_date), ", ".join(c.hobbies)) for c in contacts])
        self.lbl_count.configure(text=f"{len(contacts)} contact(s) found")
        self._update_buttons()

    def clear(self):
        self.txt_search.delete(0, "end")
        self.cmb_field.current(0)
        self.cmb_type.current(0)
        self.cmb_gender.current(0)
        ui_utils.mark_invalid(self.txt_search, False)
        self.search()

    def _selected(self):
        selection = self.tree.selection()
        if not selection:
            ui_utils.show_warning("No selection", "Select a contact in the table first.")
            return None
        return self.controller.find_by_id(int(self.tree.set(selection[0], "ID")))

    def view_selected(self):
        c = self._selected()
        if c is None:
            return
        ui_utils.show_info(
            f"ID: {c.id}\nFull Name: {c.full_name}\nEmail: {c.email}\nCell Phone: {c.cell_phone_number}\n"
            f"Instagram: {c.instagram}\nFacebook: {c.facebook}\nKnown: {'Yes' if c.is_known else 'No'}\n"
            f"Type: {c.type}\nGender: {c.gender_name}\n"
            f"Birth Date: {date_utils.format_date(c.birth_date)} ({date_utils.age(c.birth_date)} years)\n"
            f"Hobbies: {', '.join(c.hobbies)}\nComments: {c.comments}")

    def edit_selected(self):
        c = self._selected()
        if c is not None:
            self.app.show_edit(c)

    def delete_selected(self):
        c = self._selected()
        if c is not None and ui_utils.confirm(f"Delete {c.full_name}?"):
            self.controller.delete(c.id)
            self.search()
