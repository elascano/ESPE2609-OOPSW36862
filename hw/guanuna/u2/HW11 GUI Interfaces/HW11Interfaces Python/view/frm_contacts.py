import tkinter as tk
from tkinter import messagebox, ttk
from datetime import datetime
import re
from model.contact import Contact

class FrmContacts(tk.Toplevel):
    def __init__(self, parent):
        super().__init__(parent)
        self.title("Add Contact")
        self.geometry("700x550")

        frame_datos = tk.LabelFrame(self, text="Contact Data", padx=10, pady=10)
        frame_datos.pack(padx=20, pady=10, fill="both", expand=True)

        frame_datos.columnconfigure(1, weight=1)
        frame_datos.columnconfigure(3, weight=1)

        # Columna Izquierda
        tk.Label(frame_datos, text="id:").grid(row=0, column=0, sticky="e")
        self.txt_id = tk.Entry(frame_datos)
        self.txt_id.grid(row=0, column=1, sticky="we", pady=2, padx=5)

        tk.Label(frame_datos, text="Full Name:").grid(row=1, column=0, sticky="e")
        self.txt_full_name = tk.Entry(frame_datos)
        self.txt_full_name.grid(row=1, column=1, sticky="we", pady=2, padx=5)

        tk.Label(frame_datos, text="Email:").grid(row=2, column=0, sticky="e")
        self.txt_email = tk.Entry(frame_datos)
        self.txt_email.grid(row=2, column=1, sticky="we", pady=2, padx=5)

        tk.Label(frame_datos, text="Cell Phone Number:").grid(row=3, column=0, sticky="e")
        self.txt_cellphone = tk.Entry(frame_datos)
        self.txt_cellphone.grid(row=3, column=1, sticky="we", pady=2, padx=5)

        tk.Label(frame_datos, text="Instagram:").grid(row=4, column=0, sticky="e")
        self.txt_instagram = tk.Entry(frame_datos)
        self.txt_instagram.grid(row=4, column=1, sticky="we", pady=2, padx=5)

        tk.Label(frame_datos, text="Facebook:").grid(row=5, column=0, sticky="e")
        self.txt_facebook = tk.Entry(frame_datos)
        self.txt_facebook.grid(row=5, column=1, sticky="we", pady=2, padx=5)

        tk.Label(frame_datos, text="Know:").grid(row=6, column=0, sticky="e")
        self.chk_is_known = tk.BooleanVar()
        tk.Checkbutton(frame_datos, text="Yes", variable=self.chk_is_known).grid(row=6, column=1, sticky="w", padx=5)

        # Columna Derecha
        tk.Label(frame_datos, text="Type:").grid(row=0, column=2, sticky="e")
        self.cmb_type = ttk.Combobox(frame_datos, values=["Friend", "Family", "Job Mate", "Gym Mate", "Highschool"])
        self.cmb_type.current(0)
        self.cmb_type.grid(row=0, column=3, sticky="w", pady=2, padx=5)

        tk.Label(frame_datos, text="Gender:").grid(row=1, column=2, sticky="e")
        self.cmb_gender = ttk.Combobox(frame_datos, values=["M", "F"])
        self.cmb_gender.current(0)
        self.cmb_gender.grid(row=1, column=3, sticky="w", pady=2, padx=5)

        tk.Label(frame_datos, text="Hobbies:").grid(row=2, column=2, sticky="ne")
        self.lst_hobbies = tk.Listbox(frame_datos, selectmode="multiple", height=5)
        hobbies = ["Pay the guitar", "Watch movies", "Play soccer", "Play Basketball", "Reading", "Cooking", "Swimming", "Running"]
        for h in hobbies:
            self.lst_hobbies.insert(tk.END, h)
        self.lst_hobbies.grid(row=2, column=3, sticky="w", pady=2, padx=5)

        tk.Label(frame_datos, text="Birth Date (dd/mm/yyyy):").grid(row=3, column=2, sticky="e")
        self.txt_birth_date = tk.Entry(frame_datos)
        self.txt_birth_date.grid(row=3, column=3, sticky="w", pady=2, padx=5)

        tk.Label(frame_datos, text="Comments:").grid(row=4, column=2, sticky="ne")
        self.txa_comments = tk.Text(frame_datos, height=4, width=25)
        self.txa_comments.grid(row=4, column=3, rowspan=3, sticky="w", pady=2, padx=5)

        # Botones
        frame_btn = tk.Frame(self)
        frame_btn.pack(pady=10)

        tk.Button(frame_btn, text="Save", width=10, command=self.save_contact, bg="lightgreen").pack(side=tk.LEFT, padx=10)
        tk.Button(frame_btn, text="Cancel", width=10, command=self.destroy, bg="lightcoral").pack(side=tk.LEFT, padx=10)

    def save_contact(self):
        # 1. Validar ID
        try:
            id_contact = int(self.txt_id.get().strip())
        except ValueError:
            messagebox.showerror("Error", "El ID debe ser un número entero.")
            return

        # 2. Validar Nombre
        full_name = self.txt_full_name.get().strip()
        if not re.match(r"^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$", full_name):
            messagebox.showerror("Error", "El nombre solo debe contener letras y espacios.")
            return

        # 3. Validar Email
        email = self.txt_email.get().strip()
        if not re.match(r"^[\w\-\.]+@([\w\-]+\.)+[\w\-]{2,4}$", email):
            messagebox.showerror("Error", "Ingrese un correo válido.")
            return

        # 4. Validar Celular
        cellphone = self.txt_cellphone.get().strip()
        if not re.match(r"^\d{10}$", cellphone):
            messagebox.showerror("Error", "El celular debe tener 10 dígitos.")
            return

        # 5. Validar Fecha
        fecha_str = self.txt_birth_date.get().strip()
        try:
            birth_date = datetime.strptime(fecha_str, "%d/%m/%Y")
        except ValueError:
            messagebox.showerror("Error", "Ingrese fecha válida (dd/mm/yyyy).")
            return

        # Recolectar datos restantes
        instagram = self.txt_instagram.get().strip()
        facebook = self.txt_facebook.get().strip()
        is_known = self.chk_is_known.get()
        type_contact = self.cmb_type.get()
        gender = self.cmb_gender.get()
        
        seleccion = self.lst_hobbies.curselection()
        hobbies = [self.lst_hobbies.get(i) for i in seleccion]
        
        comments = self.txa_comments.get("1.0", tk.END).strip()

        # Crear y mostrar el objeto
        contact = Contact(id_contact, full_name, email, cellphone, instagram, facebook, is_known, type_contact, gender, hobbies, birth_date, comments)
        messagebox.showinfo("Contact Saved", str(contact))
        self.destroy()