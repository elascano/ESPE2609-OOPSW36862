package ec.ecu.espe.contactsbook.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.WindowConstants;

/**
 * Pantalla de bienvenida: muestra el nombre de la aplicación, el equipo,
 * el copyright y la versión. CONTINUE lleva al login.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class ContactsBookSplashScreen extends JFrame {

    public static final String APP_NAME = "Andres's Contact Book";
    public static final String TEAM = "ByteWorks Developers";
    public static final String COPYRIGHT = "(C) 2026";
    public static final String VERSION = "0.9.0";

    private final JButton btnContinue = new JButton("CONTINUE");

    public ContactsBookSplashScreen() {
        setTitle("Contacts Book");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        buildContent();
        btnContinue.addActionListener(evt -> btnContinueActionPerformed());
        getRootPane().setDefaultButton(btnContinue);
        setSize(520, 340);
        setLocationRelativeTo(null);
    }

    private void buildContent() {
        JPanel pnlInfo = new JPanel();
        pnlInfo.setLayout(new BoxLayout(pnlInfo, BoxLayout.Y_AXIS));
        pnlInfo.setBorder(BorderFactory.createEmptyBorder(45, 20, 10, 20));
        pnlInfo.add(centered(createLabel(APP_NAME, Font.BOLD, 26)));
        pnlInfo.add(Box.createVerticalStrut(18));
        pnlInfo.add(centered(createLabel(TEAM, Font.PLAIN, 15)));
        pnlInfo.add(Box.createVerticalStrut(30));
        pnlInfo.add(centered(createLabel(COPYRIGHT, Font.PLAIN, 13)));
        pnlInfo.add(Box.createVerticalStrut(6));
        JLabel lblVersion = createLabel("Version " + VERSION, Font.PLAIN, 13);
        lblVersion.setForeground(Color.GRAY);
        pnlInfo.add(centered(lblVersion));

        JPanel pnlButtons = new JPanel();
        pnlButtons.setBorder(BorderFactory.createEmptyBorder(0, 0, 25, 0));
        pnlButtons.add(btnContinue);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(pnlInfo, BorderLayout.CENTER);
        getContentPane().add(pnlButtons, BorderLayout.SOUTH);
    }

    private JLabel createLabel(String text, int style, int size) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(style, (float) size));
        return label;
    }

    private Component centered(JLabel label) {
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    private void btnContinueActionPerformed() {
        new FrmLogin().setVisible(true);
        dispose();
    }

    /**
     * Punto de entrada de la aplicación.
     *
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ContactsBookSplashScreen.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new ContactsBookSplashScreen().setVisible(true));
    }
}
