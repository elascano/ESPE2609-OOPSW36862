"""Builds the reports (as tables), prints them (HTML + browser print dialog) and saves PDF."""
import html
import tempfile
import webbrowser
from calendar import month_name
from collections import namedtuple
from pathlib import Path

from . import date_utils, validator

REPORT_NAMES = ["All contacts", "Contacts by type", "Contacts by gender",
                "Birthdays by month", "Hobbies ranking"]

ReportData = namedtuple("ReportData", "title columns rows")


def build(index: int, controller) -> ReportData:
    contacts = controller.find_all()
    rows = []
    if index == 1:
        by_type = {t: [0, 0, 0] for t in validator.CONTACT_TYPES}
        for c in contacts:
            counts = by_type.setdefault(c.type, [0, 0, 0])
            counts[0] += 1
            counts[1 if c.is_known else 2] += 1
        rows = [[t, *n] for t, n in by_type.items()]
        return ReportData("Contacts by type", ["Type", "Total", "Known", "Unknown"], rows)
    if index == 2:
        male = sum(1 for c in contacts if c.gender == "M")
        rows = [["Male", male], ["Female", len(contacts) - male]]
        return ReportData("Contacts by gender", ["Gender", "Total"], rows)
    if index == 3:
        for month in range(1, 13):
            names = [f"{c.full_name} ({c.birth_date.day})" for c in contacts if c.birth_date.month == month]
            rows.append([month_name[month], len(names), ", ".join(names)])
        return ReportData("Birthdays by month", ["Month", "Total", "Contacts (day)"], rows)
    if index == 4:
        count = {h: 0 for h in validator.HOBBIES}
        for c in contacts:
            for hobby in c.hobbies:
                count[hobby] = count.get(hobby, 0) + 1
        rows = [[h, n] for h, n in sorted(count.items(), key=lambda kv: -kv[1])]
        return ReportData("Hobbies ranking", ["Hobby", "Contacts"], rows)
    for c in contacts:
        rows.append([c.id, c.full_name, c.email, c.cell_phone_number, c.instagram, c.facebook,
                     "Yes" if c.is_known else "No", c.type, c.gender_name,
                     date_utils.format_date(c.birth_date), date_utils.age(c.birth_date)])
    return ReportData("All contacts", ["ID", "Full Name", "Email", "Cell Phone", "Instagram",
                                       "Facebook", "Known", "Type", "Gender", "Birth Date", "Age"], rows)


def to_html(data: ReportData) -> str:
    head = "".join(f"<th>{html.escape(c)}</th>" for c in data.columns)
    body = "".join("<tr>" + "".join(f"<td>{html.escape(str(v))}</td>" for v in row) + "</tr>"
                   for row in data.rows)
    return (f"<html><head><meta charset='utf-8'><title>{html.escape(data.title)}</title><style>"
            "body{font-family:sans-serif}table{border-collapse:collapse;width:100%;font-size:12px}"
            "th,td{border:1px solid #888;padding:4px 6px;text-align:left}"
            "th{background:#2f5d8a;color:#fff}tr:nth-child(even){background:#eef3f8}"
            f"</style></head><body><h2>Contacts Book - {html.escape(data.title)}</h2>"
            f"<table><tr>{head}</tr>{body}</table><script>window.print()</script></body></html>")


def print_html(content: str) -> str:
    """Writes the HTML to a temporary file and opens it: the browser shows the print dialog."""
    with tempfile.NamedTemporaryFile("w", suffix=".html", delete=False, encoding="utf-8") as handle:
        handle.write(content)
    webbrowser.open(Path(handle.name).as_uri())
    return handle.name
