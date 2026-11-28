import os
import sys

sys.path.append(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

import tkinter as tk
from tkinter import messagebox, ttk
from view.frm_contacts_book import FrmContactsBook


class FrmLogin(tk.Toplevel):
    VALID_USER = "Leslye"
    VALID_PASSWORD = "Cuichan"
    USER_TYPES = ["Manager", "Friend"]

    def __init__(self, master: tk.Misc | None = None) -> None:
        super().__init__(master)
        self.title("Contacts Book")
        self.geometry("620x380")
        self.resizable(False, False)
        self._build_ui()

    def _build_ui(self) -> None:
        tk.Label(self, text="LOGIN TO CONTACTS").place(x=245, y=45)

        tk.Label(self, text="User Name:").place(x=125, y=115)
        self.txt_user_name = tk.Entry(self, width=32)
        self.txt_user_name.place(x=215, y=115)

        tk.Label(self, text="Password:").place(x=132, y=155)
        self.pw_password = tk.Entry(self, show="*", width=32)
        self.pw_password.place(x=215, y=155)
        self.pw_password.bind("<Return>", lambda _: self._login())

        tk.Label(self, text="Type:").place(x=160, y=195)
        self.cmb_user_type = ttk.Combobox(self, values=self.USER_TYPES, state="readonly", width=29)
        self.cmb_user_type.current(0)
        self.cmb_user_type.place(x=215, y=195)

        tk.Button(self, text="Login", width=10, command=self._login).place(x=185, y=265)
        tk.Button(self, text="Cancel", width=10, command=self._cancel).place(x=345, y=265)

    def _login(self) -> None:
        user = self.txt_user_name.get().strip()
        password = self.pw_password.get()
        if user == self.VALID_USER and password == self.VALID_PASSWORD:
            self.withdraw()
            FrmContactsBook(self.master)
        else:
            messagebox.showerror("Message", "User or password are wrong")

    def _cancel(self) -> None:
        if self.master:
            self.master.destroy()
        self.destroy()


if __name__ == "__main__":
    root = tk.Tk()
    root.withdraw()
    FrmLogin(root).mainloop()