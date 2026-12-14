"""Ventana para agregar contactos."""

from __future__ import annotations

import tkinter as tk
from tkinter import messagebox, ttk

from model.contact import Contact
from utils import date_utils
from view.widgets import FieldHighlighter, FieldValidationGroup

HOBBIES = (
    "Pay the guitar",
    "Watch movies",
    "Play soccer",
    "Play Basketball",
    "Reading",
    "Cooking",
    "Swimming",
    "Running",
)


class ContactsView:
    """Formulario de contacto con validación en vivo y guardado en MongoDB."""

    def __init__(self, root: tk.Tk, context, user, on_logout) -> None:
        self._root = root
        self._context = context
        self._user = user
        self._on_logout = on_logout
        self._validator = context.contact_validator

        self._id_var = tk.StringVar()
        self._full_name_var = tk.StringVar()
        self._email_var = tk.StringVar()
        self._cell_phone_var = tk.StringVar()
        self._instagram_var = tk.StringVar()
        self._facebook_var = tk.StringVar()
        self._birth_date_var = tk.StringVar()
        self._is_known_var = tk.BooleanVar(value=False)
        self._type_var = tk.StringVar(value="Friend")
        self._gender_var = tk.StringVar(value="M")

        self._highlighter = FieldHighlighter()
        self._validation_group = FieldValidationGroup(self._highlighter)

        self._build()
        self._configure_validation()

    def _build(self) -> None:
        self._root.title("Contacts Book - ADD CONTACT")
        self._root.resizable(False, False)

        outer = tk.Frame(self._root, background="#f5f5f5", padx=18, pady=14)
        outer.pack(fill="both", expand=True)

        header = tk.Frame(outer, background="#f5f5f5")
        header.pack(fill="x", pady=(0, 10))

        tk.Label(
            header,
            text="ADD CONTACT",
            font=("Segoe UI", 14, "bold"),
            background="#f5f5f5",
            foreground="#1a237e",
        ).pack(side="left")

        tk.Label(
            header,
            text=f"Usuario: {self._user.username} ({self._user.role.value})",
            background="#f5f5f5",
            foreground="#555555",
        ).pack(side="right")

        form = tk.Frame(outer, background="#f5f5f5")
        form.pack()

        self._id_entry = self._add_entry(form, 0, 0, "id:", self._id_var)
        self._full_name_entry = self._add_entry(form, 0, 2, "Full Name:", self._full_name_var, width=34)

        self._email_entry = self._add_entry(form, 1, 0, "Email:", self._email_var)
        self._cell_phone_entry = self._add_entry(
            form, 1, 2, "Cell Phone Number:", self._cell_phone_var, width=34
        )

        self._instagram_entry = self._add_entry(form, 2, 0, "Instagram:", self._instagram_var)
        self._facebook_entry = self._add_entry(form, 2, 2, "Facebook:", self._facebook_var, width=34)

        tk.Label(
            form,
            text="Know:",
            background="#f5f5f5",
            anchor="e",
            width=16,
        ).grid(row=3, column=0, padx=(0, 8), pady=6, sticky="e")

        tk.Checkbutton(
            form,
            text="Yes",
            variable=self._is_known_var,
            background="#f5f5f5",
            activebackground="#f5f5f5",
        ).grid(row=3, column=1, pady=6, sticky="w")

        tk.Label(
            form,
            text="Type:",
            background="#f5f5f5",
            anchor="e",
            width=16,
        ).grid(row=3, column=2, padx=(0, 8), pady=6, sticky="e")

        self._type_combo = ttk.Combobox(
            form,
            textvariable=self._type_var,
            values=("Friend", "Family", "Job Mate", "Gym Mate", "Highschool"),
            state="readonly",
            width=30,
        )
        self._type_combo.grid(row=3, column=3, pady=6, sticky="ew")

        tk.Label(
            form,
            text="Gender:",
            background="#f5f5f5",
            anchor="e",
            width=16,
        ).grid(row=4, column=0, padx=(0, 8), pady=6, sticky="e")

        self._gender_combo = ttk.Combobox(
            form,
            textvariable=self._gender_var,
            values=("M", "F"),
            state="readonly",
            width=30,
        )
        self._gender_combo.grid(row=4, column=1, pady=6, sticky="ew")

        self._birth_date_entry = self._add_entry(
            form, 4, 2, "Birth Date:", self._birth_date_var, width=34
        )

        tk.Label(
            form,
            text="Hobbies:",
            background="#f5f5f5",
            anchor="ne",
            width=16,
        ).grid(row=5, column=0, padx=(0, 8), pady=6, sticky="ne")

        hobbies_frame = tk.Frame(form, background="#f5f5f5")
        hobbies_frame.grid(row=5, column=1, columnspan=3, pady=6, sticky="ew")

        self._hobbies_listbox = tk.Listbox(
            hobbies_frame,
            selectmode="multiple",
            height=5,
            width=58,
            exportselection=False,
            relief="solid",
            borderwidth=1,
            highlightthickness=1,
            highlightbackground="#b0b0b0",
            highlightcolor="#1976d2",
        )
        for hobby in HOBBIES:
            self._hobbies_listbox.insert(tk.END, hobby)
        self._hobbies_listbox.pack(side="left", fill="both", expand=True)

        hobbies_scroll = ttk.Scrollbar(
            hobbies_frame,
            orient="vertical",
            command=self._hobbies_listbox.yview,
        )
        hobbies_scroll.pack(side="right", fill="y")
        self._hobbies_listbox.configure(yscrollcommand=hobbies_scroll.set)

        tk.Label(
            form,
            text="Comments:",
            background="#f5f5f5",
            anchor="ne",
            width=16,
        ).grid(row=6, column=0, padx=(0, 8), pady=6, sticky="ne")

        comments_frame = tk.Frame(form, background="#f5f5f5")
        comments_frame.grid(row=6, column=1, columnspan=3, pady=6, sticky="ew")

        self._comments_text = tk.Text(
            comments_frame,
            height=5,
            width=58,
            wrap="word",
            relief="solid",
            borderwidth=1,
            highlightthickness=1,
            highlightbackground="#b0b0b0",
            highlightcolor="#1976d2",
        )
        self._comments_text.pack(side="left", fill="both", expand=True)

        comments_scroll = ttk.Scrollbar(
            comments_frame,
            orient="vertical",
            command=self._comments_text.yview,
        )
        comments_scroll.pack(side="right", fill="y")
        self._comments_text.configure(yscrollcommand=comments_scroll.set)

        buttons = tk.Frame(outer, background="#f5f5f5")
        buttons.pack(pady=(16, 6))

        tk.Button(
            buttons,
            text="Save",
            command=self._save,
            background="#2e7d32",
            foreground="white",
            activebackground="#1b5e20",
            activeforeground="white",
            relief="flat",
            padx=24,
            pady=4,
            cursor="hand2",
        ).pack(side="left", padx=5)

        tk.Button(
            buttons,
            text="Clear",
            command=self._clear_form,
            background="#e0e0e0",
            foreground="#212121",
            activebackground="#bdbdbd",
            relief="flat",
            padx=20,
            pady=4,
            cursor="hand2",
        ).pack(side="left", padx=5)

        tk.Button(
            buttons,
            text="Logout",
            command=self._logout,
            background="#e0e0e0",
            foreground="#212121",
            activebackground="#bdbdbd",
            relief="flat",
            padx=20,
            pady=4,
            cursor="hand2",
        ).pack(side="left", padx=5)

        self._status_var = tk.StringVar()
        self._status_label = tk.Label(
            outer,
            textvariable=self._status_var,
            background="#f5f5f5",
            foreground="#c62828",
            wraplength=680,
            justify="left",
        )
        self._status_label.pack(pady=(4, 0))

        self._id_entry.focus_set()

    def _add_entry(
        self,
        parent: tk.Widget,
        row: int,
        column: int,
        label_text: str,
        variable: tk.StringVar,
        width: int = 30,
    ) -> tk.Entry:
        tk.Label(
            parent,
            text=label_text,
            background="#f5f5f5",
            anchor="e",
            width=16,
        ).grid(row=row, column=column, padx=(0, 8), pady=6, sticky="e")

        entry = tk.Entry(
            parent,
            textvariable=variable,
            width=width,
            relief="solid",
            borderwidth=1,
            highlightthickness=1,
            highlightbackground="#b0b0b0",
            highlightcolor="#1976d2",
        )
        entry.grid(row=row, column=column + 1, pady=6, sticky="ew")
        return entry

    def _configure_validation(self) -> None:
        self._validation_group.add(
            self._id_entry,
            "id",
            self._validator.validate_id_text,
            hint="ID numérico mayor que cero y no repetido.",
        )
        self._validation_group.add(
            self._full_name_entry,
            "fullName",
            self._validator.validate_full_name,
            hint="Nombre completo, por ejemplo Cristopher Guañuna.",
        )
        self._validation_group.add(
            self._email_entry,
            "email",
            self._validator.validate_email,
            hint="Correo válido, por ejemplo nombre@dominio.com.",
        )
        self._validation_group.add(
            self._cell_phone_entry,
            "cellPhoneNumber",
            self._validator.validate_cell_phone,
            hint="Entre 7 y 15 dígitos. Puede iniciar con +.",
        )
        self._validation_group.add(
            self._instagram_entry,
            "instagram",
            self._validator.validate_instagram,
            hint="Usuario de Instagram; puede llevar @.",
        )
        self._validation_group.add(
            self._facebook_entry,
            "facebook",
            self._validator.validate_facebook,
            hint="Usuario o URL de Facebook.",
        )
        self._validation_group.add(
            self._birth_date_entry,
            "birthDate",
            self._validator.validate_birth_date,
            hint="Formato dd/MM/yyyy. Ejemplo: 15/05/2004.",
        )
        self._validation_group.add(
            self._comments_text,
            "comments",
            self._validator.validate_comments,
            getter=lambda: self._comments_text.get("1.0", "end-1c"),
            hint="Máximo 500 caracteres.",
        )

    def _save(self) -> None:
        self._status_var.set("")

        id_text = self._id_var.get().strip()
        id_value = int(id_text) if id_text.isdigit() else 0
        birth_date_text = self._birth_date_var.get().strip()
        selected_hobbies = [
            self._hobbies_listbox.get(index)
            for index in self._hobbies_listbox.curselection()
        ]

        contact = Contact(
            id=id_value,
            full_name=self._full_name_var.get().strip(),
            email=self._email_var.get().strip(),
            cell_phone_number=self._cell_phone_var.get().strip(),
            instagram=self._instagram_var.get().strip(),
            facebook=self._facebook_var.get().strip(),
            is_known=self._is_known_var.get(),
            type=self._type_var.get(),
            gender=self._gender_var.get(),
            hobbies=selected_hobbies,
            birth_date=date_utils.parse_birth_date(birth_date_text),
            comments=self._comments_text.get("1.0", "end-1c").strip(),
        )

        result = self._context.contact_controller.save(
            contact,
            birth_date_text=birth_date_text,
            id_text=id_text,
        )
        self._validation_group.apply(result.validation)

        if result.success:
            messagebox.showinfo(
                "Contacto guardado",
                f"{result.message}\n\n{contact.to_display_text()}",
            )
            self._clear_form()
            return

        message = result.message
        if not result.validation.is_valid():
            message += "\n\n" + result.validation.get_summary()
            self._status_var.set(message)
            messagebox.showwarning("Validación de datos", message)
        else:
            self._status_var.set(message)
            messagebox.showerror("Error de conexión", message)

    def _clear_form(self) -> None:
        self._id_var.set("")
        self._full_name_var.set("")
        self._email_var.set("")
        self._cell_phone_var.set("")
        self._instagram_var.set("")
        self._facebook_var.set("")
        self._birth_date_var.set("")
        self._is_known_var.set(False)
        self._type_var.set("Friend")
        self._gender_var.set("M")
        self._hobbies_listbox.selection_clear(0, tk.END)
        self._comments_text.delete("1.0", tk.END)
        self._validation_group.clear_all()
        self._status_var.set("")
        self._id_entry.focus_set()

    def _logout(self) -> None:
        self._on_logout()
