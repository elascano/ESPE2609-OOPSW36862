package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.model.Contact;
import ec.edu.espe.contactsbook.utils.Session;
import ec.edu.espe.contactsbook.utils.UiUtils;
import javax.swing.JFrame;

/**
 * Opens a screen and closes the current one, so there is always one window.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public final class AppNavigator {

    private AppNavigator() {
    }

    private static void go(JFrame current, JFrame next) {
        next.setLocationRelativeTo(null);
        next.setVisible(true);
        if (current != null) {
            current.dispose();
        }
    }

    public static void showMenu(JFrame current) {
        go(current, new FrmContactsBook());
    }

    public static void showAdd(JFrame current) {
        if (!Session.isManager()) {
            UiUtils.showWarning(current, "Not allowed", "Only a Manager can add contacts.");
            return;
        }
        go(current, new FrmContacts());
    }

    public static void showEdit(JFrame current, Contact contact) {
        go(current, new FrmContacts(contact));
    }

    public static void showSearch(JFrame current) {
        go(current, new FrmSearch());
    }

    public static void showCalendar(JFrame current) {
        go(current, new FrmCalendar());
    }

    public static void showReports(JFrame current) {
        go(current, new FrmReports());
    }

    public static void logout(JFrame current) {
        if (UiUtils.confirm(current, "Do you want to log out?")) {
            Session.setUser(null);
            go(current, new FrmLogin());
        }
    }

    public static void exit(JFrame current) {
        if (UiUtils.confirm(current, "Do you want to exit Contacts Book?")) {
            System.exit(0);
        }
    }
}
