import re
import tkinter as tk
from datetime import date
from tkinter import ttk, messagebox
from contact import Contact


def valid_login(user, password):
    return user == "anghelo" and password == "suntaxi"


# @author Javi
class ContactsSplashScreen:
    def __init__(self, app):
        frame = app.prepare("Contacts Book", 550, 400)
        content = ttk.Frame(frame)
        content.place(relx=0.5, rely=0.5, anchor="center")
        ttk.Label(content, text="anghelo's Contact Book", font=("Arial", 18)).pack(pady=20)
        ttk.Label(content, text="Infinite Loops Developers for fun").pack(pady=12)
        version = ttk.Frame(content)
        version.pack(pady=18)
        ttk.Label(version, text="(C)2026").grid(row=0, column=0, padx=28)
        ttk.Label(version, text="0.9.0").grid(row=0, column=1, padx=28)
        ttk.Button(content, text="Continue", command=lambda: FrmLogin(app)).pack(pady=20)


# @author Javi
class FrmLogin:
    def __init__(self, app):
        self.app = app
        frame = app.prepare("Login", 610, 390)
        ttk.Label(frame, text="LOGIN TO CONTACTS", font=("Arial", 16)).pack(pady=(36, 30))
        fields = ttk.Frame(frame)
        fields.pack()
        ttk.Label(fields, text="User Name:").grid(row=0, column=0, sticky="e", padx=12, pady=9)
        ttk.Label(fields, text="Password:").grid(row=1, column=0, sticky="e", padx=12, pady=9)
        ttk.Label(fields, text="Type:").grid(row=2, column=0, sticky="e", padx=12, pady=9)
        self.user = ttk.Entry(fields, width=32)
        self.user.grid(row=0, column=1, pady=9)
        self.password = ttk.Entry(fields, width=32, show="*")
        self.password.grid(row=1, column=1, pady=9)
        self.user_type = ttk.Combobox(fields, values=("Manager", "Friend"), state="readonly", width=29)
        self.user_type.current(0)
        self.user_type.grid(row=2, column=1, pady=9)
        actions = ttk.Frame(frame)
        actions.pack(pady=32)
        ttk.Button(actions, text="Login", command=self.login).grid(row=0, column=0, padx=25)
        ttk.Button(actions, text="Cancel", command=lambda: ContactsSplashScreen(app)).grid(row=0, column=1, padx=25)
        self.password.bind("<Return>", lambda event: self.login())
        self.user.bind("<Return>", lambda event: self.password.focus_set())
        self.user.focus_set()

    def login(self):
        if valid_login(self.user.get(), self.password.get()):
            FrmContactsBook(self.app)
        else:
            messagebox.showerror("Login", "Invalid username or password", parent=self.app.root)
            self.password.delete(0, tk.END)
            self.user.focus_set()


# @author Javi
class FrmContactsBook:
    def __init__(self, app):
        app.prepare("Contacts Book", 530, 375)
        menu = tk.Menu(app.root, tearoff=False)
        book = tk.Menu(menu, tearoff=False)
        book.add_command(label="About", command=lambda: ContactsSplashScreen(app))
        book.add_command(label="Logout", command=lambda: ContactsSplashScreen(app))
        book.add_separator()
        book.add_command(label="Exit", command=app.root.destroy)
        menu.add_cascade(label="Contacts Book", menu=book)
        contact = tk.Menu(menu, tearoff=False)
        contact.add_command(label="Add", command=lambda: FrmContacts(app))
        contact.add_command(label="Search", state="disabled")
        menu.add_cascade(label="Contact", menu=contact)
        help_menu = tk.Menu(menu, tearoff=False)
        guide = tk.Menu(help_menu, tearoff=False)
        guide.add_command(label="Print out", state="disabled")
        guide.add_command(label="On Line", state="disabled")
        help_menu.add_cascade(label="Use Guide", menu=guide)
        menu.add_cascade(label="Help", menu=help_menu)
        app.root.configure(menu=menu)


