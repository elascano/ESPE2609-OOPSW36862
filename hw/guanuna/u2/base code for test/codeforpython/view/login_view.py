"""Ventana de inicio de sesión."""

from __future__ import annotations

import tkinter as tk
from tkinter import messagebox, ttk

from view.widgets import FieldHighlighter, FieldValidationGroup


class LoginView:
    """Formulario de login con validación en vivo."""

    def __init__(self, root: tk.Tk, context, on_success) -> None:
        self._root = root
        self._context = context
        self._on_success = on_success

        self._username_var = tk.StringVar()
        self._password_var = tk.StringVar()
        self._role_var = tk.StringVar(value="Manager")

        self._highlighter = FieldHighlighter()
        self._validation_group = FieldValidationGroup(self._highlighter)

        self._build()
        self._configure_validation()

    def _build(self) -> None:
        self._root.title("Login to Contacts")
        self._root.resizable(False, False)

        outer = tk.Frame(self._root, background="#f5f5f5", padx=24, pady=20)
        outer.pack(fill="both", expand=True)

        title = tk.Label(
            outer,
            text="LOGIN TO CONTACTS",
            font=("Segoe UI", 14, "bold"),
            background="#f5f5f5",
            foreground="#1a237e",
        )
        title.pack(pady=(0, 18))

        form = tk.Frame(outer, background="#f5f5f5")
        form.pack()

        tk.Label(
            form,
            text="User Name:",
            background="#f5f5f5",
            anchor="e",
            width=12,
        ).grid(row=0, column=0, padx=(0, 10), pady=7, sticky="e")

        self._username_entry = self._create_entry(form, self._username_var)
        self._username_entry.grid(row=0, column=1, pady=7, sticky="ew")

        tk.Label(
            form,
            text="Password:",
            background="#f5f5f5",
            anchor="e",
            width=12,
        ).grid(row=1, column=0, padx=(0, 10), pady=7, sticky="e")

        self._password_entry = self._create_entry(form, self._password_var, show="•")
        self._password_entry.grid(row=1, column=1, pady=7, sticky="ew")

        tk.Label(
            form,
            text="Type:",
            background="#f5f5f5",
            anchor="e",
            width=12,
        ).grid(row=2, column=0, padx=(0, 10), pady=7, sticky="e")

        self._role_combo = ttk.Combobox(
            form,
            textvariable=self._role_var,
            values=("Manager", "Friends"),
            state="readonly",
            width=27,
        )
        self._role_combo.grid(row=2, column=1, pady=7, sticky="ew")

        buttons = tk.Frame(outer, background="#f5f5f5")
        buttons.pack(pady=(20, 8))

        login_button = tk.Button(
            buttons,
            text="Login",
            command=self._login,
            background="#1976d2",
            foreground="white",
            activebackground="#1565c0",
            activeforeground="white",
            relief="flat",
            padx=24,
            pady=4,
            cursor="hand2",
        )
        login_button.pack(side="left", padx=6)

        cancel_button = tk.Button(
            buttons,
            text="Cancel",
            command=self._root.destroy,
            background="#e0e0e0",
            foreground="#212121",
            activebackground="#bdbdbd",
            relief="flat",
            padx=20,
            pady=4,
            cursor="hand2",
        )
        cancel_button.pack(side="left", padx=6)

        self._status_var = tk.StringVar()
        self._status_label = tk.Label(
            outer,
            textvariable=self._status_var,
            background="#f5f5f5",
            foreground="#c62828",
            wraplength=340,
            justify="left",
        )
        self._status_label.pack(pady=(8, 0))

        for widget in (self._username_entry, self._password_entry, self._role_combo):
            widget.bind("<Return>", lambda _event: self._login())

        self._username_entry.focus_set()

    @staticmethod
    def _create_entry(parent: tk.Widget, variable: tk.StringVar, show: str | None = None) -> tk.Entry:
        return tk.Entry(
            parent,
            textvariable=variable,
            width=30,
            show=show,
            relief="solid",
            borderwidth=1,
            highlightthickness=1,
            highlightbackground="#b0b0b0",
            highlightcolor="#1976d2",
        )

    def _configure_validation(self) -> None:
        self._validation_group.add(
            self._username_entry,
            "username",
            self._context.user_validator.validate_username,
            hint="Usuario registrado, por ejemplo admin.",
        )
        self._validation_group.add(
            self._password_entry,
            "password",
            self._context.user_validator.validate_login_password,
            hint="Contraseña del usuario.",
        )

    def _login(self) -> None:
        self._status_var.set("")

        result = self._context.auth_controller.login(
            self._username_var.get(),
            self._password_var.get(),
            self._role_var.get(),
        )
        self._validation_group.apply(result.validation)

        if result.success:
            self._on_success(result.user)
            return

        if result.authentication_failure:
            self._password_var.set("")
            self._highlighter.mark_invalid(self._password_entry, result.message)
            self._username_entry.focus_set()

        message = result.message
        if not result.validation.is_valid():
            message += "\n\n" + result.validation.get_summary()

        self._status_var.set(message)
        messagebox.showerror("Error de acceso", message)
