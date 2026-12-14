import tkinter as tk
from view.frm_login import FrmLogin

class SplashScreen(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Contacts Book")
        self.geometry("400x300")
        self.configure(bg="#f0f0f0")

        tk.Label(self, text="Cristopher´s Contact Book", font=("Arial", 14, "bold"), bg="#f0f0f0").pack(pady=(50, 20))
        tk.Label(self, text="OOP java Developers for fun", font=("Arial", 10), bg="#f0f0f0").pack()
        tk.Label(self, text="(C) 2026                  0.9.0", font=("Arial", 9), bg="#f0f0f0").pack(pady=20)

        tk.Button(self, text="Continue", command=self.continuar, width=15).pack(pady=20)

    def continuar(self):
        self.destroy()
        app = FrmLogin()
        app.mainloop()