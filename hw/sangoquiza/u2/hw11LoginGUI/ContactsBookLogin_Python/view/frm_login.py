import tkinter as tk
from tkinter import ttk, messagebox


class FrmLogin(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Login")
        self.geometry("380x270")
        self.resizable(False, False)
        self.init_components()

    def init_components(self):
        # Panel Título (jPanel1)
        pnl_title = tk.Frame(self, pady=18)
        pnl_title.pack(fill=tk.X)
        tk.Label(pnl_title, text="LOGIN TO CONTACTS", font=("Segoe UI", 10)).pack()

        # Panel Formulario (jPanel2)
        pnl_form = tk.Frame(self, pady=10)
        pnl_form.pack()

        tk.Label(pnl_form, text="User Name:").grid(row=0, column=0, sticky="e", padx=8, pady=6)
        self.txt_user_name = tk.Entry(pnl_form, width=18)
        self.txt_user_name.grid(row=0, column=1, sticky="w", padx=8, pady=6)
        self.txt_user_name.bind("<Return>", lambda e: self.btn_login_action())

        tk.Label(pnl_form, text="Password:").grid(row=1, column=0, sticky="e", padx=8, pady=6)
        self.pwd_password = tk.Entry(pnl_form, show="*", width=18)
        self.pwd_password.grid(row=1, column=1, sticky="w", padx=8, pady=6)
        self.pwd_password.bind("<Return>", lambda e: self.btn_login_action())

        tk.Label(pnl_form, text="Type:").grid(row=2, column=0, sticky="e", padx=8, pady=6)
        self.cmb_user_type = ttk.Combobox(
            pnl_form,
            values=["Manager", "Friend"],
            state="readonly",
            width=15,
        )
        self.cmb_user_type.current(0)
        self.cmb_user_type.grid(row=2, column=1, sticky="w", padx=8, pady=6)

        # Panel Botones (jPanel3)
        pnl_buttons = tk.Frame(self, pady=18)
        pnl_buttons.pack()

        tk.Button(pnl_buttons, text="Login", width=10, command=self.btn_login_action).pack(
            side=tk.LEFT, padx=25
        )
        tk.Button(pnl_buttons, text="Cancel", width=10, command=self.btn_cancel_action).pack(
            side=tk.LEFT, padx=25
        )

    def btn_login_action(self):
        user = "Daniel"
        password = "Sangoquiza"
        self.validate_user_and_password(user, password)

    def validate_user_and_password(self, user: str, password: str):
        if self.txt_user_name.get() == user and self.pwd_password.get() == password:
            from view.frm_contacts_book import FrmContactsBook
            self.destroy()
            book_win = FrmContactsBook()
            book_win.mainloop()
        else:
            messagebox.showerror("Error", "User or password are wrong")

    def btn_cancel_action(self):
        self.txt_user_name.delete(0, tk.END)
        self.pwd_password.delete(0, tk.END)
        self.cmb_user_type.current(0)
