package ec.edu.espe.contactsbook.utils;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Writes a table as a PDF file (A4 landscape) without external libraries.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public final class PdfExporter {

    private static final float PAGE_W = 842f;
    private static final float PAGE_H = 595f;
    private static final float MARGIN = 36f;
    private static final float FONT_SIZE = 8f;
    private static final float ROW_H = 15f;
    private static final float CHAR_W = FONT_SIZE * 0.55f;
    private static final int ROWS_PER_PAGE = 31;

    private PdfExporter() {
    }

    public static void export(File file, String title, String[] columns, List<Object[]> rows)
            throws IOException {
        float usable = PAGE_W - 2 * MARGIN;
        float[] widths = columnWidths(columns, rows, usable);
        int pages = Math.max(1, (int) Math.ceil(rows.size() / (double) ROWS_PER_PAGE));

        List<String> streams = new ArrayList<>();
        String generated = "Generated: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.ENGLISH))
                + (Session.getUser() != null ? "   |   User: " + Session.getUser().getUserName() : "")
                + "   |   Total rows: " + rows.size();

        for (int page = 0; page < pages; page++) {
            StringBuilder sb = new StringBuilder();
            float y = PAGE_H - MARGIN;
            text(sb, "F2", 16, MARGIN, y - 12, title);
            text(sb, "F1", 8, MARGIN, y - 28, generated);
            y -= 44;

            // header row
            sb.append("0.18 0.36 0.54 rg ").append(MARGIN).append(' ').append(y - ROW_H).append(' ')
                    .append(usable).append(' ').append(ROW_H).append(" re f\n");
            sb.append("1 1 1 rg\n");
            float x = MARGIN;
            for (int c = 0; c < columns.length; c++) {
                text(sb, "F2", FONT_SIZE, x + 3, y - ROW_H + 4.5f, fit(columns[c], widths[c]));
                x += widths[c];
            }
            sb.append("0 0 0 rg\n");
            y -= ROW_H;

            int from = page * ROWS_PER_PAGE;
            int to = Math.min(rows.size(), from + ROWS_PER_PAGE);
            for (int r = from; r < to; r++) {
                if ((r - from) % 2 == 1) {
                    sb.append("0.93 0.95 0.97 rg ").append(MARGIN).append(' ').append(y - ROW_H).append(' ')
                            .append(usable).append(' ').append(ROW_H).append(" re f 0 g\n");
                }
                x = MARGIN;
                Object[] row = rows.get(r);
                for (int c = 0; c < columns.length; c++) {
                    String value = c < row.length && row[c] != null ? row[c].toString() : "";
                    text(sb, "F1", FONT_SIZE, x + 3, y - ROW_H + 4.5f, fit(value, widths[c]));
                    x += widths[c];
                }
                y -= ROW_H;
            }
            // bottom line of the table and footer
            sb.append("0.5 w ").append(MARGIN).append(' ').append(y).append(" m ")
                    .append(PAGE_W - MARGIN).append(' ').append(y).append(" l S\n");
            text(sb, "F1", 8, PAGE_W / 2 - 25, MARGIN - 14, "Page " + (page + 1) + " of " + pages);
            streams.add(sb.toString());
        }
        Files.write(file.toPath(), build(streams));
    }

    private static float[] columnWidths(String[] columns, List<Object[]> rows, float usable) {
        float[] weights = new float[columns.length];
        float total = 0;
        for (int c = 0; c < columns.length; c++) {
            int max = columns[c].length();
            for (Object[] row : rows) {
                if (c < row.length && row[c] != null) {
                    max = Math.max(max, row[c].toString().length());
                }
            }
            weights[c] = Math.min(Math.max(max, 4), 40) + 2;
            total += weights[c];
        }
        for (int c = 0; c < weights.length; c++) {
            weights[c] = weights[c] / total * usable;
        }
        return weights;
    }

    private static String fit(String text, float width) {
        int max = Math.max(1, (int) ((width - 6) / CHAR_W));
        String clean = text.replace('\n', ' ').replace('\r', ' ');
        return clean.length() <= max ? clean : clean.substring(0, Math.max(1, max - 2)) + "..";
    }

    private static void text(StringBuilder sb, String font, float size, float x, float y, String value) {
        sb.append("BT /").append(font).append(' ').append(size).append(" Tf ")
                .append(x).append(' ').append(y).append(" Td (");
        for (char ch : value.toCharArray()) {
            if (ch == '(' || ch == ')' || ch == '\\') {
                sb.append('\\').append(ch);
            } else if (ch < 32) {
                sb.append(' ');
            } else if (ch < 256) {
                sb.append(ch);
            } else {
                sb.append('?');
            }
        }
        sb.append(") Tj ET\n");
    }

    private static byte[] build(List<String> streams) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        List<Integer> offsets = new ArrayList<>();
        int pages = streams.size();

        write(out, "%PDF-1.4\n");
        object(out, offsets, "<< /Type /Catalog /Pages 2 0 R >>");
        StringBuilder kids = new StringBuilder();
        for (int i = 0; i < pages; i++) {
            kids.append(5 + 2 * i).append(" 0 R ");
        }
        object(out, offsets, "<< /Type /Pages /Kids [" + kids + "] /Count " + pages + " >>");
        object(out, offsets, "<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica /Encoding /WinAnsiEncoding >>");
        object(out, offsets, "<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica-Bold /Encoding /WinAnsiEncoding >>");
        for (int i = 0; i < pages; i++) {
            object(out, offsets, "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 " + (int) PAGE_W + " " + (int) PAGE_H
                    + "] /Resources << /Font << /F1 3 0 R /F2 4 0 R >> >> /Contents " + (6 + 2 * i) + " 0 R >>");
            String stream = streams.get(i);
            object(out, offsets, "<< /Length " + stream.length() + " >>\nstream\n" + stream + "endstream");
        }
        int xref = out.size();
        write(out, "xref\n0 " + (offsets.size() + 1) + "\n0000000000 65535 f \n");
        for (int offset : offsets) {
            write(out, String.format("%010d 00000 n \n", offset));
        }
        write(out, "trailer\n<< /Size " + (offsets.size() + 1) + " /Root 1 0 R >>\nstartxref\n" + xref + "\n%%EOF\n");
        return out.toByteArray();
    }

    private static void object(ByteArrayOutputStream out, List<Integer> offsets, String body) throws IOException {
        offsets.add(out.size());
        write(out, offsets.size() + " 0 obj\n" + body + "\nendobj\n");
    }

    private static void write(ByteArrayOutputStream out, String text) throws IOException {
        out.write(text.getBytes(StandardCharsets.ISO_8859_1));
    }
}
