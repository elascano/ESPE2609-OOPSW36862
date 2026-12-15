import tkinter as tk
from tkinter import ttk, messagebox
from model.contact import Contact


class FrmContacts(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("ContactsBook")
        self.geometry("680x580")
        self.resizable(False, False)
        self.init_components()

    def init_components(self):
        # ==========================================
        # PANEL TÍTULO (pnlTitle)
        # ==========================================
        self.pnl_title = tk.Frame(self, pady=20)
        self.pnl_title.pack(fill=tk.X)

        lbl_title = tk.Label(self.pnl_title, text="CONTACT", font=("Segoe UI", 12))
        lbl_title.pack()

        # ==========================================
        # PANEL DATOS (pnlData)
        # ==========================================
        self.pnl_data = tk.Frame(self, padx=25, pady=10)
        self.pnl_data.pack(fill=tk.BOTH, expand=True)

        # --- COLUMNA IZQUIERDA ---
        # Fila 0: id
        tk.Label(self.pnl_data, text="id:").grid(row=0, column=0, sticky="e", padx=5, pady=8)
        self.txt_id = tk.Entry(self.pnl_data, width=10)
        self.txt_id.grid(row=0, column=1, sticky="w", padx=5, pady=8)

        # Fila 1: Full Name
        tk.Label(self.pnl_data, text="Full Name:").grid(row=1, column=0, sticky="e", padx=5, pady=8)
        self.txt_full_name = tk.Entry(self.pnl_data, width=28)
        self.txt_full_name.grid(row=1, column=1, sticky="w", padx=5, pady=8)

        # Fila 2: E-mail
        tk.Label(self.pnl_data, text="E-mail:").grid(row=2, column=0, sticky="e", padx=5, pady=8)
        self.txt_email = tk.Entry(self.pnl_data, width=28)
        self.txt_email.grid(row=2, column=1, sticky="w", padx=5, pady=8)

        # Fila 3: Cell Phone Number
        tk.Label(self.pnl_data, text="Cell Phone Number:").grid(row=3, column=0, sticky="e", padx=5, pady=8)
        self.txt_cell_phone = tk.Entry(self.pnl_data, width=28)
        self.txt_cell_phone.grid(row=3, column=1, sticky="w", padx=5, pady=8)

        # Fila 4: Instagram
        tk.Label(self.pnl_data, text="Instagram:").grid(row=4, column=0, sticky="e", padx=5, pady=8)
        self.txt_instagram = tk.Entry(self.pnl_data, width=26)
        self.txt_instagram.grid(row=4, column=1, sticky="w", padx=5, pady=8)

        # Fila 5: Facebook
        tk.Label(self.pnl_data, text="Facebook:").grid(row=5, column=0, sticky="e", padx=5, pady=8)
        self.txt_facebook = tk.Entry(self.pnl_data, width=26)
        self.txt_facebook.grid(row=5, column=1, sticky="w", padx=5, pady=8)

        # Fila 6: Known (Checkbox)
        tk.Label(self.pnl_data, text="Known:").grid(row=6, column=0, sticky="e", padx=5, pady=8)
        self.chk_known_var = tk.BooleanVar()
        self.chk_known = tk.Checkbutton(self.pnl_data, text="Yes", variable=self.chk_known_var)
        self.chk_known.grid(row=6, column=1, sticky="w", padx=5, pady=8)

        # --- COLUMNA DERECHA ---
        # Fila 0: Type
        tk.Label(self.pnl_data, text="Type:").grid(row=0, column=2, sticky="e", padx=(30, 5), pady=8)
        self.cmb_type_of_contact = ttk.Combobox(
            self.pnl_data,
            values=["Friend", "Family", "Job Mate", "Team Mate", "High School", "Gym"],
            state="readonly",
            width=15,
        )
        self.cmb_type_of_contact.current(0)
        self.cmb_type_of_contact.grid(row=0, column=3, sticky="w", padx=5, pady=8)

        # Fila 1: Gender
        tk.Label(self.pnl_data, text="Gender:").grid(row=1, column=2, sticky="e", padx=(30, 5), pady=8)
        self.cmb_gender = ttk.Combobox(
            self.pnl_data,
            values=["Male", "Female"],
            state="readonly",
            width=15,
        )
        self.cmb_gender.current(0)
        self.cmb_gender.grid(row=1, column=3, sticky="w", padx=5, pady=8)

        # Filas 2 a 5: Hobbies (Listbox múltiple con Scrollbar)
        tk.Label(self.pnl_data, text="Hobbies:").grid(row=3, column=2, sticky="e", padx=(30, 5), pady=8)
        hobbies_frame = tk.Frame(self.pnl_data)
        hobbies_frame.grid(row=2, column=3, rowspan=4, sticky="w", padx=5, pady=8)

        scrollbar_hobbies = tk.Scrollbar(hobbies_frame, orient=tk.VERTICAL)
        self.lst_hobbies = tk.Listbox(
            hobbies_frame,
            selectmode=tk.MULTIPLE,
            height=8,
            width=22,
            yscrollcommand=scrollbar_hobbies.set,
            exportselection=False,
        )
        hobbies_items = [
            "Play the Guitar",
            "Watch movies",
            "Play Soccer",
            "Play Basketball",
            "Cooking",
            "Reading",
            "Running",
            "Swimming",
        ]
        for item in hobbies_items:
            self.lst_hobbies.insert(tk.END, item)

        scrollbar_hobbies.config(command=self.lst_hobbies.yview)
        self.lst_hobbies.pack(side=tk.LEFT, fill=tk.Y)
        scrollbar_hobbies.pack(side=tk.RIGHT, fill=tk.Y)

        # Fila 6: BirthDate
        tk.Label(self.pnl_data, text="BirthDate:").grid(row=6, column=2, sticky="e", padx=(30, 5), pady=8)
        self.txt_birth_date = tk.Entry(self.pnl_data, width=22)
        self.txt_birth_date.grid(row=6, column=3, sticky="w", padx=5, pady=8)

        # Fila 7: Comments (TextArea con Scrollbar)
        tk.Label(self.pnl_data, text="Comments").grid(row=7, column=2, sticky="se", padx=(30, 5), pady=8)
        comments_frame = tk.Frame(self.pnl_data)
        comments_frame.grid(row=7, column=3, sticky="w", padx=5, pady=8)

        scrollbar_comments = tk.Scrollbar(comments_frame, orient=tk.VERTICAL)
        self.txt_comments = tk.Text(
            comments_frame,
            width=24,
            height=5,
            yscrollcommand=scrollbar_comments.set,
        )
        scrollbar_comments.config(command=self.txt_comments.yview)
        self.txt_comments.pack(side=tk.LEFT, fill=tk.BOTH)
        scrollbar_comments.pack(side=tk.RIGHT, fill=tk.Y)

        # ==========================================
        # PANEL BOTONES (pnlButtons)
        # ==========================================
        self.pnl_buttons = tk.Frame(self, pady=15)
        self.pnl_buttons.pack(fill=tk.X)

        buttons_container = tk.Frame(self.pnl_buttons)
        buttons_container.pack()

        self.btn_save = tk.Button(
            buttons_container,
            text="Save",
            width=12,
            command=self.btn_save_action,
        )
        self.btn_save.pack(side=tk.LEFT, padx=15)

        self.btn_cancel = tk.Button(
            buttons_container,
            text="Cancel",
            width=12,
            command=self.btn_cancel_action,
        )
        self.btn_cancel.pack(side=tk.LEFT, padx=15)

    def btn_save_action(self):
        try:
            contact_id = int(self.txt_id.get()) if self.txt_id.get().strip() else 0
            selected_indices = self.lst_hobbies.curselection()
            hobbies = [self.lst_hobbies.get(i) for i in selected_indices]

            contact = Contact(
                id=contact_id,
                full_name=self.txt_full_name.get(),
                email=self.txt_email.get(),
                cell_phone_number=self.txt_cell_phone.get(),
                instagram=self.txt_instagram.get(),
                facebook=self.txt_facebook.get(),
                is_known=self.chk_known_var.get(),
                type=self.cmb_type_of_contact.get(),
                gender=self.cmb_gender.get(),
                hobbies=hobbies,
                birth_date=self.txt_birth_date.get(),
                comments=self.txt_comments.get("1.0", tk.END).strip(),
            )
            print(contact)
            messagebox.showinfo("Contact Saved", f"Contact saved successfully:\n\n{contact}")
        except ValueError:
            messagebox.showerror("Error", "The ID must be a valid integer number.")

    def btn_cancel_action(self):
        self.txt_id.delete(0, tk.END)
        self.txt_full_name.delete(0, tk.END)
        self.txt_email.delete(0, tk.END)
        self.txt_cell_phone.delete(0, tk.END)
        self.txt_instagram.delete(0, tk.END)
        self.txt_facebook.delete(0, tk.END)
        self.chk_known_var.set(False)
        self.cmb_type_of_contact.current(0)
        self.cmb_gender.current(0)
        self.lst_hobbies.selection_clear(0, tk.END)
        self.txt_birth_date.delete(0, tk.END)
        self.txt_comments.delete("1.0", tk.END)
