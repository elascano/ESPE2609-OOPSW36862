import tkinter as tk


class ContactsBookSplashScreen(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("ContactsBookSplashScreen")
        self.geometry("420x300")
        self.resizable(False, False)
        self.init_components()

    def init_components(self):
        tk.Label(self, text="Daniel's Contact Book", font=("Segoe UI", 10)).pack(pady=(38, 18))
        tk.Label(self, text="OPP Java Developers for fun", font=("Segoe UI", 10)).pack(pady=(0, 32))

        row_info = tk.Frame(self)
        row_info.pack(pady=(0, 28))
        tk.Label(row_info, text="(C) 2026", font=("Segoe UI", 9)).pack(side=tk.LEFT, padx=35)
        tk.Label(row_info, text="0.9.0", font=("Segoe UI", 9)).pack(side=tk.LEFT, padx=35)

        btn_continue = tk.Button(
            self,
            text="CONTINUE",
            width=12,
            command=self.btn_continue_action,
        )
        btn_continue.pack()

    def btn_continue_action(self):
        from view.frm_login import FrmLogin
        self.destroy()
        login_win = FrmLogin()
        login_win.mainloop()
