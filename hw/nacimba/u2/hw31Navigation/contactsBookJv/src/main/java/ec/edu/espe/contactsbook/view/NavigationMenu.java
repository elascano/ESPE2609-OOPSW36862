package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.utils.ReportService;
import ec.edu.espe.contactsbook.utils.UserGuide;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;

/**
 * Menu bar shared by every screen (navigation).
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public final class NavigationMenu {

    private NavigationMenu() {
    }

    public static JMenuBar create(JFrame current) {
        JMenuBar bar = new JMenuBar();

        JMenu mnuContactsBook = new JMenu("Contacts Book");
        mnuContactsBook.setMnemonic(KeyEvent.VK_C);
        mnuContactsBook.add(item("About", null, e -> about(current)));
        mnuContactsBook.add(item("Log out", null, e -> AppNavigator.logout(current)));
        mnuContactsBook.addSeparator();
        mnuContactsBook.add(item("Exit", KeyEvent.VK_Q, e -> AppNavigator.exit(current)));
        bar.add(mnuContactsBook);

        JMenu mnuContact = new JMenu("Contact");
        mnuContact.setMnemonic(KeyEvent.VK_O);
        mnuContact.add(item("Main menu", KeyEvent.VK_M, e -> AppNavigator.showMenu(current)));
        mnuContact.addSeparator();
        mnuContact.add(item("Add", KeyEvent.VK_N, e -> AppNavigator.showAdd(current)));
        mnuContact.add(item("Search", KeyEvent.VK_F, e -> AppNavigator.showSearch(current)));
        mnuContact.add(item("Birthdays calendar", KeyEvent.VK_B, e -> AppNavigator.showCalendar(current)));
        mnuContact.addSeparator();

        JMenu mnuReports = new JMenu("Reports");
        mnuReports.add(item("Tables on screen", KeyEvent.VK_R, e -> AppNavigator.showReports(current)));
        mnuReports.add(item("Print out", KeyEvent.VK_P,
                e -> ReportService.print(current, ReportService.build(0))));
        mnuReports.add(item("Save as PDF", KeyEvent.VK_S,
                e -> ReportService.savePdf(current, ReportService.build(0))));
        mnuContact.add(mnuReports);
        bar.add(mnuContact);

        JMenu mnuHelp = new JMenu("Help");
        mnuHelp.setMnemonic(KeyEvent.VK_H);
        JMenu mnuGuide = new JMenu("UserGuide");
        mnuGuide.add(item("On line", null, e -> UserGuide.show(current)));
        mnuGuide.add(item("Print out", null, e -> UserGuide.print(current)));
        mnuHelp.add(mnuGuide);
        bar.add(mnuHelp);
        return bar;
    }

    private static JMenuItem item(String text, Integer key, java.awt.event.ActionListener listener) {
        JMenuItem item = new JMenuItem(text);
        if (key != null) {
            item.setAccelerator(KeyStroke.getKeyStroke(key, InputEvent.CTRL_DOWN_MASK));
        }
        item.addActionListener(listener);
        return item;
    }

    private static void about(JFrame parent) {
        JOptionPane.showMessageDialog(parent,
                "Mateo's Contact Book\nVersion 0.9.0\n\nOOP Java Developers for fun\n"
                + "Mateo Nacimba (Group5) and Matias Paucar (ByteWorks)\n(C) 2026 - ESPE",
                "About", JOptionPane.INFORMATION_MESSAGE);
    }
}
