# Ventana principal de la aplicación con la barra de menús
# @author Andrés Pachacama, ByteWorks, @ESPE
import tkinter as tk
from tkinter import messagebox

from view.contacts_book_splash_screen import APP_NAME, COPYRIGHT, TEAM, VERSION
from view.frm_contacts import FrmContacts


class FrmContactsBook:

    def __init__(self, root: tk.Tk, user_name: str, user_type: str, on_logout):
        self.root = root
        self._on_logout = on_logout
        self._contacts_window = None
        self.root.title(f"Contacts Book - {user_name} ({user_type})")
        self.root.geometry("640x420")
        self.root.resizable(True, True)
        self.root.config(menu=self._create_menu_bar())
        self.root.protocol("WM_DELETE_WINDOW", self._exit)

        self.frame = tk.Frame(root)
        self.frame.pack(expand=True, fill=tk.BOTH)
        tk.Label(self.frame, text="CONTACTS BOOK", font=("Segoe UI", 24, "bold")).pack(pady=(110, 10))
        tk.Label(self.frame, text=f"Bienvenido, {user_name} ({user_type})", font=("Segoe UI", 12)).pack()
        tk.Label(self.frame, text="Use el menú Contact > Add para agregar un contacto", fg="gray").pack(pady=10)

    def _create_menu_bar(self) -> tk.Menu:
        menu_bar = tk.Menu(self.root)

        mnu_contacts_book = tk.Menu(menu_bar, tearoff=0)
        mnu_contacts_book.add_command(label="About", command=self._about)
        mnu_contacts_book.add_command(label="Logout", command=self._logout)
        mnu_contacts_book.add_separator()
        mnu_contacts_book.add_command(label="Exit", command=self._exit)
        menu_bar.add_cascade(label="Contacts Book", menu=mnu_contacts_book)

        mnu_contact = tk.Menu(menu_bar, tearoff=0)
        mnu_contact.add_command(label="Add", command=self._add_contact)
        mnu_contact.add_command(label="Search", state="disabled")
        menu_bar.add_cascade(label="Contact", menu=mnu_contact)

        mnu_use_guide = tk.Menu(menu_bar, tearoff=0)
        mnu_use_guide.add_command(label="Print out", state="disabled")
        mnu_use_guide.add_command(label="On Line", state="disabled")
        mnu_help = tk.Menu(menu_bar, tearoff=0)
        mnu_help.add_cascade(label="Use Guide", menu=mnu_use_guide)
        menu_bar.add_cascade(label="Help", menu=mnu_help)
        return menu_bar

    def _about(self):
        messagebox.showinfo("About", f"{APP_NAME}\n{TEAM}\n{COPYRIGHT}\nVersion {VERSION}", parent=self.root)

    def _add_contact(self):
        if self._contacts_window is not None and self._contacts_window.winfo_exists():
            self._contacts_window.lift()
            self._contacts_window.focus_force()
            return
        # El formulario se abre en otra ventana; al cerrarla solo se cierra esa ventana
        self._contacts_window = tk.Toplevel(self.root)
        self._contacts_window.transient(self.root)
        FrmContacts(self._contacts_window)

    def _close_contacts_window(self):
        if self._contacts_window is not None and self._contacts_window.winfo_exists():
            self._contacts_window.destroy()
        self._contacts_window = None

    def _logout(self):
        if messagebox.askyesno("Logout", "¿Desea cerrar la sesión?", parent=self.root):
            self._close_contacts_window()
            self._on_logout()

    def _exit(self):
        if messagebox.askyesno("Exit", "¿Desea salir de la aplicación?", parent=self.root):
            self.root.destroy()

    def destroy(self):
        self.root.config(menu="")
        self.root.protocol("WM_DELETE_WINDOW", self.root.destroy)
        self.frame.destroy()