# @author Javi
class FrmContacts:
    def __init__(self, app):
        self.app = app
        frame = app.prepare("Add Contact", 800, 530)
        ttk.Label(frame, text="ADD CONTACT", font=("Arial", 16)).pack(pady=(28, 24))
        fields = ttk.Frame(frame)
        fields.pack(padx=16, fill="x")
        left = ttk.Frame(fields)
        right = ttk.Frame(fields)
        left.grid(row=0, column=0, padx=15, sticky="n")
        right.grid(row=0, column=1, padx=15, sticky="n")
        fields.columnconfigure((0, 1), weight=1)
        self.entries = {}
        labels = [
            ("id", "id:"), ("full_name", "Full Name:"), ("email", "Email:"),
            ("cell_phone_number", "Cell Phone Number:"), ("instagram", "Instagram:"),
            ("facebook", "Facebook:")
        ]
        for row, (key, label) in enumerate(labels):
            ttk.Label(left, text=label).grid(row=row, column=0, sticky="e", padx=8, pady=8)
            entry = ttk.Entry(left, width=23)
            entry.grid(row=row, column=1, pady=8)
            self.entries[key] = entry
        self.is_known = tk.BooleanVar(value=False)
        ttk.Label(left, text="Know:").grid(row=6, column=0, sticky="e", padx=8, pady=8)
        ttk.Checkbutton(left, text="Yes", variable=self.is_known).grid(row=6, column=1, sticky="w")
        ttk.Label(right, text="Type:").grid(row=0, column=0, sticky="e", padx=8, pady=8)
        self.contact_type = ttk.Combobox(right, values=("Friend", "Family", "Job Mate", "Team Mate", "High School", " "), state="readonly", width=23)
        self.contact_type.current(0)
        self.contact_type.grid(row=0, column=1, pady=8, sticky="w")
        ttk.Label(right, text="Gender:").grid(row=1, column=0, sticky="e", padx=8, pady=8)
        self.gender = ttk.Combobox(right, values=("M", "F"), state="readonly", width=23)
        self.gender.current(0)
        self.gender.grid(row=1, column=1, pady=8, sticky="w")
        ttk.Label(right, text="Hobbies:").grid(row=2, column=0, sticky="ne", padx=8, pady=8)
        self.hobbies = tk.Listbox(right, selectmode=tk.MULTIPLE, exportselection=False, width=26, height=7)
        for hobby in ("Play the guitar", "Watch movies", "Play soccer", "Play Basketball", "Reading", "Cooking", "Swiming"):
            self.hobbies.insert(tk.END, hobby)
        self.hobbies.grid(row=2, column=1, pady=8, sticky="w")
        ttk.Label(right, text="Birth Date:").grid(row=3, column=0, sticky="e", padx=8, pady=8)
        self.birth_date = ttk.Entry(right, width=26)
        self.birth_date.grid(row=3, column=1, pady=8, sticky="w")
        ttk.Label(right, text="YYYY-MM-DD", font=("Arial", 9)).grid(row=4, column=1, sticky="w")
        ttk.Label(right, text="Comments:").grid(row=5, column=0, sticky="ne", padx=8, pady=8)
        self.comments = tk.Text(right, width=26, height=4, wrap="word")
        self.comments.grid(row=5, column=1, pady=8, sticky="w")
        actions = ttk.Frame(frame)
        actions.pack(pady=20)
        ttk.Button(actions, text="Save", command=self.save).grid(row=0, column=0, padx=15)
        ttk.Button(actions, text="Cancel", command=lambda: FrmContactsBook(app)).grid(row=0, column=1, padx=15)
        self.entries["id"].focus_set()

    def save(self):
        raw_id = self.entries["id"].get()
        if not re.fullmatch(r"[+-]?[0-9]+", raw_id):
            messagebox.showerror("Contact", "Enter a valid ID", parent=self.app.root)
            return
        try:
            contact_id = int(raw_id)
        except ValueError:
            messagebox.showerror("Contact", "Enter a valid ID", parent=self.app.root)
            return
        if not -2147483648 <= contact_id <= 2147483647:
            messagebox.showerror("Contact", "Enter a valid ID", parent=self.app.root)
            return
        birth_text = self.birth_date.get().strip()
        try:
            birth_date = date.fromisoformat(birth_text) if birth_text else date.today()
        except ValueError:
            messagebox.showerror("Contact", "Enter a valid birth date (YYYY-MM-DD)", parent=self.app.root)
            return
        values = {key: entry.get() for key, entry in self.entries.items()}
        hobbies = [self.hobbies.get(index) for index in self.hobbies.curselection()]
        contact = Contact(contact_id, values["full_name"], values["email"],
                          values["cell_phone_number"], values["instagram"],
                          values["facebook"], self.is_known.get(), self.contact_type.get(),
                          self.gender.get(), hobbies, birth_date,
                          self.comments.get("1.0", "end-1c"))
        messagebox.showinfo("Contact", str(contact), parent=self.app.root)
        FrmContactsBook(self.app)


# @author Javi
class App:
    def __init__(self):
        self.root = tk.Tk()
        self.frame = None
        self.root.option_add("*Font", "Arial 10")

    def prepare(self, title, width, height):
        if self.frame is not None:
            self.frame.destroy()
        self.root.configure(menu="")
        self.root.title(title)
        x = max(0, (self.root.winfo_screenwidth() - width) // 2)
        y = max(0, (self.root.winfo_screenheight() - height) // 2)
        self.root.geometry(f"{width}x{height}+{x}+{y}")
        self.root.minsize(width, height)
        self.frame = ttk.Frame(self.root)
        self.frame.pack(expand=True, fill="both")
        return self.frame

    def run(self):
        ContactsSplashScreen(self)
        self.root.mainloop()


if __name__ == "__main__":
    App().run()
