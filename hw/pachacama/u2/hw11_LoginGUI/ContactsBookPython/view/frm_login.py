# Ventana de inicio de sesión
# @author Andrés Pachacama, ByteWorks, @ESPE
import tkinter as tk
from tkinter import messagebox, ttk

from utils.login_validator import LoginValidator

USER_TYPES = ["Manager", "Friend"]


class FrmLogin:

    def __init__(self, root: tk.Tk, on_login, on_cancel):
        self.root = root
        self._on_login = on_login
        self.root.title("Login to Contacts")
        self.root.geometry("420x270")
        self.frame = tk.Frame(root)
        self.frame.pack(expand=True, fill=tk.BOTH)

        tk.Label(self.frame, text="LOGIN TO CONTACTS", font=("Segoe UI", 16, "bold")).pack(pady=(20, 10))
        data = tk.Frame(self.frame)
        data.pack(pady=5)
        tk.Label(data, text="User Name:").grid(row=0, column=0, sticky="e", padx=(0, 10), pady=6)
        self.txt_user_name = tk.Entry(data, width=26)
        self.txt_user_name.grid(row=0, column=1, pady=6)
        tk.Label(data, text="Password:").grid(row=1, column=0, sticky="e", padx=(0, 10), pady=6)
        self.pwd_password = tk.Entry(data, width=26, show="*")
        self.pwd_password.grid(row=1, column=1, pady=6)
        tk.Label(data, text="Type:").grid(row=2, column=0, sticky="e", padx=(0, 10), pady=6)
        self.cmb_user_type = ttk.Combobox(data, values=USER_TYPES, state="readonly", width=23)
        self.cmb_user_type.current(0)
        self.cmb_user_type.grid(row=2, column=1, pady=6)

        buttons = tk.Frame(self.frame)
        buttons.pack(pady=15)
        tk.Button(buttons, text="LOGIN", width=12, command=self._login).pack(side=tk.LEFT, padx=10)
        tk.Button(buttons, text="CANCEL", width=12, command=on_cancel).pack(side=tk.LEFT, padx=10)

        self.root.bind("<Return>", lambda _event: self._login())
        self.txt_user_name.focus_set()

    def _login(self):
        user_name = self.txt_user_name.get().strip()
        password = self.pwd_password.get()
        if not user_name or not password:
            messagebox.showwarning("Login", "Ingrese el usuario y la contraseña.", parent=self.root)
            (self.txt_user_name if not user_name else self.pwd_password).focus_set()
            return
        if LoginValidator.is_valid(user_name, password):
            self._on_login(user_name, self.cmb_user_type.get())
            return
        self.pwd_password.delete(0, tk.END)
        messagebox.showerror("Login", "Usuario o contraseña incorrectos.", parent=self.root)
        self.txt_user_name.focus_set()
        self.txt_user_name.select_range(0, tk.END)

    def destroy(self):
        self.root.unbind("<Return>")
        self.frame.destroy()
