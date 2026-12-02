import tkinter as tk
from tkinter import messagebox, ttk
from view.frm_contacts_book import FrmContactsBook

class FrmLogin(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Login")
        self.geometry("450x350")

        tk.Label(self, text="LOGIN TO CONTACTS", font=("Arial", 12, "bold")).pack(pady=20)

        frame = tk.Frame(self)
        frame.pack(pady=10)

        tk.Label(frame, text="User Name:").grid(row=0, column=0, sticky="e", pady=5)
        self.txt_user = tk.Entry(frame)
        self.txt_user.grid(row=0, column=1, pady=5)

        tk.Label(frame, text="Password:").grid(row=1, column=0, sticky="e", pady=5)
        self.pwd_password = tk.Entry(frame, show="*")
        self.pwd_password.grid(row=1, column=1, pady=5)

        tk.Label(frame, text="Type:").grid(row=2, column=0, sticky="e", pady=5)
        self.cmb_user_type = ttk.Combobox(frame, values=["Manager", "Friends"])
        self.cmb_user_type.current(0)
        self.cmb_user_type.grid(row=2, column=1, pady=5)

        btn_frame = tk.Frame(self)
        btn_frame.pack(pady=20)
        tk.Button(btn_frame, text="Login", command=self.login, width=10).pack(side=tk.LEFT, padx=10)
        tk.Button(btn_frame, text="Cancel", command=self.destroy, width=10).pack(side=tk.LEFT, padx=10)

    def login(self):
        username = self.txt_user.get()
        password = self.pwd_password.get()

        if username == "admin" and password == "1234":
            self.destroy()
            app = FrmContactsBook()
            app.mainloop()
        else:
            messagebox.showerror("Error de acceso", "Usuario o contraseña incorrectos")
            self.pwd_password.delete(0, tk.END)
            self.txt_user.focus_set()