"""User guide of the application (on screen or printed)."""
import html

TITLE = "Mateo's Contact Book - User Guide"

SECTIONS = [
    ("1. Login",
     "Type your user name (3-20 letters, numbers or _), your password (4-20 characters, no spaces) "
     "and choose the user type. Manager can add, edit and delete contacts. Friend can only search, "
     "see the calendar and the reports. After 3 wrong attempts the program closes."),
    ("2. Menus",
     "Contacts Book: About, Log out and Exit.\n"
     "Contact: Main menu, Add, Search, Birthdays calendar and Reports.\n"
     "Reports: tables on screen, Print out and Save as PDF.\n"
     "Help: this guide, on screen or printed."),
    ("3. Add a contact",
     "Fill in every field. Fields with a wrong value turn red and the program tells you what to fix:\n"
     "- id: numbers only, greater than 0, not repeated.\n"
     "- Full Name: name and last name, letters only.\n"
     "- Email: format user@domain.com, not repeated.\n"
     "- Cell Phone Number: 10 digits starting with 09, not repeated.\n"
     "- Instagram / Facebook: optional. Instagram: letters, numbers, '.' and '_'. "
     "Facebook: at least 5 letters, numbers or '.'.\n"
     "- Type, Gender, Hobbies: choose a type, a gender and at least one hobby.\n"
     "- Birth Date: dd/MM/yyyy, a real date that is not in the future. Use the Calendar button.\n"
     "- Comments: up to 200 characters."),
    ("4. Search",
     "Write a text, choose the field, type and gender filters and press Search. Select a contact to "
     "see its details, edit it or delete it (Manager only). Click a column title to sort."),
    ("5. Calendar", "Days with a birthday are orange. Click a day to see who has a birthday."),
    ("6. Reports", "Choose a report, then press Print out or Save as PDF."),
]


def as_text() -> str:
    return TITLE + "\n\n" + "\n\n".join(f"{title}\n{body}" for title, body in SECTIONS)


def as_html() -> str:
    parts = [f"<h1>{html.escape(TITLE)}</h1>"]
    for title, body in SECTIONS:
        parts.append(f"<h2>{html.escape(title)}</h2><p>{html.escape(body).replace(chr(10), '<br>')}</p>")
    return ("<html><head><meta charset='utf-8'><title>User Guide</title>"
            "<style>body{font-family:sans-serif;margin:24px}</style></head><body>"
            + "".join(parts) + "<script>window.print()</script></body></html>")
