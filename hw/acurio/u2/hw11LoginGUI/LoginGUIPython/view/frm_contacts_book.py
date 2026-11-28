import tkinter as tk

def show_contacts_book(window):
    from view.contacts_splash_screen import show_splash
    from view.frm_contacts import show_contacts

    window.config(menu="")
    for widget in window.winfo_children():
        widget.destroy()

    window.title("Contacts Book")
    window.geometry("630x400")

    menu_bar = tk.Menu(window)

    contacts_menu = tk.Menu(menu_bar, tearoff=0)
    contacts_menu.add_command(label="About", command=lambda: show_splash(window))
    contacts_menu.add_command(label="Logout", command=lambda: show_splash(window))
    contacts_menu.add_separator()
    contacts_menu.add_command(label="Exit", command=window.destroy)
    menu_bar.add_cascade(label="Contacts Book", menu=contacts_menu)

    contact_menu = tk.Menu(menu_bar, tearoff=0)
    contact_menu.add_command(label="Add", command=lambda: show_contacts(window))
    contact_menu.add_command(label="Search", state="disabled")
    menu_bar.add_cascade(label="Contact", menu=contact_menu)

    help_menu = tk.Menu(menu_bar, tearoff=0)
    guide_menu = tk.Menu(help_menu, tearoff=0)
    guide_menu.add_command(label="Print out", state="disabled")
    guide_menu.add_command(label="On Line", state="disabled")
    help_menu.add_cascade(label="Use Guide", menu=guide_menu)
    menu_bar.add_cascade(label="Help", menu=help_menu)

    window.config(menu=menu_bar)
    tk.Label(window, text="CONTACTS BOOK", font=("Arial", 18, "bold")).pack(pady=100)
