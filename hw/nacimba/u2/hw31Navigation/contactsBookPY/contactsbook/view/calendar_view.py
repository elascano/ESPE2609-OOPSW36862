"""Calendar of birthdays. Orange days have a birthday; click a day to filter the table."""
import calendar
import tkinter as tk
from datetime import date

from ..utils import date_utils
from . import ui_utils
from .calendar_panel import CalendarPanel


class CalendarView(tk.Frame):
    def __init__(self, parent, app):
        super().__init__(parent)
        self.app = app
        self.contacts = app.contacts.find_all()
        ui_utils.title_panel(self, "BIRTHDAYS CALENDAR").pack(fill="x")

        body = tk.Frame(self, padx=10, pady=10)
        body.pack(fill="both", expand=True)
        marks = {}
        for c in self.contacts:
            key = (c.birth_date.month, c.birth_date.day)
            marks[key] = marks[key] + ", " + c.full_name if key in marks else c.full_name
        self.calendar = CalendarPanel(body, marks=marks, on_select=self._on_select,
                                      on_month_change=lambda y, m: self._show(y, m, 0))
        self.calendar.pack(side="left", anchor="n")

        right = tk.Frame(body)
        right.pack(side="left", fill="both", expand=True, padx=(10, 0))
        self.lbl_info = tk.Label(right, text=" ", anchor="w")
        self.lbl_info.pack(fill="x")
        frame, self.tree = ui_utils.make_tree(right, ("Day", "Full Name", "Birth Date", "Turns", "Cell Phone"),
                                              (50, 170, 90, 60, 100), height=10)
        frame.pack(fill="both", expand=True)

        buttons = tk.Frame(self, pady=8)
        buttons.pack()
        tk.Button(buttons, text="Today", command=self._today).pack(side="left", padx=8)
        tk.Button(buttons, text="Menu", command=app.show_menu).pack(side="left", padx=8)
        self._show(date.today().year, date.today().month, 0)

    def _today(self):
        today = date.today()
        self.calendar.set_selected(today)
        self._show(today.year, today.month, today.day)

    def _on_select(self, value):
        self._show(value.year, value.month, value.day)

    def _show(self, year, month, day):
        rows = []
        for c in self.contacts:
            b = c.birth_date
            if b.month == month and (day == 0 or b.day == day):
                rows.append((b.day, c.full_name, date_utils.format_date(b), year - b.year, c.cell_phone_number))
        ui_utils.fill_tree(self.tree, rows)
        where = f"in {calendar.month_name[month]}" if day == 0 else f"on {calendar.month_name[month]} {day}"
        self.lbl_info.configure(text=f"{len(rows)} birthday(s) {where}")
