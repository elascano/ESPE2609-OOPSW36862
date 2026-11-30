"""Main window: menu bar + navigation buttons.   Author: Nacimba Mateo, Group5, @ESPE"""
import tkinter as tk
from tkinter import messagebox, ttk

from ec.edu.espe.contactsbook.controller.contact_controller import ContactController
from ec.edu.espe.contactsbook.view.frm_contact_list import FrmContactList
from ec.edu.espe.contactsbook.view.frm_contacts import FrmContacts


class FrmMain(tk.Tk):
    def __init__(self) -> None:
        super().__init__()
        self.controller = ContactController()
        self.title("Contacts Book")
        self.minsize(380, 340)
        self.protocol("WM_DELETE_WINDOW", self.exit_app)
        ttk.Style(self).theme_use("clam")
        self._build_menu()
        self._build_ui()
        self.update_status()
        self._center()

    def _build_menu(self) -> None:
        bar = tk.Menu(self)
        contacts = tk.Menu(bar, tearoff=False)
        contacts.add_command(label="Add contact", accelerator="Ctrl+N", command=self.open_add_contact)
        contacts.add_command(label="View contacts", accelerator="Ctrl+L", command=self.open_contact_list)
        contacts.add_separator()
        contacts.add_command(label="Exit", accelerator="Ctrl+Q", command=self.exit_app)
        help_menu = tk.Menu(bar, tearoff=False)
        help_menu.add_command(label="About", command=lambda: messagebox.showinfo(
            "About", "Contacts Book\nGroup 5 - ESPE\n\nAll fields are validated before saving.", parent=self))
        bar.add_cascade(label="Contacts", menu=contacts, underline=0)
        bar.add_cascade(label="Help", menu=help_menu, underline=0)
        self.config(menu=bar)
        self.bind("<Control-n>", lambda e: self.open_add_contact())
        self.bind("<Control-l>", lambda e: self.open_contact_list())
        self.bind("<Control-q>", lambda e: self.exit_app())

    def _build_ui(self) -> None:
        ttk.Label(self, text="CONTACTS BOOK", font=("TkDefaultFont", 22, "bold")).pack(pady=(25, 0))
        ttk.Label(self, text="Choose an option", foreground="gray").pack(pady=(0, 10))
        buttons = ttk.Frame(self, padding=(80, 10))
        buttons.pack(fill="x")
        for text, command in (("Add contact", self.open_add_contact),
                              ("View contacts", self.open_contact_list),
                              ("Exit", self.exit_app)):
            ttk.Button(buttons, text=text, command=command).pack(fill="x", pady=6, ipady=4)
        self.lbl_status = ttk.Label(self, text="", padding=(10, 6))
        self.lbl_status.pack(side="bottom", fill="x")

    def _center(self) -> None:
        self.update_idletasks()
        x = (self.winfo_screenwidth() - self.winfo_reqwidth()) // 2
        y = (self.winfo_screenheight() - self.winfo_reqheight()) // 3
        self.geometry(f"+{x}+{y}")

    # -------------------------------------------------------- navigation
    def _open(self, window_class) -> None:
        window_class(self, self.controller, on_close=self._back_to_menu)
        self.withdraw()                      # the menu comes back when the window closes

    def open_add_contact(self) -> None:
        self._open(FrmContacts)

    def open_contact_list(self) -> None:
        self._open(FrmContactList)

    def _back_to_menu(self) -> None:
        self.update_status()
        self.deiconify()

    def update_status(self) -> None:
        self.lbl_status.config(text=f"Saved contacts: {self.controller.count()}")

    def exit_app(self) -> None:
        if messagebox.askyesno("Exit", "Do you want to exit?", parent=self):
            self.destroy()


def main() -> None:
    FrmMain().mainloop()


if __name__ == "__main__":
    main()
