import tkinter as tk
from tkinter import messagebox


class FrmContactsBook(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Contacts Book")
        self.geometry("450x320")
        self.init_components()

    def init_components(self):
        menubar = tk.Menu(self)

        # Menú: Contacts Book
        mnu_contacts_book = tk.Menu(menubar, tearoff=0)
        mnu_contacts_book.add_command(
            label="About",
            command=lambda: messagebox.showinfo("About", "Daniel's Contact Book v0.9.0\nOPP Developers for fun"),
        )
        mnu_contacts_book.add_command(label="Exit", command=self.quit)
        menubar.add_cascade(label="Contacts Book", menu=mnu_contacts_book)

        # Menú: Contact
        mnu_contact = tk.Menu(menubar, tearoff=0)
        mnu_contact.add_command(label="Add", command=self.itm_add_contact_action)
        mnu_contact.add_command(
            label="Search",
            command=lambda: messagebox.showinfo("Search", "Search Contact module"),
        )

        # Submenú: Reports
        mnu_reports = tk.Menu(mnu_contact, tearoff=0)
        mnu_reports.add_command(
            label="Print out",
            command=lambda: messagebox.showinfo("Reports", "Printing contacts report..."),
        )
        mnu_reports.add_command(
            label="Save as PDF",
            command=lambda: messagebox.showinfo("Reports", "Saving contacts report as PDF..."),
        )
        mnu_contact.add_cascade(label="Reports", menu=mnu_reports)
        menubar.add_cascade(label="Contact", menu=mnu_contact)

        # Menú: Help
        mnu_help = tk.Menu(menubar, tearoff=0)
        mnu_user_guide = tk.Menu(mnu_help, tearoff=0)
        mnu_user_guide.add_command(
            label="On line",
            command=lambda: messagebox.showinfo("User Guide", "Opening Online User Guide..."),
        )
        mnu_user_guide.add_command(
            label="Print out",
            command=lambda: messagebox.showinfo("User Guide", "Printing User Guide..."),
        )
        mnu_help.add_cascade(label="UserGuide", menu=mnu_user_guide)
        menubar.add_cascade(label="Help", menu=mnu_help)

        self.config(menu=menubar)

    def itm_add_contact_action(self):
        from view.frm_contacts import FrmContacts
        self.destroy()
        contacts_win = FrmContacts()
        contacts_win.mainloop()
