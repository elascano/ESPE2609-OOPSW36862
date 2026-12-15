import sys
import os
import tkinter as tk
from tkinter import ttk, messagebox

sys.path.append(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
from model.contact import Contact


class FrmContacts(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("ContactsBook")
        self.geometry("680x540")
        self.resizable(False, False)
        self.init_components()

    def init_components(self):
        # pnlTitle
        pnl_title = tk.Frame(self, pady=20)
        pnl_title.pack(fill="x")
        tk.Label(pnl_title, text="CONTACT", font=("Segoe UI", 12, "bold")).pack()

        # pnlData
        pnl_data = tk.Frame(self, padx=25, pady=10)
        pnl_data.pack(fill="both", expand=True)

        # --- Columna Izquierda ---
        tk.Label(pnl_data, text="id:").grid(row=0, column=0, sticky="e", padx=5, pady=6)
        self.txt_id = tk.Entry(pnl_data, width=10)
        self.txt_id.grid(row=0, column=1, sticky="w", pady=6)

        tk.Label(pnl_data, text="Full Name:").grid(row=1, column=0, sticky="e", padx=5, pady=6)
        self.txt_full_name = tk.Entry(pnl_data, width=28)
        self.txt_full_name.grid(row=1, column=1, sticky="w", pady=6)

        tk.Label(pnl_data, text="E-mail:").grid(row=2, column=0, sticky="e", padx=5, pady=6)
        self.txt_email = tk.Entry(pnl_data, width=28)
        self.txt_email.grid(row=2, column=1, sticky="w", pady=6)

        tk.Label(pnl_data, text="Cell Phone Number:").grid(row=3, column=0, sticky="e", padx=5, pady=6)
        self.txt_cell_phone = tk.Entry(pnl_data, width=28)
        self.txt_cell_phone.grid(row=3, column=1, sticky="w", pady=6)

        tk.Label(pnl_data, text="Instagram:").grid(row=4, column=0, sticky="e", padx=5, pady=6)
        self.txt_instagram = tk.Entry(pnl_data, width=28)
        self.txt_instagram.grid(row=4, column=1, sticky="w", pady=6)

        tk.Label(pnl_data, text="Facebook:").grid(row=5, column=0, sticky="e", padx=5, pady=6)
        self.txt_facebook = tk.Entry(pnl_data, width=28)
        self.txt_facebook.grid(row=5, column=1, sticky="w", pady=6)

        tk.Label(pnl_data, text="Known:").grid(row=6, column=0, sticky="e", padx=5, pady=6)
        self.known_var = tk.BooleanVar()
        self.chk_known = tk.Checkbutton(pnl_data, text="Yes", variable=self.known_var)
        self.chk_known.grid(row=6, column=1, sticky="w", pady=6)

        # --- Columna Derecha ---
        tk.Label(pnl_data, text="Type:").grid(row=0, column=2, sticky="e", padx=(30, 5), pady=6)
        self.cmb_type = ttk.Combobox(
            pnl_data,
            values=["Friend", "Family", "Job Mate", "Team Mate", "High School", "Gym"],
            state="readonly",
            width=18,
        )
        self.cmb_type.current(0)
        self.cmb_type.grid(row=0, column=3, sticky="w", pady=6)

        tk.Label(pnl_data, text="Gender:").grid(row=1, column=2, sticky="e", padx=(30, 5), pady=6)
        self.cmb_gender = ttk.Combobox(pnl_data, values=["Male", "Female"], state="readonly", width=18)
        self.cmb_gender.current(0)
        self.cmb_gender.grid(row=1, column=3, sticky="w", pady=6)

        tk.Label(pnl_data, text="Hobbies:").grid(row=2, column=2, sticky="ne", padx=(30, 5), pady=6)
        hobbies_list = [
            "Play the Guitar",
            "Watch movies",
            "Play Soccer",
            "Play Basketball",
            "Cooking",
            "Reading",
            "Running",
            "Swimming",
        ]
        self.lst_hobbies = tk.Listbox(pnl_data, selectmode=tk.MULTIPLE, height=7, width=22, exportselection=False)
        for hobby in hobbies_list:
            self.lst_hobbies.insert(tk.END, hobby)
        self.lst_hobbies.grid(row=2, column=3, rowspan=4, sticky="w", pady=6)

        tk.Label(pnl_data, text="BirthDate:").grid(row=6, column=2, sticky="e", padx=(30, 5), pady=6)
        self.txt_birth_date = tk.Entry(pnl_data, width=22)
        self.txt_birth_date.grid(row=6, column=3, sticky="w", pady=6)

        tk.Label(pnl_data, text="Comments:").grid(row=7, column=2, sticky="ne", padx=(30, 5), pady=6)
        self.txt_comments = tk.Text(pnl_data, width=25, height=4)
        self.txt_comments.grid(row=7, column=3, sticky="w", pady=6)

        # pnlButtons
        pnl_buttons = tk.Frame(self, pady=15)
        pnl_buttons.pack(fill="x")
        tk.Button(pnl_buttons, text="Save / Preview", command=self.save_contact).pack()

    def save_contact(self):
        try:
            selected_hobbies = [self.lst_hobbies.get(i) for i in self.lst_hobbies.curselection()]
            gender_char = "M" if self.cmb_gender.get() == "Male" else "F"
            contact = Contact(
                id=int(self.txt_id.get() or 0),
                full_name=self.txt_full_name.get(),
                email=self.txt_email.get(),
                cell_phone_number=self.txt_cell_phone.get(),
                instagram=self.txt_instagram.get(),
                facebook=self.txt_facebook.get(),
                is_known=self.known_var.get(),
                contact_type=self.cmb_type.get(),
                gender=gender_char,
                hobbies=selected_hobbies,
                birth_date=self.txt_birth_date.get(),
                comments=self.txt_comments.get("1.0", tk.END).strip(),
            )
            messagebox.showinfo("Contact Created", str(contact))
        except ValueError:
            messagebox.showerror("Error", "El campo 'id' debe ser un número entero.")


if __name__ == "__main__":
    app = FrmContacts()
    app.mainloop()