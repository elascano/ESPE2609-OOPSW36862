import os
import sys

sys.path.append(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

import tkinter as tk
from view.frm_login import FrmLogin


class ContactsSplashScreen(tk.Tk):
    def __init__(self) -> None:
        super().__init__()
        self.title("Contacts Book")
        self.geometry("600x410")
        self.resizable(False, False)
        self._build_ui()

    def _build_ui(self) -> None:
        tk.Label(self, text="Leslye's Contact Book").place(x=220, y=125)
        tk.Label(self, text="Byte Fabric & Devs Developers for fun").place(x=195, y=175)
        tk.Label(self, text="(C)2026").place(x=190, y=235)
        tk.Label(self, text="0.9.0").place(x=355, y=235)
        tk.Button(self, text="Continue", width=10, command=self._continue).place(x=245, y=290)

    def _continue(self) -> None:
        self.withdraw()
        FrmLogin(self)


if __name__ == "__main__":
    ContactsSplashScreen().mainloop()