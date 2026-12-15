package ec.ecu.espe.contactsbook.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

/**
 * Ventana principal de la aplicación con la barra de menús.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class FrmContactsBook extends JFrame {

    private final String userName;
    private final String userType;
    private FrmContacts frmContacts;

    public FrmContactsBook(String userName, String userType) {
        this.userName = userName;
        this.userType = userType;
        setTitle("Contacts Book - " + userName + " (" + userType + ")");
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                itmExitActionPerformed();
            }
        });
        setJMenuBar(createMenuBar());
        buildContent();
        setSize(640, 420);
        setLocationRelativeTo(null);
    }

    private JMenuBar createMenuBar() {
        JMenu mnuContactsBook = new JMenu("Contacts Book");
        mnuContactsBook.add(menuItem("About", evt -> itmAboutActionPerformed()));
        mnuContactsBook.add(menuItem("Logout", evt -> itmLogoutActionPerformed()));
        mnuContactsBook.addSeparator();
        mnuContactsBook.add(menuItem("Exit", evt -> itmExitActionPerformed()));

        JMenu mnuContact = new JMenu("Contact");
        mnuContact.add(menuItem("Add", evt -> itmAddActionPerformed()));
        mnuContact.add(disabledItem("Search"));

        JMenu mnuUseGuide = new JMenu("Use Guide");
        mnuUseGuide.add(disabledItem("Print out"));
        mnuUseGuide.add(disabledItem("On Line"));
        JMenu mnuHelp = new JMenu("Help");
        mnuHelp.add(mnuUseGuide);

        JMenuBar menuBar = new JMenuBar();
        menuBar.add(mnuContactsBook);
        menuBar.add(mnuContact);
        menuBar.add(mnuHelp);
        return menuBar;
    }

    private JMenuItem menuItem(String text, ActionListener action) {
        JMenuItem item = new JMenuItem(text);
        item.addActionListener(action);
        return item;
    }

    /** Opciones que todavía no están implementadas. */
    private JMenuItem disabledItem(String text) {
        JMenuItem item = new JMenuItem(text);
        item.setEnabled(false);
        item.setToolTipText("Próximamente");
        return item;
    }

    private void buildContent() {
        JLabel lblTitle = new JLabel("CONTACTS BOOK", SwingConstants.CENTER);
        lblTitle.setFont(lblTitle.getFont().deriveFont(Font.BOLD, 28f));
        JLabel lblWelcome = new JLabel("Bienvenido, " + userName + " (" + userType + ")", SwingConstants.CENTER);
        lblWelcome.setFont(lblWelcome.getFont().deriveFont(15f));
        JLabel lblHint = new JLabel("Use el menú Contact > Add para agregar un contacto", SwingConstants.CENTER);
        lblHint.setForeground(Color.GRAY);

        JPanel pnlCenter = new JPanel(new BorderLayout(0, 12));
        pnlCenter.setBorder(BorderFactory.createEmptyBorder(110, 20, 110, 20));
        pnlCenter.add(lblTitle, BorderLayout.NORTH);
        pnlCenter.add(lblWelcome, BorderLayout.CENTER);
        pnlCenter.add(lblHint, BorderLayout.SOUTH);
        getContentPane().add(pnlCenter);
    }

    private void itmAboutActionPerformed() {
        JOptionPane.showMessageDialog(rootPane,
                ContactsBookSplashScreen.APP_NAME + "\n" + ContactsBookSplashScreen.TEAM + "\n"
                + ContactsBookSplashScreen.COPYRIGHT + "\nVersion " + ContactsBookSplashScreen.VERSION,
                "About", JOptionPane.INFORMATION_MESSAGE);
    }

    private void itmAddActionPerformed() {
        if (frmContacts == null || !frmContacts.isDisplayable()) {
            frmContacts = new FrmContacts();
            // Al cerrar el formulario solo se cierra esa ventana, no toda la aplicación
            frmContacts.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            frmContacts.setLocationRelativeTo(this);
        }
        frmContacts.setVisible(true);
        frmContacts.toFront();
    }

    private void itmLogoutActionPerformed() {
        int option = JOptionPane.showConfirmDialog(rootPane, "¿Desea cerrar la sesión?", "Logout",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (option == JOptionPane.YES_OPTION) {
            closeContactsForm();
            new FrmLogin().setVisible(true);
            dispose();
        }
    }

    private void itmExitActionPerformed() {
        int option = JOptionPane.showConfirmDialog(rootPane, "¿Desea salir de la aplicación?", "Exit",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (option == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private void closeContactsForm() {
        if (frmContacts != null) {
            frmContacts.dispose();
        }
    }
}
