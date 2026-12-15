# @author Paucar Matias, ByteWorks, @ESPE
import tkinter as tk

from view.frm_login import FrmLogin


class ContactsBookSplashScreen(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Contacts Book")
        self.geometry("420x260")
        self.resizable(False, False)
        tk.Label(self, text="Matias's Contact Book", font=("Segoe UI", 20, "bold")).pack(pady=(40, 5))
        tk.Label(self, text="OOP Developers for fun").pack()
        tk.Label(self, text="(C) 2026   v0.9.0").pack(pady=5)
        tk.Button(self, text="CONTINUE", command=self.go_to_login).pack(pady=20)

    def go_to_login(self):
        self.destroy()
        FrmLogin().mainloop()
