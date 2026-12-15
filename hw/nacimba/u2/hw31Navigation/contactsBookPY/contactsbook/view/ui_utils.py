"""Small helpers shared by every screen."""
import re
import tkinter as tk
from tkinter import messagebox, ttk

PRIMARY = "#2F5D8A"
INVALID = "#FFCDCD"
TITLE_FONT = ("Segoe UI", 18, "bold")


def title_panel(parent, text):
    """Blue banner with a white title, used at the top of every screen."""
    panel = tk.Frame(parent, bg=PRIMARY)
    tk.Label(panel, text=text, bg=PRIMARY, fg="white", font=TITLE_FONT, pady=10).pack()
    return panel


def center(window, width=None, height=None):
    window.update_idletasks()
    width = width or window.winfo_reqwidth()
    height = height or window.winfo_reqheight()
    x = (window.winfo_screenwidth() - width) // 2
    y = (window.winfo_screenheight() - height) // 3
    window.geometry(f"{width}x{height}+{x}+{y}")


def restrict_input(entry, allowed_pattern, max_length):
    """Only lets the user type characters that match the regex (per character) up to max_length."""
    regex = re.compile(allowed_pattern)

    def check(proposed):
        return len(proposed) <= max_length and all(regex.fullmatch(ch) for ch in proposed)

    entry.configure(validate="key", validatecommand=(entry.register(check), "%P"))


def mark_invalid(widget, invalid):
    """Red background for entries and text boxes, red border for frames and lists."""
    if isinstance(widget, (tk.Entry, tk.Text)):
        widget.configure(bg=INVALID if invalid else "white")
    else:
        widget.configure(highlightthickness=2 if invalid else 0,
                         highlightbackground="red", highlightcolor="red")


def make_tree(parent, columns, widths=None, height=12):
    """Treeview with scrollbars; clicking a column title sorts the table."""
    frame = tk.Frame(parent)
    tree = ttk.Treeview(frame, columns=columns, show="headings", height=height, selectmode="browse")
    vbar = ttk.Scrollbar(frame, orient="vertical", command=tree.yview)
    hbar = ttk.Scrollbar(frame, orient="horizontal", command=tree.xview)
    tree.configure(yscrollcommand=vbar.set, xscrollcommand=hbar.set)
    for i, name in enumerate(columns):
        tree.heading(name, text=name, command=lambda c=name: sort_tree(tree, c, False))
        tree.column(name, width=(widths[i] if widths else 100), anchor="w", stretch=True)
    tree.grid(row=0, column=0, sticky="nsew")
    vbar.grid(row=0, column=1, sticky="ns")
    hbar.grid(row=1, column=0, sticky="ew")
    frame.rowconfigure(0, weight=1)
    frame.columnconfigure(0, weight=1)
    return frame, tree


def sort_tree(tree, column, reverse):
    rows = [(tree.set(item, column), item) for item in tree.get_children("")]
    try:
        rows.sort(key=lambda r: float(r[0]), reverse=reverse)
    except ValueError:
        rows.sort(key=lambda r: r[0].lower(), reverse=reverse)
    for index, (_, item) in enumerate(rows):
        tree.move(item, "", index)
    tree.heading(column, command=lambda: sort_tree(tree, column, not reverse))


def fill_tree(tree, rows):
    tree.delete(*tree.get_children())
    for row in rows:
        tree.insert("", "end", values=row)


def show_info(message):
    messagebox.showinfo("Contacts Book", message)


def show_warning(title, message):
    messagebox.showwarning(title, message)


def show_error(message):
    messagebox.showerror("Error", message)


def confirm(message) -> bool:
    return messagebox.askyesno("Confirm", message)
