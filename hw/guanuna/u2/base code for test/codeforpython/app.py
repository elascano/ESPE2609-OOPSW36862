"""Punto de entrada de la aplicación Contacts Book en Python.

Para ejecutarla desde Visual Studio Code:
1. Abrir la carpeta ``codeforpython``.
2. Presionar F5 o ejecutar ``python app.py``.
"""

from __future__ import annotations

import logging
import os
import sys
import tkinter as tk
from tkinter import messagebox

# Permite ejecutar app.py desde cualquier directorio de trabajo.
PROJECT_ROOT = os.path.dirname(os.path.abspath(__file__))
if PROJECT_ROOT not in sys.path:
    sys.path.insert(0, PROJECT_ROOT)

if hasattr(sys.stdout, "reconfigure"):
    sys.stdout.reconfigure(encoding="utf-8")
if hasattr(sys.stderr, "reconfigure"):
    sys.stderr.reconfigure(encoding="utf-8")

from controller.app_context import AppContext  # noqa: E402
from view.contacts_view import ContactsView  # noqa: E402
from view.login_view import LoginView  # noqa: E402

LOGGER = logging.getLogger(__name__)


class Application:
    """Coordina el login y el formulario de contactos."""

    def __init__(self, root: tk.Tk) -> None:
        self._root = root
        self._context = AppContext.get_instance()
        self._root.protocol("WM_DELETE_WINDOW", self._close)

    def start(self) -> None:
        try:
            self._context.initialize_database()
        except Exception as exc:  # noqa: BLE001
            LOGGER.exception("No se pudo preparar MongoDB.")
            messagebox.showerror(
                "Error de conexión",
                "No se pudo conectar con MongoDB.\n\n"
                "Revisa tu conexión a Internet y la configuración de la base de datos.\n\n"
                f"Detalle: {exc}",
            )
            self._close()
            return

        self.show_login()

    def show_login(self) -> None:
        self._clear_window()
        LoginView(self._root, self._context, on_success=self.show_contacts)

    def show_contacts(self, user) -> None:
        self._clear_window()
        ContactsView(self._root, self._context, user, on_logout=self.show_login)

    def _clear_window(self) -> None:
        for child in self._root.winfo_children():
            child.destroy()
        self._root.title("Contacts Book")

    def _close(self) -> None:
        self._context.close()
        self._root.destroy()


def main() -> None:
    logging.basicConfig(
        level=logging.INFO,
        format="%(asctime)s %(levelname)s %(name)s: %(message)s",
    )

    root = tk.Tk()
    root.geometry("+220+100")
    Application(root).start()
    root.mainloop()


if __name__ == "__main__":
    main()
