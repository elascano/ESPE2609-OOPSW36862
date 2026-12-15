"""Reports in tables, with Print out and Save as PDF."""
import tkinter as tk
from tkinter import ttk

from ..utils import report_service
from . import ui_utils


class ReportsView(tk.Frame):
    def __init__(self, parent, app):
        super().__init__(parent)
        self.app = app
        self.current = None
        ui_utils.title_panel(self, "REPORTS").pack(fill="x")

        top = tk.Frame(self, padx=10, pady=8)
        top.pack(fill="x")
        tk.Label(top, text="Report:").pack(side="left")
        self.cmb_report = ttk.Combobox(top, values=report_service.REPORT_NAMES, state="readonly", width=24)
        self.cmb_report.current(0)
        self.cmb_report.pack(side="left", padx=6)
        self.cmb_report.bind("<<ComboboxSelected>>", lambda e: self.load_report())

        self.table_box = tk.Frame(self, padx=10)
        self.table_box.pack(fill="both", expand=True)
        self.tree = None
        self.lbl_count = tk.Label(self, text=" ", anchor="w", padx=10)
        self.lbl_count.pack(fill="x")

        buttons = tk.Frame(self, pady=8)
        buttons.pack()
        tk.Button(buttons, text="Print out", width=12,
                  command=lambda: app.print_report(self.current)).pack(side="left", padx=8)
        tk.Button(buttons, text="Save as PDF", width=12,
                  command=lambda: app.save_report_pdf(self.current)).pack(side="left", padx=8)
        tk.Button(buttons, text="Menu", width=12, command=app.show_menu).pack(side="left", padx=8)
        self.load_report()

    def load_report(self):
        self.current = report_service.build(self.cmb_report.current(), self.app.contacts)
        for child in self.table_box.winfo_children():
            child.destroy()
        widths = [max(60, min(260, 9 * max([len(c)] + [len(str(r[i])) for r in self.current.rows] or [0])))
                  for i, c in enumerate(self.current.columns)]
        frame, self.tree = ui_utils.make_tree(self.table_box, self.current.columns, widths, height=13)
        frame.pack(fill="both", expand=True)
        ui_utils.fill_tree(self.tree, self.current.rows)
        self.lbl_count.configure(text=f"{len(self.current.rows)} row(s)")
