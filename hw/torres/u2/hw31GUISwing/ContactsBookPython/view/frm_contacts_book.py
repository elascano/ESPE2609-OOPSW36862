# @author Paucar Matias, ByteWorks, @ESPE
import tkinter as tk
from tkinter import messagebox

from view.frm_contacts import FrmContacts


class FrmContactsBook(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Contacts Book")
        self.geometry("500x320")
        self.create_menu()

    def create_menu(self):
        menu_bar = tk.Menu(self)
        self.config(menu=menu_bar)

        mnu_contacts_book = tk.Menu(menu_bar, tearoff=False)
        mnu_contacts_book.add_command(label="About", command=self.show_about)
        mnu_contacts_book.add_command(label="Exit", command=self.destroy)
        menu_bar.add_cascade(label="Contacts Book", menu=mnu_contacts_book)

        # the disabled items are not implemented yet
        mnu_contact = tk.Menu(menu_bar, tearoff=False)
        mnu_contact.add_command(label="Add", command=self.add_contact)
        mnu_contact.add_command(label="Search", state="disabled")
        menu_bar.add_cascade(label="Contact", menu=mnu_contact)

        mnu_reports = tk.Menu(menu_bar, tearoff=False)
        mnu_reports.add_command(label="Print out", state="disabled")
        mnu_reports.add_command(label="Save as PDF", state="disabled")
        menu_bar.add_cascade(label="Reports", menu=mnu_reports)

        mnu_help = tk.Menu(menu_bar, tearoff=False)
        mnu_help.add_command(label="User Guide", state="disabled")
        menu_bar.add_cascade(label="Help", menu=mnu_help)

    def show_about(self):
        messagebox.showinfo("About", "Matias's Contact Book v0.9.0\nByteWorks, ESPE", parent=self)

    def add_contact(self):
        self.withdraw()
        FrmContacts(self)
