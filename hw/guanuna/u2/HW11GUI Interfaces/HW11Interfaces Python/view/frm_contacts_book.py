import tkinter as tk
from tkinter import messagebox
from view.frm_contacts import FrmContacts

class FrmContactsBook(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Contacts Book Menu")
        self.geometry("500x400")

        # Crear Barra de Menú
        menubar = tk.Menu(self)

        # Menú Contacts Book
        menu_book = tk.Menu(menubar, tearoff=0)
        menu_book.add_command(label="About", command=self.mostrar_about)
        menu_book.add_command(label="Exit", command=self.destroy)
        menubar.add_cascade(label="Contacts Book", menu=menu_book)

        # Menú Contact
        menu_contact = tk.Menu(menubar, tearoff=0)
        menu_contact.add_command(label="Add", command=self.abrir_agregar_contacto)
        menu_contact.add_command(label="Search")
        menubar.add_cascade(label="Contact", menu=menu_contact)

        # Menú Help
        menu_help = tk.Menu(menubar, tearoff=0)
        menu_guide = tk.Menu(menu_help, tearoff=0)
        menu_guide.add_command(label="Online")
        menu_guide.add_command(label="Print out")
        menu_help.add_cascade(label="User Guide", menu=menu_guide)
        menubar.add_cascade(label="Help", menu=menu_help)

        self.config(menu=menubar)

    def mostrar_about(self):
        messagebox.showinfo("About", "Cristopher's Contact Book\nVersion 0.9.0")

    def abrir_agregar_contacto(self):
        # Abre el formulario de contacto
        FrmContacts(self)