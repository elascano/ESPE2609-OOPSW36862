import re
from datetime import datetime, date
import tkinter as tk
from tkinter import ttk, messagebox
from model.contact import Contact

INVALID_FIELD_COLOR = "#FFCDCD"


class FrmContacts(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Add Contact")
        self.geometry("620x560")
        self.resizable(False, False)
        self.init_components()
        self.restrict_inputs()

    def init_components(self):
        # pnlTitle
        pnl_title = tk.Frame(self, pady=15)
        pnl_title.pack(fill=tk.X)
        tk.Label(pnl_title, text="ADD CONTACT", font=("Segoe UI", 11)).pack()

        # pnlData
        pnl_data = tk.Frame(self, padx=25, pady=10)
        pnl_data.pack(fill=tk.BOTH, expand=True)

        # --- Columna Izquierda ---
        tk.Label(pnl_data, text="id:").grid(row=0, column=0, sticky="w", pady=5)
        self.txt_id = tk.Entry(pnl_data, width=14)
        self.txt_id.grid(row=0, column=1, sticky="w", padx=6, pady=5)

        tk.Label(pnl_data, text="Full Name:").grid(row=1, column=0, sticky="w", pady=5)
        self.txt_full_name = tk.Entry(pnl_data, width=18)
        self.txt_full_name.grid(row=1, column=1, sticky="w", padx=6, pady=5)

        tk.Label(pnl_data, text="Email:").grid(row=2, column=0, sticky="w", pady=5)
        self.txt_email = tk.Entry(pnl_data, width=18)
        self.txt_email.grid(row=2, column=1, sticky="w", padx=6, pady=5)

        tk.Label(pnl_data, text="Cell Phone Number:").grid(row=3, column=0, sticky="w", pady=5)
        self.txt_cell_phone = tk.Entry(pnl_data, width=16)
        self.txt_cell_phone.grid(row=3, column=1, sticky="w", padx=6, pady=5)

        tk.Label(pnl_data, text="Instagram:").grid(row=4, column=0, sticky="w", pady=5)
        self.txt_instagram = tk.Entry(pnl_data, width=16)
        self.txt_instagram.grid(row=4, column=1, sticky="w", padx=6, pady=5)

        tk.Label(pnl_data, text="Facebook:").grid(row=5, column=0, sticky="w", pady=5)
        self.txt_facebook = tk.Entry(pnl_data, width=16)
        self.txt_facebook.grid(row=5, column=1, sticky="w", padx=6, pady=5)

        tk.Label(pnl_data, text="Known:").grid(row=6, column=0, sticky="w", pady=5)
        self.chk_known_var = tk.BooleanVar()
        self.chk_if_known = tk.Checkbutton(pnl_data, text="yes", variable=self.chk_known_var)
        self.chk_if_known.grid(row=6, column=1, sticky="w", padx=6, pady=5)

        # --- Columna Derecha ---
        tk.Label(pnl_data, text="Type:").grid(row=0, column=2, sticky="w", padx=(35, 5), pady=5)
        self.cmb_type = ttk.Combobox(
            pnl_data,
            values=["Friend", "Gym", "High School", "Job"],
            state="readonly",
            width=14,
        )
        self.cmb_type.current(0)
        self.cmb_type.grid(row=0, column=3, sticky="w", pady=5)

        tk.Label(pnl_data, text="Gender:").grid(row=1, column=2, sticky="w", padx=(35, 5), pady=5)
        self.cmb_gender = ttk.Combobox(
            pnl_data,
            values=["Male", "Famale"],
            state="readonly",
            width=14,
        )
        self.cmb_gender.current(0)
        self.cmb_gender.grid(row=1, column=3, sticky="w", pady=5)

        tk.Label(pnl_data, text="Birth Date:").grid(row=2, column=2, sticky="w", padx=(35, 5), pady=5)
        self.txt_birth_date = tk.Entry(pnl_data, width=16)
        self.txt_birth_date.grid(row=2, column=3, sticky="w", pady=5)

        tk.Label(pnl_data, text="Hobbies:").grid(row=3, column=2, sticky="nw", padx=(35, 5), pady=5)
        self.lst_hobbies = tk.Listbox(pnl_data, selectmode=tk.MULTIPLE, height=8, width=18, exportselection=False)
        for h in [
            "Play the guitar",
            "Watch movies",
            "Play soccer",
            "Play Basketball",
            "Reading",
            "Cooking",
            "Running",
            "Swimming",
        ]:
            self.lst_hobbies.insert(tk.END, h)
        self.lst_hobbies.grid(row=3, column=3, rowspan=4, sticky="w", pady=5)

        # Comments
        tk.Label(pnl_data, text="Comments:").grid(row=7, column=2, sticky="e", padx=(35, 5), pady=12)
        comments_frame = tk.Frame(pnl_data)
        comments_frame.grid(row=7, column=3, sticky="w", pady=12)
        scroll_c = tk.Scrollbar(comments_frame)
        self.txa_comments = tk.Text(comments_frame, width=22, height=5, yscrollcommand=scroll_c.set)
        scroll_c.config(command=self.txa_comments.yview)
        self.txa_comments.pack(side=tk.LEFT)
        scroll_c.pack(side=tk.RIGHT, fill=tk.Y)

        # pnlButtons
        pnl_buttons = tk.Frame(self, pady=15)
        pnl_buttons.pack(fill=tk.X)
        btn_box = tk.Frame(pnl_buttons)
        btn_box.pack()

        tk.Button(btn_box, text="Save", width=10, command=self.btn_save_action).pack(side=tk.LEFT, padx=15)
        tk.Button(btn_box, text="Cancel", width=10, command=self.btn_cancel_action).pack(side=tk.LEFT, padx=15)
        tk.Button(btn_box, text="System", width=10, command=self.btn_system_action).pack(side=tk.LEFT, padx=15)

    def _attach_filter(self, entry: tk.Entry, pattern: str, max_len: int):
        def validate(new_val: str) -> bool:
            if len(new_val) <= max_len and re.fullmatch(pattern, new_val) is not None:
                return True
            self.bell()
            return False

        vcmd = (self.register(validate), "%P")
        entry.config(validate="key", validatecommand=vcmd)

    def restrict_inputs(self):
        self._attach_filter(self.txt_id, r"[0-9]*", 9)
        self._attach_filter(self.txt_full_name, r"[^\W\d_]*(\s[^\W\d_]*)*", 60)
        self._attach_filter(self.txt_email, r"[A-Za-z0-9._%+@-]*", 100)
        self._attach_filter(self.txt_cell_phone, r"[0-9]*", 10)
        self._attach_filter(self.txt_instagram, r"[A-Za-z0-9._]*", 30)
        self._attach_filter(self.txt_facebook, r"[A-Za-z0-9.]*", 50)
        self._attach_filter(self.txt_birth_date, r"[0-9/]*", 10)

    def normalize_spaces(self, text: str) -> str:
        return re.sub(r"\s+", " ", text.strip())

    def parse_date(self, text: str):
        if not re.fullmatch(r"\d{2}/\d{2}/\d{4}", text):
            return None
        try:
            return datetime.strptime(text, "%d/%m/%Y").date()
        except ValueError:
            return None

    def is_valid_birth_date(self, text: str) -> bool:
        bdate = self.parse_date(text)
        if bdate is None:
            return False
        today = date.today()
        min_date = today.replace(year=today.year - 120)
        return min_date <= bdate <= today

    def validate_fields(self) -> str:
        id_txt = self.txt_id.get()
        full_name_norm = self.normalize_spaces(self.txt_full_name.get())
        email_txt = self.txt_email.get()
        cell_txt = self.txt_cell_phone.get()
        ig_txt = self.txt_instagram.get()
        fb_txt = self.txt_facebook.get()
        bd_txt = self.txt_birth_date.get()

        fields = [
            self.txt_id,
            self.txt_full_name,
            self.txt_email,
            self.txt_cell_phone,
            self.txt_instagram,
            self.txt_facebook,
            self.txt_birth_date,
        ]
        valid = [
            bool(re.fullmatch(r"[0-9]{1,9}", id_txt)) and int(id_txt) > 0,
            bool(re.fullmatch(r"[^\W\d_]{2,}( [^\W\d_]{2,})+", full_name_norm)),
            bool(re.fullmatch(r"[A-Za-z0-9_%+-]+(\.[A-Za-z0-9_%+-]+)*@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}", email_txt)),
            bool(re.fullmatch(r"09[0-9]{8}", cell_txt)),
            bool(re.fullmatch(r"[A-Za-z0-9._]{0,30}", ig_txt)),
            fb_txt == "" or bool(re.fullmatch(r"[A-Za-z0-9.]{5,50}", fb_txt)),
            self.is_valid_birth_date(bd_txt),
        ]
        messages = [
            "- id: only numbers greater than 0",
            "- Full Name: name and last name, only letters",
            "- Email: invalid format (ex: user@espe.edu.ec)",
            "- Cell Phone Number: 10 digits starting with 09",
            "- Instagram: only letters, numbers, '.' and '_'",
            "- Facebook: at least 5 characters (letters, numbers and '.')",
            "- Birth Date: real date in format dd/MM/yyyy, not in the future",
        ]

        errors = []
        first_invalid = None
        for f, ok, msg in zip(fields, valid, messages):
            f.config(bg="white" if ok else INVALID_FIELD_COLOR)
            if not ok:
                errors.append(msg)
                if first_invalid is None:
                    first_invalid = f

        if first_invalid is not None:
            first_invalid.focus_set()

        return "\n".join(errors)

    def btn_save_action(self):
        errors = self.validate_fields()
        if errors:
            messagebox.showwarning("Invalid data", "Please correct the following fields:\n" + errors)
            return

        contact = Contact(
            id=int(self.txt_id.get()),
            full_name=self.normalize_spaces(self.txt_full_name.get()),
            email=self.txt_email.get(),
            cell_phone_number=self.txt_cell_phone.get(),
            instagram=self.txt_instagram.get(),
            facebook=self.txt_facebook.get(),
            is_known=self.chk_known_var.get(),
            type=self.cmb_type.get(),
            gender=self.cmb_gender.get(),
            hobbies=[self.lst_hobbies.get(i) for i in self.lst_hobbies.curselection()],
            birth_date=self.parse_date(self.txt_birth_date.get()),
            comments=self.txa_comments.get("1.0", tk.END).strip(),
        )
        messagebox.showinfo("Contact", str(contact))

    def btn_cancel_action(self):
        for entry in [
            self.txt_id,
            self.txt_full_name,
            self.txt_email,
            self.txt_cell_phone,
            self.txt_instagram,
            self.txt_facebook,
            self.txt_birth_date,
        ]:
            entry.delete(0, tk.END)
            entry.config(bg="white")
        self.chk_known_var.set(False)
        self.cmb_type.current(0)
        self.cmb_gender.current(0)
        self.lst_hobbies.selection_clear(0, tk.END)
        self.txa_comments.delete("1.0", tk.END)

    def btn_system_action(self):
        from view.frm_contacts_book import FrmContactsBook
        self.destroy()
        book_win = FrmContactsBook()
        book_win.mainloop()
