package ec.edu.espe.contactsbook.utils;

import ec.edu.espe.contactsbook.controller.ContactController;
import ec.edu.espe.contactsbook.model.Contact;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.print.PrinterException;
import java.io.File;
import java.io.IOException;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.JFileChooser;
import javax.swing.JTable;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

/**
 * Builds the reports (as tables), prints them and saves them as PDF.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public final class ReportService {

    public static final String[] REPORT_NAMES = {
        "All contacts", "Contacts by type", "Contacts by gender", "Birthdays by month", "Hobbies ranking"
    };

    public record ReportData(String title, String[] columns, List<Object[]> rows) {
    }

    private ReportService() {
    }

    public static ReportData build(int index) {
        List<Contact> contacts = ContactController.getInstance().findAll();
        List<Object[]> rows = new ArrayList<>();
        switch (index) {
            case 1 -> {
                Map<String, int[]> byType = new LinkedHashMap<>();
                for (String type : Validator.CONTACT_TYPES) {
                    byType.put(type, new int[3]);
                }
                for (Contact c : contacts) {
                    int[] counts = byType.computeIfAbsent(c.getType(), k -> new int[3]);
                    counts[0]++;
                    counts[c.isIsKnown() ? 1 : 2]++;
                }
                byType.forEach((type, n) -> rows.add(new Object[]{type, n[0], n[1], n[2]}));
                return new ReportData("Contacts by type", new String[]{"Type", "Total", "Known", "Unknown"}, rows);
            }
            case 2 -> {
                int male = 0;
                int female = 0;
                for (Contact c : contacts) {
                    if (c.getGender() == 'M') {
                        male++;
                    } else {
                        female++;
                    }
                }
                rows.add(new Object[]{"Male", male});
                rows.add(new Object[]{"Female", female});
                return new ReportData("Contacts by gender", new String[]{"Gender", "Total"}, rows);
            }
            case 3 -> {
                for (Month month : Month.values()) {
                    List<String> names = new ArrayList<>();
                    for (Contact c : contacts) {
                        if (DateUtils.toLocalDate(c.getBirthDate()).getMonth() == month) {
                            names.add(c.getFullName() + " (" + DateUtils.toLocalDate(c.getBirthDate()).getDayOfMonth() + ")");
                        }
                    }
                    rows.add(new Object[]{month.getDisplayName(TextStyle.FULL, Locale.ENGLISH),
                        names.size(), String.join(", ", names)});
                }
                return new ReportData("Birthdays by month", new String[]{"Month", "Total", "Contacts (day)"}, rows);
            }
            case 4 -> {
                Map<String, Integer> count = new LinkedHashMap<>();
                for (String hobby : Validator.HOBBIES) {
                    count.put(hobby, 0);
                }
                for (Contact c : contacts) {
                    for (String hobby : c.getHobbies()) {
                        count.merge(hobby, 1, Integer::sum);
                    }
                }
                count.entrySet().stream()
                        .sorted((a, b) -> b.getValue() - a.getValue())
                        .forEach(e -> rows.add(new Object[]{e.getKey(), e.getValue()}));
                return new ReportData("Hobbies ranking", new String[]{"Hobby", "Contacts"}, rows);
            }
            default -> {
                for (Contact c : contacts) {
                    rows.add(new Object[]{c.getId(), c.getFullName(), c.getEmail(), c.getCellPhoneNumber(),
                        c.getInstagram(), c.getFacebook(), c.isIsKnown() ? "Yes" : "No", c.getType(),
                        c.getGender() == 'M' ? "Male" : "Female", DateUtils.format(c.getBirthDate()),
                        DateUtils.age(c.getBirthDate())});
                }
                return new ReportData("All contacts", new String[]{"ID", "Full Name", "Email", "Cell Phone",
                    "Instagram", "Facebook", "Known", "Type", "Gender", "Birth Date", "Age"}, rows);
            }
        }
    }

    public static DefaultTableModel toModel(ReportData data) {
        DefaultTableModel model = UiUtils.readOnlyModel(data.columns());
        data.rows().forEach(model::addRow);
        return model;
    }

    /** Opens the print dialog for the report. */
    public static void print(Component parent, ReportData data) {
        JTable table = new JTable(toModel(data));
        table.setSize(new Dimension(900, table.getRowHeight() * (data.rows().size() + 1)));
        printTable(parent, table, data.title());
    }

    public static void printTable(Component parent, JTable table, String title) {
        try {
            boolean done = table.print(JTable.PrintMode.FIT_WIDTH,
                    new MessageFormat("Contacts Book - " + title), new MessageFormat("Page {0}"));
            if (!done) {
                UiUtils.showInfo(parent, "Printing was cancelled.");
            }
        } catch (PrinterException | java.awt.HeadlessException exception) {
            UiUtils.showError(parent, "The report could not be printed:\n" + exception.getMessage());
        }
    }

    /** Asks for a file name and saves the report as PDF. */
    public static void savePdf(Component parent, ReportData data) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save as PDF");
        chooser.setFileFilter(new FileNameExtensionFilter("PDF files (*.pdf)", "pdf"));
        chooser.setSelectedFile(new File(data.title().toLowerCase().replace(' ', '_') + "_"
                + LocalDate.now() + ".pdf"));
        if (chooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".pdf")) {
            file = new File(file.getParentFile(), file.getName() + ".pdf");
        }
        if (file.exists() && !UiUtils.confirm(parent, "The file already exists. Overwrite it?")) {
            return;
        }
        try {
            PdfExporter.export(file, "Contacts Book - " + data.title(), data.columns(), data.rows());
            UiUtils.showInfo(parent, "Report saved:\n" + file.getAbsolutePath());
        } catch (IOException exception) {
            UiUtils.showError(parent, "The PDF could not be saved:\n" + exception.getMessage());
        }
    }
}
