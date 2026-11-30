"""Shows the saved contacts in a table.   Author: Nacimba Mateo, Group5, @ESPE"""
import tkinter as tk
from tkinter import messagebox, ttk

from ec.edu.espe.contactsbook.controller.contact_controller import ContactController

COLUMNS = [
    ("id", "Id", 60), ("full_name", "Full Name", 160), ("email", "Email", 190),
    ("cell", "Cell Phone", 100), ("instagram", "Instagram", 110), ("facebook", "Facebook", 110),
    ("known", "Known", 60), ("type", "Type", 90), ("gender", "Gender", 60),
    ("birth", "Birth Date", 90), ("hobbies", "Hobbies", 200), ("comments", "Comments", 220),
]


class FrmContactList(tk.Toplevel):
    def __init__(self, parent, controller: ContactController, on_close=None):
        super().__init__(parent)
        self.controller = controller
        self.on_close = on_close
        self.title("Contacts")
        self.geometry("900x380")
        self.protocol("WM_DELETE_WINDOW", self.close)
        self._build_ui()
        self.reload()

    def _build_ui(self) -> None:
        ttk.Label(self, text="CONTACT LIST", font=("TkDefaultFont", 16, "bold")).pack(pady=10)

        frame = ttk.Frame(self, padding=(10, 0))
        frame.pack(fill="both", expand=True)
        self.tree = ttk.Treeview(frame, columns=[c[0] for c in COLUMNS], show="headings", selectmode="browse")
        for key, title, width in COLUMNS:
            self.tree.heading(key, text=title)
            self.tree.column(key, width=width, minwidth=50, stretch=False)
        vsb = ttk.Scrollbar(frame, orient="vertical", command=self.tree.yview)
        hsb = ttk.Scrollbar(frame, orient="horizontal", command=self.tree.xview)
        self.tree.configure(yscrollcommand=vsb.set, xscrollcommand=hsb.set)
        self.tree.grid(row=0, column=0, sticky="nsew")
        vsb.grid(row=0, column=1, sticky="ns")
        hsb.grid(row=1, column=0, sticky="ew")
        frame.rowconfigure(0, weight=1)
        frame.columnconfigure(0, weight=1)

        buttons = ttk.Frame(self, padding=10)
        buttons.pack(fill="x")
        ttk.Button(buttons, text="Back to menu", command=self.close).pack(side="right")
        ttk.Button(buttons, text="Delete selected", command=self.delete_selected).pack(side="right", padx=10)

    def reload(self) -> None:
        self.tree.delete(*self.tree.get_children())
        for c in self.controller.get_all():
            self.tree.insert("", tk.END, iid=str(c.id), values=(
                c.id, c.full_name, c.email, c.cell_phone_number, c.instagram, c.facebook,
                "Yes" if c.is_known else "No", c.type, c.gender,
                c.birth_date.strftime("%d/%m/%Y"), ", ".join(c.hobbies), c.comments,
            ))

    def delete_selected(self) -> None:
        selected = self.tree.selection()
        if not selected:
            messagebox.showwarning("Delete", "Select a contact first.", parent=self)
            return
        contact_id = int(selected[0])
        if messagebox.askyesno("Delete", f"Delete contact {contact_id}?", parent=self):
            self.controller.remove_by_id(contact_id)
            self.reload()

    def close(self) -> None:
        self.destroy()
        if self.on_close:
            self.on_close()
