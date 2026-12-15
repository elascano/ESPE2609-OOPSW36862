# Formulario ADD CONTACT hecho con Tkinter
# @author Andrés Pachacama, ByteWorks, @ESPE
import tkinter as tk
from tkinter import messagebox, ttk

from model.contact import Contact
from utils.contact_validator import ContactValidator
from utils.input_filter import InputFilter

INVALID_COLOR = "#d32f2f"
VALID_COLOR = "#2e7d32"
DEFAULT_COLOR = "#b0b0b0"

CONTACT_TYPES = ["Friend", "Gym", "High School", "Job"]
GENDERS = ["F", "M"]
HOBBIES = ["The guitar", "The listen to music", "The basketball", "The soccer"]


class FrmContacts:

    def __init__(self, root: tk.Tk):
        self.root = root
        self.root.title("Contacts Book")
        self.root.resizable(False, False)
        self._build_title()
        self._build_data_panel()
        self._build_buttons()
        self._configure_validations()

    # ------------------------------------------------------------------
    # Construcción de la ventana
    # ------------------------------------------------------------------

    def _build_title(self):
        title = tk.Label(self.root, text="ADD CONTACT", font=("Segoe UI", 16, "bold"))
        title.pack(pady=(15, 5))

    def _build_data_panel(self):
        panel = tk.Frame(self.root, padx=20, pady=10)
        panel.pack()

        self.txt_id = self._add_entry(panel, 0, "id:")
        self.txt_full_name = self._add_entry(panel, 1, "Full Name:")
        self.txt_email = self._add_entry(panel, 2, "Email:")
        self.txt_cell_phone_number = self._add_entry(panel, 3, "Cell Phone Number:")
        self.txt_instagram = self._add_entry(panel, 4, "Instagram:")
        self.txt_facebook = self._add_entry(panel, 5, "Facebook:")

        self._add_label(panel, 6, "Know:")
        self.is_know = tk.BooleanVar(value=False)
        tk.Checkbutton(panel, text="Yes", variable=self.is_know).grid(row=6, column=1, sticky="w")

        self._add_label(panel, 7, "Type:")
        self.cmb_type = ttk.Combobox(panel, values=CONTACT_TYPES, state="readonly", width=27)
        self.cmb_type.current(0)
        self.cmb_type.grid(row=7, column=1, sticky="w", pady=4)

        self._add_label(panel, 8, "Gender:")
        self.cmb_gender = ttk.Combobox(panel, values=GENDERS, state="readonly", width=5)
        self.cmb_gender.current(0)
        self.cmb_gender.grid(row=8, column=1, sticky="w", pady=4)

        self._add_label(panel, 9, "Hobbies:")
        self.lst_hobbies = tk.Listbox(panel, selectmode=tk.MULTIPLE, height=len(HOBBIES),
                                      exportselection=False, width=30)
        for hobby in HOBBIES:
            self.lst_hobbies.insert(tk.END, hobby)
        self.lst_hobbies.grid(row=9, column=1, sticky="w", pady=4)

        self.txt_date = self._add_entry(panel, 10, "Birth Day:")
        tk.Label(panel, text="dd/MM/aaaa", fg="gray").grid(row=10, column=2, sticky="w", padx=5)

        self._add_label(panel, 11, "Comments:")
        self.txta_comments = tk.Text(panel, width=30, height=4)
        self.txta_comments.grid(row=11, column=1, sticky="w", pady=4)

    def _build_buttons(self):
        buttons = tk.Frame(self.root, pady=10)
        buttons.pack()
        tk.Button(buttons, text="SAVE", width=12, command=self._save).pack(side=tk.LEFT, padx=10)
        tk.Button(buttons, text="CANCEL", width=12, command=self._cancel).pack(side=tk.LEFT, padx=10)

    def _add_label(self, panel, row: int, text: str):
        tk.Label(panel, text=text).grid(row=row, column=0, sticky="w", pady=4, padx=(0, 10))

    def _add_entry(self, panel, row: int, text: str) -> tk.Entry:
        self._add_label(panel, row, text)
        entry = tk.Entry(panel, width=32, highlightthickness=2,
                         highlightbackground=DEFAULT_COLOR, highlightcolor=DEFAULT_COLOR)
        entry.grid(row=row, column=1, sticky="w", pady=4)
        return entry

    # ------------------------------------------------------------------
    # Configuración de los campos (se ejecuta una sola vez)
    # ------------------------------------------------------------------

    def _configure_validations(self):
        InputFilter.digits_only(ContactValidator.ID_MAX_LENGTH).apply_to(self.txt_id)
        InputFilter.letters_and_spaces(ContactValidator.NAME_MAX_LENGTH).apply_to(self.txt_full_name)
        InputFilter.digits_only(ContactValidator.PHONE_LENGTH).apply_to(self.txt_cell_phone_number)
        self._install_date_mask()
        self._validate_on_focus_out(self.txt_email, self._validate_email)
        self._validate_on_focus_out(self.txt_date, self._validate_birth_date)

    def _install_date_mask(self):
        """Solo deja escribir dígitos y pone las barras automáticamente: 01012000 -> 01/01/2000."""
        def apply_mask(event):
            if event.keysym in ("BackSpace", "Delete", "Left", "Right", "Tab"):
                return
            digits = "".join(character for character in self.txt_date.get() if character.isdigit())[:8]
            masked = digits[:2] + ("/" + digits[2:4] if len(digits) > 2 else "") \
                + ("/" + digits[4:] if len(digits) > 4 else "")
            self.txt_date.delete(0, tk.END)
            self.txt_date.insert(0, masked)

        self.txt_date.bind("<KeyRelease>", apply_mask)

    def _validate_on_focus_out(self, entry: tk.Entry, validation):
        """Al salir del campo solo se pinta el borde; el mensaje completo sale al presionar SAVE."""
        def on_focus_out(_event):
            if any(character.isalnum() for character in entry.get()):
                validation()

        entry.bind("<FocusOut>", on_focus_out)

    # ------------------------------------------------------------------
    # Validaciones: cada método pinta el borde y devuelve el error, si hay
    # ------------------------------------------------------------------

    def _validate_form(self) -> list[str]:
        results = [self._validate_id(), self._validate_full_name(), self._validate_email(),
                   self._validate_cell_phone(), self._validate_birth_date()]
        return [error for error in results if error is not None]

    def _validate_id(self):
        id = self.txt_id.get().strip()
        if not id:
            return self._mark_invalid(self.txt_id, "El campo id es obligatorio.")
        if not ContactValidator.is_valid_id(id):
            return self._mark_invalid(self.txt_id, "El id debe ser un número mayor que 0.")
        return self._mark_valid(self.txt_id)

    def _validate_full_name(self):
        full_name = self.txt_full_name.get().strip()
        if not full_name:
            return self._mark_invalid(self.txt_full_name, "El campo Full Name es obligatorio.")
        if not ContactValidator.is_valid_name(full_name):
            return self._mark_invalid(self.txt_full_name,
                                      "Full Name solo admite letras y un único espacio entre palabras.")
        return self._mark_valid(self.txt_full_name)

    def _validate_email(self):
        email = self.txt_email.get().strip()
        if not email:
            return self._mark_invalid(self.txt_email, "El campo Email es obligatorio.")
        if not ContactValidator.is_valid_email(email):
            return self._mark_invalid(self.txt_email, f'El Email "{email}" no tiene un formato válido '
                                                      "(ejemplo: usuario@espe.edu.ec).")
        return self._mark_valid(self.txt_email)

    def _validate_cell_phone(self):
        phone = self.txt_cell_phone_number.get().strip()
        if not phone:
            return self._mark_invalid(self.txt_cell_phone_number, "El campo Cell Phone Number es obligatorio.")
        if not ContactValidator.is_valid_phone(phone):
            return self._mark_invalid(self.txt_cell_phone_number,
                                      f"El celular debe tener {ContactValidator.PHONE_LENGTH} dígitos "
                                      f"y empezar con 09 (tiene {len(phone)}).")
        return self._mark_valid(self.txt_cell_phone_number)

    def _validate_birth_date(self):
        try:
            ContactValidator.parse_birth_date(self.txt_date.get())
            return self._mark_valid(self.txt_date)
        except ValueError as error:
            return self._mark_invalid(self.txt_date, str(error))

    # ------------------------------------------------------------------
    # Retroalimentación visual
    # ------------------------------------------------------------------

    def _mark_invalid(self, entry: tk.Entry, message: str) -> str:
        entry.configure(highlightbackground=INVALID_COLOR, highlightcolor=INVALID_COLOR)
        entry.is_invalid = True
        return message

    def _mark_valid(self, entry: tk.Entry):
        entry.configure(highlightbackground=VALID_COLOR, highlightcolor=VALID_COLOR)
        entry.is_invalid = False
        return None

    def _restore_default_borders(self):
        for entry in self._validated_fields_in_order():
            entry.configure(highlightbackground=DEFAULT_COLOR, highlightcolor=DEFAULT_COLOR)
            entry.is_invalid = False

    def _show_validation_errors(self, errors: list[str]):
        message = "No se puede guardar el contacto. Corrija lo siguiente:\n\n• " + "\n• ".join(errors)
        messagebox.showerror("Datos inválidos", message, parent=self.root)
        for entry in self._validated_fields_in_order():
            if getattr(entry, "is_invalid", False):
                entry.focus_set()
                break

    def _validated_fields_in_order(self) -> list[tk.Entry]:
        return [self.txt_id, self.txt_full_name, self.txt_email, self.txt_cell_phone_number, self.txt_date]

    # ------------------------------------------------------------------
    # Construcción del modelo (solo se llama con datos ya validados)
    # ------------------------------------------------------------------

    def _build_contact(self) -> Contact:
        hobbies = [self.lst_hobbies.get(index) for index in self.lst_hobbies.curselection()]
        return Contact(
            id=int(self.txt_id.get().strip()),
            full_name=self.txt_full_name.get().strip(),
            email=self.txt_email.get().strip(),
            cell_phone_number=self.txt_cell_phone_number.get().strip(),
            instagram=self.txt_instagram.get().strip(),
            facebook=self.txt_facebook.get().strip(),
            is_know=self.is_know.get(),
            type=self.cmb_type.get(),
            gender=self.cmb_gender.get(),
            hobbies=hobbies,
            birth_day=ContactValidator.parse_birth_date(self.txt_date.get()),
            comments=self.txta_comments.get("1.0", tk.END).strip(),
        )

    # ------------------------------------------------------------------
    # Eventos de los botones
    # ------------------------------------------------------------------

    def _save(self):
        errors = self._validate_form()
        if errors:
            self._show_validation_errors(errors)
            return
        contact = self._build_contact()
        messagebox.showinfo("Contacto guardado", str(contact), parent=self.root)
        self._clear_form()

    def _cancel(self):
        if not self._has_any_input():
            self._clear_form()
            return
        if messagebox.askyesno("Cancelar", "¿Desea descartar los datos ingresados?", parent=self.root):
            self._clear_form()

    # ------------------------------------------------------------------
    # Limpieza del formulario (botón CANCEL y después de guardar)
    # ------------------------------------------------------------------

    def _has_any_input(self) -> bool:
        entries = [self.txt_id, self.txt_full_name, self.txt_email, self.txt_cell_phone_number,
                   self.txt_instagram, self.txt_facebook, self.txt_date]
        has_text = any(entry.get().strip() for entry in entries)
        has_comments = bool(self.txta_comments.get("1.0", tk.END).strip())
        return (has_text or has_comments or self.is_know.get()
                or len(self.lst_hobbies.curselection()) > 0)

    def _clear_form(self):
        for entry in [self.txt_id, self.txt_full_name, self.txt_email, self.txt_cell_phone_number,
                      self.txt_instagram, self.txt_facebook, self.txt_date]:
            entry.delete(0, tk.END)
        self.is_know.set(False)
        self.cmb_type.current(0)
        self.cmb_gender.current(0)
        self.lst_hobbies.selection_clear(0, tk.END)
        self.txta_comments.delete("1.0", tk.END)
        self._restore_default_borders()
        self.txt_id.focus_set()
