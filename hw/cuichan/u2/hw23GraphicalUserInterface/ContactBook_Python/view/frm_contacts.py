import tkinter as tk
from tkinter import ttk


class FrmContact(tk.Tk):
    BG = "#d6d9df"
    TYPES = ["Friend", "Family", "Job Mate", "Team Mate", "High School", "Gym"]
    GENDERS = ["Male", "Female"]
    HOBBIES = [
        "Play the Guitar", "Watch movies", "Play Soccer", "Play Basketball",
        "Cooking", "Reading", "Running", "Swimming",
    ]

    def __init__(self) -> None:
        super().__init__()
        self.title("Contacts Book")
        self.geometry("620x640")
        self.configure(bg=self.BG)
        self.resizable(False, False)
        self.entries: dict[str, tk.Entry] = {}
        self._build_ui()

    def _build_ui(self) -> None:
        tk.Label(self, text="CONTACT", font=("Segoe UI", 12), bg=self.BG).pack(pady=(30, 35))

        data = tk.Frame(self, bg=self.BG, padx=25)
        data.pack(fill=tk.BOTH, expand=True)

        left_fields = [
            ("id", "id:", 8),
            ("full_name", "Full Name:", 26),
            ("email", "E-mail:", 26),
            ("phone", "Cell Phone Number:", 26),
            ("instagram", "Instagram:", 25),
            ("facebook", "Facebook:", 25),
        ]
        for row, (key, label, width) in enumerate(left_fields):
            tk.Label(data, text=label, bg=self.BG).grid(row=row, column=0, sticky="e", padx=8, pady=9)
            entry = tk.Entry(data, width=width)
            entry.grid(row=row, column=1, sticky="w", pady=9)
            self.entries[key] = entry

        tk.Label(data, text="Known:", bg=self.BG).grid(row=6, column=0, sticky="e", padx=8, pady=9)
        self.var_known = tk.BooleanVar()
        tk.Checkbutton(data, text="Yes", variable=self.var_known, bg=self.BG).grid(row=6, column=1, sticky="w")

        tk.Label(data, text="Type:", bg=self.BG).grid(row=0, column=2, sticky="e", padx=(20, 8))
        self.cmb_type = ttk.Combobox(data, values=self.TYPES, state="readonly", width=11)
        self.cmb_type.current(0)
        self.cmb_type.grid(row=0, column=3, sticky="w")

        tk.Label(data, text="Gender:", bg=self.BG).grid(row=1, column=2, sticky="e", padx=(20, 8))
        self.cmb_gender = ttk.Combobox(data, values=self.GENDERS, state="readonly", width=8)
        self.cmb_gender.current(0)
        self.cmb_gender.grid(row=1, column=3, sticky="w")

        tk.Label(data, text="Hobbies:", bg=self.BG).grid(row=2, column=2, rowspan=4, sticky="e", padx=(20, 8))
        self.lst_hobbies = tk.Listbox(data, selectmode=tk.MULTIPLE, height=8, width=16, exportselection=False)
        for hobby in self.HOBBIES:
            self.lst_hobbies.insert(tk.END, hobby)
        self.lst_hobbies.grid(row=2, column=3, rowspan=4, sticky="w")

        tk.Label(data, text="BirthDate:", bg=self.BG).grid(row=6, column=2, sticky="e", padx=(20, 8))
        self.txt_birth_date = tk.Entry(data, width=20)
        self.txt_birth_date.grid(row=6, column=3, sticky="w")

        tk.Label(data, text="Comments", bg=self.BG).grid(row=7, column=2, sticky="se", padx=(20, 8), pady=(10, 15))
        box = tk.Frame(data)
        box.grid(row=7, column=3, sticky="w", pady=(10, 0))
        sy = tk.Scrollbar(box, orient=tk.VERTICAL)
        sx = tk.Scrollbar(box, orient=tk.HORIZONTAL)
        self.txt_comments = tk.Text(box, width=22, height=4, wrap=tk.NONE, yscrollcommand=sy.set, xscrollcommand=sx.set)
        sy.config(command=self.txt_comments.yview)
        sx.config(command=self.txt_comments.xview)
        self.txt_comments.grid(row=0, column=0)
        sy.grid(row=0, column=1, sticky="ns")
        sx.grid(row=1, column=0, sticky="ew")

        self.pnl_buttons = tk.Frame(self, bg=self.BG, height=70)
        self.pnl_buttons.pack(fill=tk.X, pady=10)


if __name__ == "__main__":
    FrmContact().mainloop()