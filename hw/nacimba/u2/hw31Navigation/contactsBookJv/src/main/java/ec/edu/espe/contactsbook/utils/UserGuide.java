package ec.edu.espe.contactsbook.utils;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Window;
import java.awt.print.PrinterException;
import javax.swing.JDialog;
import javax.swing.JEditorPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

/**
 * User guide of the application: shown on screen ("On line") or printed ("Print out").
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public final class UserGuide {

    private static final String HTML = """
            <html><body style='font-family:sans-serif;margin:12px'>
            <h1>Mateo's Contact Book - User Guide</h1>
            <h2>1. Login</h2>
            <p>Type your user name (3-20 letters, numbers or _), your password (4-20 characters, no spaces)
            and choose the user type. <b>Manager</b> can add, edit and delete contacts.
            <b>Friend</b> can only search, see the calendar and the reports. After 3 wrong attempts the program closes.</p>
            <h2>2. Menus</h2>
            <ul>
            <li><b>Contacts Book:</b> About, Log out and Exit.</li>
            <li><b>Contact:</b> Main menu, Add, Search, Birthdays calendar and Reports.</li>
            <li><b>Reports:</b> tables on screen, Print out and Save as PDF.</li>
            <li><b>Help:</b> this guide, on screen or printed.</li>
            </ul>
            <h2>3. Add a contact</h2>
            <p>Fill in every field. Fields with a wrong value turn red and the program tells you what to fix:</p>
            <ul>
            <li><b>id:</b> numbers only, greater than 0, not repeated.</li>
            <li><b>Full Name:</b> name and last name, letters only.</li>
            <li><b>Email:</b> format user@domain.com, not repeated.</li>
            <li><b>Cell Phone Number:</b> 10 digits starting with 09, not repeated.</li>
            <li><b>Instagram / Facebook:</b> optional. Instagram: letters, numbers, '.' and '_'. Facebook: at least 5 letters, numbers or '.'.</li>
            <li><b>Type, Gender, Hobbies:</b> choose a type, a gender and at least one hobby (Ctrl + click for several).</li>
            <li><b>Birth Date:</b> dd/MM/yyyy, a real date that is not in the future. Use the Calendar button to pick it.</li>
            <li><b>Comments:</b> up to 200 characters.</li>
            </ul>
            <h2>4. Search</h2>
            <p>Write a text, choose the field, type and gender filters and press Search. Select a contact to see its details,
            edit it or delete it (Manager only). Click a column title to sort.</p>
            <h2>5. Calendar</h2>
            <p>Days with a birthday are orange. Click a day to see who has a birthday.</p>
            <h2>6. Reports</h2>
            <p>Choose a report, then press <i>Print out</i> or <i>Save as PDF</i>.</p>
            </body></html>
            """;

    private UserGuide() {
    }

    private static JEditorPane createPane() {
        JEditorPane pane = new JEditorPane("text/html", HTML);
        pane.setEditable(false);
        pane.setCaretPosition(0);
        return pane;
    }

    /** Shows the guide in a window. */
    public static void show(Component parent) {
        Window owner = parent == null ? null : SwingUtilities.getWindowAncestor(parent);
        JDialog dialog = new JDialog(owner, "User Guide", JDialog.ModalityType.APPLICATION_MODAL);
        JEditorPane pane = createPane();
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttons.add(UiUtils.button("Print out", e -> print(dialog)));
        buttons.add(UiUtils.button("Close", e -> dialog.dispose()));
        JScrollPane scroll = new JScrollPane(pane);
        scroll.setPreferredSize(new Dimension(620, 520));
        dialog.add(scroll, BorderLayout.CENTER);
        dialog.add(buttons, BorderLayout.SOUTH);
        dialog.pack();
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    /** Sends the guide to the printer. */
    public static void print(Component parent) {
        try {
            if (!createPane().print()) {
                UiUtils.showInfo(parent, "Printing was cancelled.");
            }
        } catch (PrinterException | java.awt.HeadlessException exception) {
            UiUtils.showError(parent, "The guide could not be printed:\n" + exception.getMessage());
        }
    }
}
