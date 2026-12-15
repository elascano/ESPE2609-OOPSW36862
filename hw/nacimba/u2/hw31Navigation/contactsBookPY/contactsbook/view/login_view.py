"""Login screen. The users are read from data/users.csv through UserController."""
import tkinter as tk
from tkinter import ttk

from ..model.user import FRIEND, MANAGER
from ..utils import validator
from . import ui_utils

MAX_ATTEMPTS = 3


class LoginView(tk.Frame):
    def __init__(self, parent, app):
        super().__init__(parent)
        self.app = app
        self.attempts = 0
        ui_utils.title_panel(self, "LOGIN TO CONTACTS").pack(fill="x")

        form = tk.Frame(self, padx=40, pady=18)
        form.pack()
        tk.Label(form, text="User Name:").grid(row=0, column=0, sticky="w", pady=6)
        self.txt_user = tk.Entry(form, width=22)
        self.txt_user.grid(row=0, column=1, pady=6, padx=6)
        tk.Label(form, text="Password:").grid(row=1, column=0, sticky="w", pady=6)
        self.txt_password = tk.Entry(form, width=22, show="*")
        self.txt_password.grid(row=1, column=1, pady=6, padx=6)
        self.var_show = tk.BooleanVar()
        tk.Checkbutton(form, text="Show password", variable=self.var_show,
                       command=lambda: self.txt_password.configure(
                           show="" if self.var_show.get() else "*")).grid(row=2, column=1, sticky="w")
        tk.Label(form, text="Type:").grid(row=3, column=0, sticky="w", pady=6)
        self.cmb_type = ttk.Combobox(form, values=[MANAGER, FRIEND], state="readonly", width=20)
        self.cmb_type.current(0)
        self.cmb_type.grid(row=3, column=1, pady=6, padx=6)
        self.lbl_message = tk.Label(form, text=" ", fg="red", wraplength=300, justify="left")
        self.lbl_message.grid(row=4, column=0, columnspan=2, sticky="w")

        ui_utils.restrict_input(self.txt_user, r"[A-Za-z0-9_]", 20)
        ui_utils.restrict_input(self.txt_password, r"\S", 20)

        buttons = tk.Frame(self, pady=10)
        buttons.pack()
        tk.Button(buttons, text="Login", width=10, command=self.login).pack(side="left", padx=15)
        tk.Button(buttons, text="Cancel", width=10, command=app.destroy).pack(side="left", padx=15)
        for widget in (self.txt_user, self.txt_password, self.cmb_type):
            widget.bind("<Return>", lambda e: self.login())
        self.txt_user.focus_set()

    def login(self):
        user, password = self.txt_user.get(), self.txt_password.get()
        user_ok = validator.is_valid_user_name(user)
        password_ok = validator.is_valid_password(password)
        ui_utils.mark_invalid(self.txt_user, not user_ok)
        ui_utils.mark_invalid(self.txt_password, not password_ok)
        if not user_ok:
            self.lbl_message.configure(text="User name: 3 to 20 letters, numbers or _")
            self.txt_user.focus_set()
            return
        if not password_ok:
            self.lbl_message.configure(text="Password: 4 to 20 characters, no spaces")
            self.txt_password.focus_set()
            return
        logged = self.app.users.authenticate(user, password, self.cmb_type.get())
        if logged:
            self.app.logged_in(logged)
            return
        self.attempts += 1
        self.txt_password.delete(0, "end")
        if self.attempts >= MAX_ATTEMPTS:
            ui_utils.show_error("Too many wrong attempts. The program will close.")
            self.app.destroy()
            return
        self.lbl_message.configure(
            text=f"User, password or type are wrong (attempt {self.attempts} of {MAX_ATTEMPTS})")
        self.txt_password.focus_set()
