package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.controller.ContactController;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

/**
 * Main window: menu bar + navigation buttons. Written by hand (no form editor needed).
 *
 * @author Nacimba Mateo, Group5, @ESPE
 */
public class FrmMain extends JFrame {

    private final ContactController controller = new ContactController();
    private final JLabel lblStatus = new JLabel();

    public FrmMain() {
        buildUi();
        updateStatus();
    }

    private void buildUi() {
        setTitle("Contacts Book");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setJMenuBar(buildMenuBar());

        // Title
        JLabel lblTitle = new JLabel("CONTACTS BOOK", SwingConstants.CENTER);
        lblTitle.setFont(lblTitle.getFont().deriveFont(Font.BOLD, 24f));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(25, 10, 5, 10));
        JLabel lblSub = new JLabel("Choose an option", SwingConstants.CENTER);
        lblSub.setForeground(Color.GRAY);

        JPanel pnlTitle = new JPanel(new GridLayout(2, 1));
        pnlTitle.add(lblTitle);
        pnlTitle.add(lblSub);

        // Navigation buttons
        JButton btnAdd = new JButton("Add contact");
        JButton btnList = new JButton("View contacts");
        JButton btnExit = new JButton("Exit");
        btnAdd.addActionListener(e -> openAddContact());
        btnList.addActionListener(e -> openContactList());
        btnExit.addActionListener(e -> exitApp());

        JPanel pnlButtons = new JPanel(new GridLayout(3, 1, 0, 12));
        pnlButtons.setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 80));
        pnlButtons.add(btnAdd);
        pnlButtons.add(btnList);
        pnlButtons.add(btnExit);

        // Status bar
        lblStatus.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

        add(pnlTitle, BorderLayout.NORTH);
        add(pnlButtons, BorderLayout.CENTER);
        add(lblStatus, BorderLayout.SOUTH);

        setMinimumSize(new Dimension(380, 340));
        pack();
        setLocationRelativeTo(null);
    }

    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();

        JMenu mnuContacts = new JMenu("Contacts");
        mnuContacts.setMnemonic(KeyEvent.VK_C);
        JMenuItem miAdd = new JMenuItem("Add contact");
        miAdd.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, KeyEvent.CTRL_DOWN_MASK));
        miAdd.addActionListener(e -> openAddContact());
        JMenuItem miList = new JMenuItem("View contacts");
        miList.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, KeyEvent.CTRL_DOWN_MASK));
        miList.addActionListener(e -> openContactList());
        JMenuItem miExit = new JMenuItem("Exit");
        miExit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, KeyEvent.CTRL_DOWN_MASK));
        miExit.addActionListener(e -> exitApp());
        mnuContacts.add(miAdd);
        mnuContacts.add(miList);
        mnuContacts.addSeparator();
        mnuContacts.add(miExit);

        JMenu mnuHelp = new JMenu("Help");
        mnuHelp.setMnemonic(KeyEvent.VK_H);
        JMenuItem miAbout = new JMenuItem("About");
        miAbout.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Contacts Book\nGroup 5 - ESPE\n\nAll fields are validated before saving.",
                "About", JOptionPane.INFORMATION_MESSAGE));
        mnuHelp.add(miAbout);

        bar.add(mnuContacts);
        bar.add(mnuHelp);
        return bar;
    }

    private void openAddContact() {
        FrmContacts frm = new FrmContacts(controller);
        frm.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                updateStatus();
                setVisible(true);
            }
        });
        frm.setLocationRelativeTo(this);
        frm.setVisible(true);
        setVisible(false); // navigation: the menu comes back when the form closes
    }

    private void openContactList() {
        FrmContactList frm = new FrmContactList(controller);
        frm.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                updateStatus();
                setVisible(true);
            }
        });
        frm.setLocationRelativeTo(this);
        frm.setVisible(true);
        setVisible(false);
    }

    private void exitApp() {
        int option = JOptionPane.showConfirmDialog(this, "Do you want to exit?", "Exit",
                JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private void updateStatus() {
        lblStatus.setText("Saved contacts: " + controller.count());
    }

    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            // default look and feel is fine
        }
        java.awt.EventQueue.invokeLater(() -> new FrmMain().setVisible(true));
    }
}
