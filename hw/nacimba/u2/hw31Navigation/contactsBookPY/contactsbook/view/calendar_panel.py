"""Calendar widget: month/year selectors and a grid of days.

Days can be marked (e.g. birthdays) and dates after a maximum can be disabled.
"""
import calendar
import tkinter as tk
from datetime import date
from tkinter import ttk

from .ui_utils import PRIMARY

MARK_COLOR = "#FFE2AA"
MONTHS = list(calendar.month_name)[1:]
DAYS = ["Mo", "Tu", "We", "Th", "Fr", "Sa", "Su"]


class CalendarPanel(tk.Frame):
    def __init__(self, parent, initial=None, max_date=None, marks=None,
                 on_select=None, on_month_change=None):
        super().__init__(parent, padx=4, pady=4)
        start = initial or date.today()
        self.year, self.month = start.year, start.month
        self.selected = initial
        self.max_date = max_date
        self.marks = marks or {}            # {(month, day): "Names"}
        self.on_select = on_select or (lambda d: None)
        self.on_month_change = on_month_change or (lambda y, m: None)

        header = tk.Frame(self)
        header.pack(fill="x")
        tk.Button(header, text="<<", width=3, command=lambda: self._move(-12)).pack(side="left")
        tk.Button(header, text="<", width=3, command=lambda: self._move(-1)).pack(side="left")
        tk.Button(header, text=">>", width=3, command=lambda: self._move(12)).pack(side="right")
        tk.Button(header, text=">", width=3, command=lambda: self._move(1)).pack(side="right")
        self.cmb_month = ttk.Combobox(header, values=MONTHS, state="readonly", width=10)
        self.cmb_month.pack(side="left", padx=(8, 2), expand=True)
        self.var_year = tk.IntVar(value=self.year)
        self.spn_year = tk.Spinbox(header, from_=1900, to=2100, width=5, textvariable=self.var_year,
                                   command=self._controls_changed)
        self.spn_year.pack(side="left", padx=(2, 8), expand=True)
        self.cmb_month.bind("<<ComboboxSelected>>", lambda e: self._controls_changed())
        self.spn_year.bind("<Return>", lambda e: self._controls_changed())

        self.grid_frame = tk.Frame(self, bg="white")
        self.grid_frame.pack(fill="both", expand=True, pady=4)
        for col in range(7):
            self.grid_frame.columnconfigure(col, weight=1, uniform="day")
        self.lbl_hint = tk.Label(self, text=" ", anchor="w", fg="#7a4a00")
        self.lbl_hint.pack(fill="x")
        self._sync_controls()
        self.refresh()

    # ------------------------------------------------------------ public API
    def set_marks(self, marks):
        self.marks = marks or {}
        self.refresh()

    def set_selected(self, value):
        self.selected = value
        if value:
            self.year, self.month = value.year, value.month
            self._sync_controls()
        self.refresh()

    def show_month(self, year, month):
        self.year, self.month = year, month
        self._sync_controls()
        self.refresh()
        self.on_month_change(self.year, self.month)

    # -------------------------------------------------------------- internal
    def _sync_controls(self):
        self.cmb_month.current(self.month - 1)
        self.var_year.set(self.year)

    def _controls_changed(self):
        try:
            year = int(self.var_year.get())
        except (tk.TclError, ValueError):
            return
        if 1900 <= year <= 2100:
            self.show_month(year, self.cmb_month.current() + 1)

    def _move(self, months):
        index = self.year * 12 + (self.month - 1) + months
        year, month = divmod(index, 12)
        if 1900 <= year <= 2100:
            self.show_month(year, month + 1)

    def refresh(self):
        for child in self.grid_frame.winfo_children():
            child.destroy()
        for col, name in enumerate(DAYS):
            tk.Label(self.grid_frame, text=name, bg="#DDE6F0", font=("Segoe UI", 9, "bold")
                     ).grid(row=0, column=col, sticky="nsew", padx=1, pady=1)
        today = date.today()
        weeks = calendar.Calendar(firstweekday=0).monthdayscalendar(self.year, self.month)
        for row, week in enumerate(weeks, start=1):
            for col, day in enumerate(week):
                if day == 0:
                    continue
                self._make_cell(row, col, date(self.year, self.month, day), today)

    def _make_cell(self, row, col, value, today):
        disabled = self.max_date is not None and value > self.max_date
        mark = self.marks.get((value.month, value.day))
        background, foreground = ("white", "#B03030" if col >= 5 else "black")
        if mark:
            background = MARK_COLOR
        if value == self.selected:
            background, foreground = PRIMARY, "white"
        if disabled:
            foreground = "#BBBBBB"
        cell = tk.Label(self.grid_frame, text=str(value.day), bg=background, fg=foreground,
                        width=4, height=1, pady=3, highlightthickness=2 if value == today else 1,
                        highlightbackground=PRIMARY if value == today else "#E4E4E4")
        cell.grid(row=row, column=col, sticky="nsew", padx=1, pady=1)
        if mark:
            cell.bind("<Enter>", lambda e, m=mark: self.lbl_hint.configure(text="Birthday: " + m))
            cell.bind("<Leave>", lambda e: self.lbl_hint.configure(text=" "))
        if not disabled:
            cell.configure(cursor="hand2")
            cell.bind("<Button-1>", lambda e, v=value: self._select(v))

    def _select(self, value):
        self.selected = value
        self.refresh()
        self.on_select(value)
