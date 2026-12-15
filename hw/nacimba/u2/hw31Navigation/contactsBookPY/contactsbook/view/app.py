"""Main window: keeps the menu bar and swaps the screens (navigation)."""
import tkinter as tk
from tkinter import filedialog

from ..controller.contact_controller import ContactController
from ..controller.user_controller import UserController
from ..utils import pdf_exporter, report_service, session, user_guide
from . import ui_utils


class App(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Contacts Book")
        self.users = UserController()
        self.contacts = ContactController()
        self.current = None
        self.protocol("WM_DELETE_WINDOW", self.exit_app)
        self.configure(menu=tk.Menu(self))
        self.withdraw()

    # ------------------------------------------------------------ navigation
    def show(self, frame_class, title, *args):
        if self.current is not None:
            self.current.destroy()
        self.current = frame_class(self, self, *args)
        self.current.pack(fill="both", expand=True)
        self.title(f"Contacts Book - {title}")
        self.update_idletasks()
        ui_utils.center(self)
        self.deiconify()

    def show_login(self):
        from .login_view import LoginView
        self.configure(menu=tk.Menu(self))  # no navigation before login
        self.show(LoginView, "Login")

    def show_menu(self):
        from .menu_view import MenuView
        self.show(MenuView, "Main menu")

    def show_add(self):
        if not session.is_manager():
            ui_utils.show_warning("Not allowed", "Only a Manager can add contacts.")
            return
        from .contacts_view import ContactsView
        self.show(ContactsView, "Add contact", None)

    def show_edit(self, contact):
        from .contacts_view import ContactsView
        self.show(ContactsView, "Edit contact", contact)

    def show_search(self):
        from .search_view import SearchView
        self.show(SearchView, "Search contacts")

    def show_calendar(self):
        from .calendar_view import CalendarView
        self.show(CalendarView, "Birthdays calendar")

    def show_reports(self):
        from .reports_view import ReportsView
        self.show(ReportsView, "Reports")

    def logged_in(self, user):
        session.set_user(user)
        self._build_menu()
        self.show_menu()

    def logout(self):
        if ui_utils.confirm("Do you want to log out?"):
            session.set_user(None)
            self.show_login()

    def exit_app(self):
        if session.get_user() is None or ui_utils.confirm("Do you want to exit Contacts Book?"):
            self.destroy()

    # ------------------------------------------------------------------ menu
    def _build_menu(self):
        bar = tk.Menu(self)

        book = tk.Menu(bar, tearoff=False)
        book.add_command(label="About", command=self.about)
        book.add_command(label="Log out", command=self.logout)
        book.add_separator()
        book.add_command(label="Exit", accelerator="Ctrl+Q", command=self.exit_app)
        bar.add_cascade(label="Contacts Book", menu=book)

        contact = tk.Menu(bar, tearoff=False)
        contact.add_command(label="Main menu", accelerator="Ctrl+M", command=self.show_menu)
        contact.add_separator()
        contact.add_command(label="Add", accelerator="Ctrl+N", command=self.show_add,
                            state="normal" if session.is_manager() else "disabled")
        contact.add_command(label="Search", accelerator="Ctrl+F", command=self.show_search)
        contact.add_command(label="Birthdays calendar", accelerator="Ctrl+B", command=self.show_calendar)
        contact.add_separator()
        reports = tk.Menu(contact, tearoff=False)
        reports.add_command(label="Tables on screen", accelerator="Ctrl+R", command=self.show_reports)
        reports.add_command(label="Print out", accelerator="Ctrl+P", command=self.print_all_contacts)
        reports.add_command(label="Save as PDF", accelerator="Ctrl+S", command=self.save_all_contacts_pdf)
        contact.add_cascade(label="Reports", menu=reports)
        bar.add_cascade(label="Contact", menu=contact)

        help_menu = tk.Menu(bar, tearoff=False)
        guide = tk.Menu(help_menu, tearoff=False)
        guide.add_command(label="On line", command=self.show_guide)
        guide.add_command(label="Print out", command=self.print_guide)
        help_menu.add_cascade(label="UserGuide", menu=guide)
        bar.add_cascade(label="Help", menu=help_menu)
        self.configure(menu=bar)

        for key, action in (("q", self.exit_app), ("m", self.show_menu), ("n", self.show_add),
                            ("f", self.show_search), ("b", self.show_calendar),
                            ("r", self.show_reports), ("p", self.print_all_contacts),
                            ("s", self.save_all_contacts_pdf)):
            self.bind_all(f"<Control-{key}>", lambda e, a=action: a())

    # ------------------------------------------------------- shared commands
    def about(self):
        ui_utils.show_info("Mateo's Contact Book\nVersion 0.9.0\n\nOOP Python Developers for fun\n"
                           "Mateo Nacimba (Group5) and Matias Paucar (ByteWorks)\n(C) 2026 - ESPE")

    def print_report(self, data):
        report_service.print_html(report_service.to_html(data))

    def save_report_pdf(self, data):
        path = filedialog.asksaveasfilename(
            title="Save as PDF", defaultextension=".pdf", filetypes=[("PDF files", "*.pdf")],
            initialfile=data.title.lower().replace(" ", "_") + ".pdf")
        if not path:
            return
        try:
            pdf_exporter.export(path, f"Contacts Book - {data.title}", data.columns, data.rows)
            ui_utils.show_info(f"Report saved:\n{path}")
        except OSError as error:
            ui_utils.show_error(f"The PDF could not be saved:\n{error}")

    def print_all_contacts(self):
        self.print_report(report_service.build(0, self.contacts))

    def save_all_contacts_pdf(self):
        self.save_report_pdf(report_service.build(0, self.contacts))

    def show_guide(self):
        dialog = tk.Toplevel(self)
        dialog.title("User Guide")
        dialog.transient(self)
        text = tk.Text(dialog, width=80, height=26, wrap="word", padx=10, pady=10)
        text.insert("1.0", user_guide.as_text())
        text.configure(state="disabled")
        text.pack(fill="both", expand=True)
        buttons = tk.Frame(dialog)
        buttons.pack(pady=6)
        tk.Button(buttons, text="Print out", command=self.print_guide).pack(side="left", padx=6)
        tk.Button(buttons, text="Close", command=dialog.destroy).pack(side="left", padx=6)
        ui_utils.center(dialog)

    def print_guide(self):
        report_service.print_html(user_guide.as_html())
