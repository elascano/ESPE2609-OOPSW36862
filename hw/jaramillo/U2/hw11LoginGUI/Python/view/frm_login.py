import tkinter as tk
from tkinter import ttk, messagebox

def show_login(window):
    from view.contacts_splash_screen import show_splash
    from view.frm_contacts_book import show_contacts_book

    window.config(menu="")
    for widget in window.winfo_children():
        widget.destroy()

    window.title("Login to Contacts")
    window.geometry("460x340")

    tk.Label(window, text="LOGIN TO CONTACTS", font=("Arial", 16, "bold")).pack(pady=25)
    frame = tk.Frame(window)
    frame.pack(pady=10)

    tk.Label(frame, text="User Name:").grid(row=0, column=0, sticky="e", padx=8, pady=10)
    user_name = tk.Entry(frame, width=25)
    user_name.grid(row=0, column=1, pady=10)

    tk.Label(frame, text="Password:").grid(row=1, column=0, sticky="e", padx=8, pady=10)
    password = tk.Entry(frame, show="*", width=25)
    password.grid(row=1, column=1, pady=10)

    tk.Label(frame, text="Type:").grid(row=2, column=0, sticky="e", padx=8, pady=10)
    user_type = ttk.Combobox(frame, values=["Manager", "Friend"], state="readonly", width=22)
    user_type.grid(row=2, column=1, pady=10)
    user_type.current(0)

    def login():
        if user_name.get() == "Julian" and password.get() == "Jaramillo":
            show_contacts_book(window)
        else:
            messagebox.showerror("Login Error", "Invalid username or password")
            password.delete(0, tk.END)
            user_name.focus_set()

    buttons = tk.Frame(window)
    buttons.pack(pady=15)
    tk.Button(buttons, text="Login", width=12, command=login).grid(row=0, column=0, padx=15)
    tk.Button(buttons, text="Cancel", width=12,
              command=lambda: show_splash(window)).grid(row=0, column=1, padx=15)

    password.bind("<Return>", lambda event: login())
    user_name.focus_set()
