# Pantalla de bienvenida: nombre de la aplicación, equipo, copyright y versión
# @author Andrés Pachacama, ByteWorks, @ESPE
import tkinter as tk

APP_NAME = "Andres's Contact Book"
TEAM = "ByteWorks Developers"
COPYRIGHT = "(C) 2026"
VERSION = "0.9.0"


class ContactsBookSplashScreen:

    def __init__(self, root: tk.Tk, on_continue):
        self.root = root
        self.root.title("Contacts Book")
        self.root.geometry("520x340")
        self.root.resizable(False, False)
        self.frame = tk.Frame(root)
        self.frame.pack(expand=True, fill=tk.BOTH)

        tk.Label(self.frame, text=APP_NAME, font=("Segoe UI", 22, "bold")).pack(pady=(50, 12))
        tk.Label(self.frame, text=TEAM, font=("Segoe UI", 12)).pack()
        tk.Label(self.frame, text=COPYRIGHT).pack(pady=(30, 2))
        tk.Label(self.frame, text="Version " + VERSION, fg="gray").pack()
        btn_continue = tk.Button(self.frame, text="CONTINUE", width=14, command=on_continue)
        btn_continue.pack(side=tk.BOTTOM, pady=25)
        self.root.bind("<Return>", lambda _event: on_continue())

    def destroy(self):
        self.root.unbind("<Return>")
        self.frame.destroy()
