"""Writes a table as a PDF file (A4 landscape) without external libraries."""
import math
from datetime import datetime

from . import session

PAGE_W, PAGE_H, MARGIN = 842.0, 595.0, 36.0
FONT_SIZE, ROW_H = 8.0, 15.0
CHAR_W = FONT_SIZE * 0.55
ROWS_PER_PAGE = 31


def _column_widths(columns, rows, usable):
    weights = []
    for c, name in enumerate(columns):
        longest = max([len(name)] + [len(str(r[c])) for r in rows if c < len(r) and r[c] is not None])
        weights.append(min(max(longest, 4), 40) + 2)
    total = sum(weights)
    return [w / total * usable for w in weights]


def _fit(text, width) -> str:
    max_chars = max(1, int((width - 6) / CHAR_W))
    clean = str(text).replace("\n", " ").replace("\r", " ")
    return clean if len(clean) <= max_chars else clean[:max(1, max_chars - 2)] + ".."


def _text(out, font, size, x, y, value):
    safe = []
    for ch in value:
        if ch in "()\\":
            safe.append("\\" + ch)
        elif ord(ch) < 32:
            safe.append(" ")
        elif ord(ch) < 256:
            safe.append(ch)
        else:
            safe.append("?")
    out.append(f"BT /{font} {size} Tf {x:.2f} {y:.2f} Td ({''.join(safe)}) Tj ET\n")


def export(path, title, columns, rows):
    usable = PAGE_W - 2 * MARGIN
    widths = _column_widths(columns, rows, usable)
    pages = max(1, math.ceil(len(rows) / ROWS_PER_PAGE))
    user = session.get_user()
    generated = (f"Generated: {datetime.now():%d/%m/%Y %H:%M}"
                 + (f"   |   User: {user.user_name}" if user else "")
                 + f"   |   Total rows: {len(rows)}")
    streams = []
    for page in range(pages):
        out = []
        y = PAGE_H - MARGIN
        _text(out, "F2", 16, MARGIN, y - 12, title)
        _text(out, "F1", 8, MARGIN, y - 28, generated)
        y -= 44
        out.append(f"0.18 0.36 0.54 rg {MARGIN} {y - ROW_H:.2f} {usable} {ROW_H} re f\n1 1 1 rg\n")
        x = MARGIN
        for c, name in enumerate(columns):
            _text(out, "F2", FONT_SIZE, x + 3, y - ROW_H + 4.5, _fit(name, widths[c]))
            x += widths[c]
        out.append("0 0 0 rg\n")
        y -= ROW_H
        start, end = page * ROWS_PER_PAGE, min(len(rows), (page + 1) * ROWS_PER_PAGE)
        for r in range(start, end):
            if (r - start) % 2 == 1:
                out.append(f"0.93 0.95 0.97 rg {MARGIN} {y - ROW_H:.2f} {usable} {ROW_H} re f 0 g\n")
            x = MARGIN
            row = rows[r]
            for c in range(len(columns)):
                value = "" if c >= len(row) or row[c] is None else str(row[c])
                _text(out, "F1", FONT_SIZE, x + 3, y - ROW_H + 4.5, _fit(value, widths[c]))
                x += widths[c]
            y -= ROW_H
        out.append(f"0.5 w {MARGIN} {y:.2f} m {PAGE_W - MARGIN} {y:.2f} l S\n")
        _text(out, "F1", 8, PAGE_W / 2 - 25, MARGIN - 14, f"Page {page + 1} of {pages}")
        streams.append("".join(out))
    with open(path, "wb") as handle:
        handle.write(_build(streams))


def _build(streams) -> bytes:
    out = bytearray()
    offsets = []

    def write(text):
        out.extend(text.encode("latin-1"))

    def obj(body):
        offsets.append(len(out))
        write(f"{len(offsets)} 0 obj\n{body}\nendobj\n")

    write("%PDF-1.4\n")
    obj("<< /Type /Catalog /Pages 2 0 R >>")
    kids = " ".join(f"{5 + 2 * i} 0 R" for i in range(len(streams)))
    obj(f"<< /Type /Pages /Kids [{kids}] /Count {len(streams)} >>")
    obj("<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica /Encoding /WinAnsiEncoding >>")
    obj("<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica-Bold /Encoding /WinAnsiEncoding >>")
    for i, stream in enumerate(streams):
        obj(f"<< /Type /Page /Parent 2 0 R /MediaBox [0 0 {int(PAGE_W)} {int(PAGE_H)}] "
            f"/Resources << /Font << /F1 3 0 R /F2 4 0 R >> >> /Contents {6 + 2 * i} 0 R >>")
        obj(f"<< /Length {len(stream)} >>\nstream\n{stream}endstream")
    xref = len(out)
    write(f"xref\n0 {len(offsets) + 1}\n0000000000 65535 f \n")
    for offset in offsets:
        write(f"{offset:010d} 00000 n \n")
    write(f"trailer\n<< /Size {len(offsets) + 1} /Root 1 0 R >>\nstartxref\n{xref}\n%%EOF\n")
    return bytes(out)
