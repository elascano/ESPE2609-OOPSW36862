import tkinter as tk
from tkinter import ttk, messagebox
from datetime import datetime, date
import re
from model.contact import Contact

def show_contacts(window):
    from view.frm_contacts_book import show_contacts_book

    window.config(menu="")
    for widget in window.winfo_children():
        widget.destroy()

    window.title("Add Contact")
    window.geometry("790x580")
    tk.Label(window, text="ADD CONTACT", font=("Arial", 16, "bold")).pack(pady=20)

    form = tk.Frame(window)
    form.pack(padx=15, pady=10)
    left = tk.Frame(form)
    left.grid(row=0, column=0, padx=15, sticky="n")
    right = tk.Frame(form)
    right.grid(row=0, column=1, padx=15, sticky="n")

    fields = {}
    field_names = ["ID:", "Full Name:", "Email:", "Cell Phone Number:", "Instagram:", "Facebook:"]

    for i, name in enumerate(field_names):
        tk.Label(left, text=name).grid(row=i, column=0, sticky="e", padx=8, pady=8)
        entry = tk.Entry(left, width=25)
        entry.grid(row=i, column=1, pady=8)
        fields[name] = entry

    known = tk.BooleanVar()
    tk.Label(left, text="Known:").grid(row=6, column=0, sticky="e", padx=8, pady=8)
    tk.Checkbutton(left, text="Yes", variable=known).grid(row=6, column=1, sticky="w")

    tk.Label(right, text="Type:").grid(row=0, column=0, sticky="e", padx=8, pady=8)
    contact_type = ttk.Combobox(right, width=19, state="readonly",
                                values=["Friend", "Family", "Job Mate", "Team Mate", "High School", ""])
    contact_type.grid(row=0, column=1, pady=8)
    contact_type.current(0)

    tk.Label(right, text="Gender:").grid(row=1, column=0, sticky="e", padx=8, pady=8)
    gender = ttk.Combobox(right, width=19, state="readonly", values=["M", "F"])
    gender.grid(row=1, column=1, pady=8)
    gender.current(0)

    tk.Label(right, text="Hobbies:").grid(row=2, column=0, sticky="ne", padx=8, pady=8)
    hobbies_list = tk.Listbox(right, width=22, height=8, selectmode=tk.MULTIPLE, exportselection=False)
    hobbies_list.grid(row=2, column=1, pady=8)

    for hobby in ["Play the guitar", "Watch movies", "Play soccer", "Play Basketball",
                  "Reading", "Cooking", "Swimming", ""]:
        hobbies_list.insert(tk.END, hobby)

    tk.Label(right, text="Birth Date:").grid(row=3, column=0, sticky="e", padx=8, pady=8)
    birth_date_entry = tk.Entry(right, width=23)
    birth_date_entry.grid(row=3, column=1, pady=8)

    tk.Label(right, text="Comments:").grid(row=4, column=0, sticky="ne", padx=8, pady=8)
    comments = tk.Text(right, width=22, height=5)
    comments.grid(row=4, column=1, pady=8)

    def save_contact():
        id_text = fields["ID:"].get().strip()
        full_name = fields["Full Name:"].get().strip()
        email = fields["Email:"].get().strip()
        phone = fields["Cell Phone Number:"].get().strip()
        date_text = birth_date_entry.get().strip()

        try:
            contact_id = int(id_text)
            if contact_id <= 0:
                raise ValueError()
        except ValueError:
            messagebox.showerror("Invalid ID", "Enter a valid positive ID.")
            fields["ID:"].focus_set()
            return

        if len(full_name) < 2 or not all(c.isalpha() or c == " " for c in full_name):
            messagebox.showerror("Invalid Name", "Enter a valid full name without numbers.")
            fields["Full Name:"].focus_set()
            return

        if not re.fullmatch(r"[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}", email):
            messagebox.showerror("Invalid Email", "Enter a valid email address.")
            fields["Email:"].focus_set()
            return

        if not re.fullmatch(r"09[0-9]{8}", phone):
            messagebox.showerror("Invalid Phone", "Phone number must have 10 digits and start with 09.")
            fields["Cell Phone Number:"].focus_set()
            return

        try:
            if not re.fullmatch(r"[0-9]{2}/[0-9]{2}/[0-9]{4}", date_text):
                raise ValueError()

            birth_date = datetime.strptime(date_text, "%d/%m/%Y").date()

            if birth_date > date.today():
                messagebox.showerror("Invalid Date", "Birth date cannot be in the future.")
                birth_date_entry.focus_set()
                return
        except ValueError:
            messagebox.showerror("Invalid Date", "Invalid birth date. Use dd/MM/yyyy.")
            birth_date_entry.focus_set()
            return

        selected_hobbies = [hobbies_list.get(i) for i in hobbies_list.curselection()]

        contact = Contact(
            contact_id, full_name, email, phone,
            fields["Instagram:"].get().strip(),
            fields["Facebook:"].get().strip(),
            known.get(), contact_type.get(), gender.get(), selected_hobbies,
            birth_date, comments.get("1.0", tk.END).strip()
        )

        messagebox.showinfo("Contact Details", str(contact))
        show_contacts_book(window)

    buttons = tk.Frame(window)
    buttons.pack(pady=15)
    tk.Button(buttons, text="Save", width=12, command=save_contact).grid(row=0, column=0, padx=35)
    tk.Button(buttons, text="Cancel", width=12,
              command=lambda: show_contacts_book(window)).grid(row=0, column=1, padx=35)
