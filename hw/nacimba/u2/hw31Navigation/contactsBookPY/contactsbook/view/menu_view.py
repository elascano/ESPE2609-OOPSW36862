"""Main menu: navigation buttons, statistics, calendar widget and next birthdays."""
import tkinter as tk
from datetime import date, datetime

from ..utils import date_utils, session
from . import ui_utils
from .calendar_panel import CalendarPanel


class MenuView(tk.Frame):
    def __init__(self, parent, app):
        super().__init__(parent)
        self.app = app
        self._clock_job = None
        user = session.get_user()
        ui_utils.title_panel(self, "MATEO'S CONTACT BOOK").pack(fill="x")

        body = tk.Frame(self, padx=16, pady=12)
        body.pack(fill="both", expand=True)
        left = tk.Frame(body)
        left.pack(side="left", fill="both", expand=True, padx=(0, 12))
        tk.Label(left, text=f"Welcome, {user.user_name} ({user.type})",
                 font=("Segoe UI", 13, "bold")).pack(anchor="w", pady=(0, 12))

        grid = tk.Frame(left)
        grid.pack(anchor="w")
        buttons = [("Add contact", app.show_add), ("Search contacts", app.show_search),
                   ("Birthdays calendar", app.show_calendar), ("Reports", app.show_reports)]
        for i, (text, command) in enumerate(buttons):
            button = tk.Button(grid, text=text, width=18, height=2, command=command)
            if text == "Add contact" and not session.is_manager():
                button.configure(state="disabled")
            button.grid(row=i // 2, column=i % 2, padx=6, pady=6)

        contacts = app.contacts.find_all()
        known = sum(1 for c in contacts if c.is_known)
        this_month = sum(1 for c in contacts if c.birth_date.month == date.today().month)
        tk.Label(left, text=f"Total contacts: {len(contacts)}   |   Known: {known}   |   "
                            f"Birthdays this month: {this_month}").pack(anchor="w", pady=(14, 8))
        tk.Label(left, text="Next birthdays:", font=("Segoe UI", 10, "bold")).pack(anchor="w")
        today = date.today()
        for c in app.contacts.upcoming_birthdays(4):
            nxt = date_utils.next_birthday(c.birth_date, today)
            days = (nxt - today).days
            when = "(TODAY!)" if days == 0 else f"(in {days} days)"
            tk.Label(left, text=f"  - {c.full_name}  {nxt:%d/%m}  {when}").pack(anchor="w")

        marks = {}
        for c in contacts:
            key = (c.birth_date.month, c.birth_date.day)
            marks[key] = marks[key] + ", " + c.full_name if key in marks else c.full_name
        box = tk.LabelFrame(body, text="Calendar (orange = birthday)")
        box.pack(side="right", anchor="n")
        CalendarPanel(box, marks=marks).pack()

        status = tk.Frame(self, padx=10, pady=4)
        status.pack(fill="x", side="bottom")
        tk.Label(status, text="Contacts Book 0.9.0").pack(side="left")
        self.lbl_clock = tk.Label(status)
        self.lbl_clock.pack(side="right")
        self._tick()
        self.bind("<Destroy>", self._stop_clock)

    def _tick(self):
        self.lbl_clock.configure(text=datetime.now().strftime("%A %d %B %Y  %H:%M:%S"))
        self._clock_job = self.after(1000, self._tick)

    def _stop_clock(self, event):
        if event.widget is self and self._clock_job:
            self.after_cancel(self._clock_job)
            self._clock_job = None
