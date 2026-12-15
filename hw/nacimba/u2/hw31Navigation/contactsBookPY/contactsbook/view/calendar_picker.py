"""Modal dialog with a calendar widget to pick a date."""
import tkinter as tk
from datetime import date

from .calendar_panel import CalendarPanel
from .ui_utils import center


def pick_date(parent, initial=None, max_date=None):
    """Returns the chosen date or None if the user cancelled."""
    dialog = tk.Toplevel(parent)
    dialog.title("Select a date")
    dialog.transient(parent.winfo_toplevel())
    dialog.resizable(False, False)
    result = {"value": None}

    def choose(value):
        result["value"] = value
        dialog.destroy()

    panel = CalendarPanel(dialog, initial=initial, max_date=max_date, on_select=choose)
    panel.pack(padx=6, pady=6)
    buttons = tk.Frame(dialog)
    buttons.pack(pady=(0, 8))

    def today():
        now = date.today()
        if max_date is None or now <= max_date:
            choose(now)
        else:
            panel.show_month(now.year, now.month)

    tk.Button(buttons, text="Today", width=8, command=today).pack(side="left", padx=6)
    tk.Button(buttons, text="Cancel", width=8, command=dialog.destroy).pack(side="left", padx=6)
    center(dialog)
    dialog.grab_set()
    dialog.wait_window()
    return result["value"]
