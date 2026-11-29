import os
import sys

sys.path.append(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

import tkinter as tk
from view.frm_contacts import FrmContacts


class FrmContactsBook(tk.Toplevel):
    def __init__(self, master: tk.Misc | None = None) -> None:
        super().__init__(master)
        self.title("Contacts Book")
        self.geometry("530x380")
        self.resizable(False, False)
        self._build_menu()

    def _build_menu(self) -> None:
        menu_bar = tk.Menu(self)

        mnu_contacts_book = tk.Menu(menu_bar, tearoff=0)
        mnu_contacts_book.add_command(label="About")
        mnu_contacts_book.add_command(label="Exit", command=self._exit)
        menu_bar.add_cascade(label="Contacts Book", menu=mnu_contacts_book)

        mnu_contact = tk.Menu(menu_bar, tearoff=0)
        mnu_contact.add_command(label="Add", command=self._open_add_contact)
        mnu_contact.add_command(label="Search")

        mnu_reports = tk.Menu(mnu_contact, tearoff=0)
        mnu_reports.add_command(label="Print out")
        mnu_reports.add_command(label="Save as PDF")
        mnu_contact.add_cascade(label="Reports", menu=mnu_reports)
        menu_bar.add_cascade(label="Contact", menu=mnu_contact)

        mnu_help = tk.Menu(menu_bar, tearoff=0)
        mnu_use_guide = tk.Menu(mnu_help, tearoff=0)
        mnu_use_guide.add_command(label="On Line")
        mnu_use_guide.add_command(label="Print out")
        mnu_help.add_cascade(label="Use Guide", menu=mnu_use_guide)
        menu_bar.add_cascade(label="Help", menu=mnu_help)

        self.config(menu=menu_bar)

    def _open_add_contact(self) -> None:
        self.withdraw()
        FrmContacts(self.master)

    def _exit(self) -> None:
        if self.master:
            self.master.destroy()
        self.destroy()


if __name__ == "__main__":
    root = tk.Tk()
    root.withdraw()
    FrmContactsBook(root).mainloop()