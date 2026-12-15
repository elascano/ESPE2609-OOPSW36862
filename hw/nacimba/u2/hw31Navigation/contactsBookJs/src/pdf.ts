/** Writes a table as a PDF file (A4 landscape) without external libraries. */

const PDF_W = 842, PDF_H = 595, PDF_MARGIN = 36, PDF_FONT = 8, PDF_ROW_H = 15;
const PDF_CHAR_W = PDF_FONT * 0.55;
const PDF_ROWS_PER_PAGE = 31;

function pdfColumnWidths(columns: string[], rows: Cell[][], usable: number): number[] {
    const weights = columns.map((name, c) => {
        let longest = name.length;
        for (const row of rows) {
            if (row[c] !== undefined && row[c] !== null) {
                longest = Math.max(longest, String(row[c]).length);
            }
        }
        return Math.min(Math.max(longest, 4), 40) + 2;
    });
    const total = weights.reduce((a, b) => a + b, 0);
    return weights.map((w) => (w / total) * usable);
}

function pdfFit(text: string, width: number): string {
    const max = Math.max(1, Math.floor((width - 6) / PDF_CHAR_W));
    const clean = text.replace(/[\r\n]/g, " ");
    return clean.length <= max ? clean : clean.substring(0, Math.max(1, max - 2)) + "..";
}

function pdfText(font: string, size: number, x: number, y: number, value: string): string {
    let safe = "";
    for (const ch of value) {
        const code = ch.charCodeAt(0);
        if (ch === "(" || ch === ")" || ch === "\\") {
            safe += "\\" + ch;
        } else if (code < 32) {
            safe += " ";
        } else if (code < 256 && ch.length === 1) {
            safe += ch;
        } else {
            safe += "?";
        }
    }
    return `BT /${font} ${size} Tf ${x.toFixed(2)} ${y.toFixed(2)} Td (${safe}) Tj ET\n`;
}

/** Builds the PDF; the returned string only has characters below 256 (one byte each). */
function buildPdf(title: string, columns: string[], rows: Cell[][], userName?: string): string {
    const usable = PDF_W - 2 * PDF_MARGIN;
    const widths = pdfColumnWidths(columns, rows, usable);
    const pages = Math.max(1, Math.ceil(rows.length / PDF_ROWS_PER_PAGE));
    const now = new Date();
    const generated = `Generated: ${formatDate(now)} ${pad2(now.getHours())}:${pad2(now.getMinutes())}`
        + (userName ? `   |   User: ${userName}` : "") + `   |   Total rows: ${rows.length}`;

    const streams: string[] = [];
    for (let page = 0; page < pages; page++) {
        let s = "";
        let y = PDF_H - PDF_MARGIN;
        s += pdfText("F2", 16, PDF_MARGIN, y - 12, title);
        s += pdfText("F1", 8, PDF_MARGIN, y - 28, generated);
        y -= 44;
        s += `0.18 0.36 0.54 rg ${PDF_MARGIN} ${(y - PDF_ROW_H).toFixed(2)} ${usable} ${PDF_ROW_H} re f\n1 1 1 rg\n`;
        let x = PDF_MARGIN;
        columns.forEach((name, c) => {
            s += pdfText("F2", PDF_FONT, x + 3, y - PDF_ROW_H + 4.5, pdfFit(name, widths[c]));
            x += widths[c];
        });
        s += "0 0 0 rg\n";
        y -= PDF_ROW_H;
        const start = page * PDF_ROWS_PER_PAGE;
        const end = Math.min(rows.length, start + PDF_ROWS_PER_PAGE);
        for (let r = start; r < end; r++) {
            if ((r - start) % 2 === 1) {
                s += `0.93 0.95 0.97 rg ${PDF_MARGIN} ${(y - PDF_ROW_H).toFixed(2)} ${usable} ${PDF_ROW_H} re f 0 g\n`;
            }
            x = PDF_MARGIN;
            for (let c = 0; c < columns.length; c++) {
                const value = rows[r][c] === undefined || rows[r][c] === null ? "" : String(rows[r][c]);
                s += pdfText("F1", PDF_FONT, x + 3, y - PDF_ROW_H + 4.5, pdfFit(value, widths[c]));
                x += widths[c];
            }
            y -= PDF_ROW_H;
        }
        s += `0.5 w ${PDF_MARGIN} ${y.toFixed(2)} m ${PDF_W - PDF_MARGIN} ${y.toFixed(2)} l S\n`;
        s += pdfText("F1", 8, PDF_W / 2 - 25, PDF_MARGIN - 14, `Page ${page + 1} of ${pages}`);
        streams.push(s);
    }

    let out = "%PDF-1.4\n";
    const offsets: number[] = [];
    const obj = (body: string): void => {
        offsets.push(out.length);
        out += `${offsets.length} 0 obj\n${body}\nendobj\n`;
    };
    obj("<< /Type /Catalog /Pages 2 0 R >>");
    const kids = streams.map((_, i) => `${5 + 2 * i} 0 R`).join(" ");
    obj(`<< /Type /Pages /Kids [${kids}] /Count ${streams.length} >>`);
    obj("<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica /Encoding /WinAnsiEncoding >>");
    obj("<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica-Bold /Encoding /WinAnsiEncoding >>");
    streams.forEach((stream, i) => {
        obj(`<< /Type /Page /Parent 2 0 R /MediaBox [0 0 ${PDF_W} ${PDF_H}] `
            + `/Resources << /Font << /F1 3 0 R /F2 4 0 R >> >> /Contents ${6 + 2 * i} 0 R >>`);
        obj(`<< /Length ${stream.length} >>\nstream\n${stream}endstream`);
    });
    const xref = out.length;
    out += `xref\n0 ${offsets.length + 1}\n0000000000 65535 f \n`;
    for (const offset of offsets) {
        out += `${String(offset).padStart(10, "0")} 00000 n \n`;
    }
    out += `trailer\n<< /Size ${offsets.length + 1} /Root 1 0 R >>\nstartxref\n${xref}\n%%EOF\n`;
    return out;
}

function pdfBytes(pdf: string): Uint8Array {
    const bytes = new Uint8Array(pdf.length);
    for (let i = 0; i < pdf.length; i++) {
        bytes[i] = pdf.charCodeAt(i) & 0xff;
    }
    return bytes;
}
