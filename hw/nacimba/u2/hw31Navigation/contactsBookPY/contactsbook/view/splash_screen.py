"""Splash screen: loads the data with a progress bar and then enables CONTINUE."""
import tkinter as tk
from tkinter import ttk

from . import ui_utils


def show_splash(app, on_continue):
    splash = tk.Toplevel(app)
    splash.overrideredirect(True)
    root = tk.Frame(splash, bg=ui_utils.PRIMARY, highlightthickness=2, highlightbackground="#333",
                    padx=40, pady=22)
    root.pack(fill="both", expand=True)
    tk.Label(root, text="Mateo's Contact Book", bg=ui_utils.PRIMARY, fg="white",
             font=("Segoe UI", 24, "bold")).pack()
    tk.Label(root, text="OOP Python Developers for fun", bg=ui_utils.PRIMARY, fg="#DDE6F0",
             font=("Segoe UI", 12, "italic")).pack(pady=(4, 14))
    status = tk.Label(root, text="Starting...", bg=ui_utils.PRIMARY, fg="white")
    status.pack()
    bar = ttk.Progressbar(root, length=380, maximum=100)
    bar.pack(pady=8)

    def go():
        splash.destroy()
        on_continue()

    buttons = tk.Frame(root, bg=ui_utils.PRIMARY)
    buttons.pack(pady=6)
    btn_continue = tk.Button(buttons, text="CONTINUE", width=12, state="disabled", command=go)
    btn_continue.pack(side="left", padx=8)
    tk.Button(buttons, text="EXIT", width=12, command=app.destroy).pack(side="left", padx=8)
    footer = tk.Frame(root, bg=ui_utils.PRIMARY)
    footer.pack(fill="x", pady=(10, 0))
    tk.Label(footer, text="(C) 2026", bg=ui_utils.PRIMARY, fg="white").pack(side="left")
    tk.Label(footer, text="0.9.0", bg=ui_utils.PRIMARY, fg="white").pack(side="right")
    splash.bind("<Return>", lambda e: go() if str(btn_continue["state"]) == "normal" else None)

    def step():
        value = bar["value"] + 2
        bar["value"] = value
        if value == 20:
            status.configure(text="Loading users...")
            app.users  # already created, shows the stage
        elif value == 60:
            status.configure(text="Loading contacts...")
        if value >= 100:
            status.configure(text="Ready")
            btn_continue.configure(state="normal")
            btn_continue.focus_set()
        else:
            splash.after(30, step)

    ui_utils.center(splash, 480, 270)
    splash.focus_force()
    step()
