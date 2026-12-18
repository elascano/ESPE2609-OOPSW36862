# @author Paucar Matias, ByteWorks, @ESPE
import tkinter as tk
from tkinter import messagebox, ttk

from view.frm_contacts_book import FrmContactsBook

# TODO read the users from the database
USER = "Matias"
PASSWORD = "Paucar"


class FrmLogin(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Login")
        self.resizable(False, False)
        tk.Label(self, text="LOGIN TO CONTACTS", font=("Segoe UI", 16, "bold")).grid(
            row=0, column=0, columnspan=2, padx=40, pady=15)
        self.txt_user_name = tk.Entry(self)
        self.pwd_password = tk.Entry(self, show="*")
        self.cmb_user_type = ttk.Combobox(self, values=["Manager", "Friend"], state="readonly", width=18)
        self.cmb_user_type.current(0)
        self.add_row(1, "User Name:", self.txt_user_name)
        self.add_row(2, "Password:", self.pwd_password)
        self.add_row(3, "Type:", self.cmb_user_type)
        tk.Button(self, text="Login", width=10, command=self.validate_user_and_password).grid(row=4, column=0, pady=15)
        tk.Button(self, text="Cancel", width=10, command=self.destroy).grid(row=4, column=1, pady=15)
        self.pwd_password.bind("<Return>", lambda event: self.validate_user_and_password())

    def add_row(self, row, label, widget):
        tk.Label(self, text=label).grid(row=row, column=0, sticky="e", padx=5, pady=5)
        widget.grid(row=row, column=1, sticky="w", padx=5, pady=5)

    def validate_user_and_password(self):
        if self.txt_user_name.get() == USER and self.pwd_password.get() == PASSWORD:
            self.destroy()
            FrmContactsBook().mainloop()
        else:
            messagebox.showerror("Login", "User or password are wrong", parent=self)
