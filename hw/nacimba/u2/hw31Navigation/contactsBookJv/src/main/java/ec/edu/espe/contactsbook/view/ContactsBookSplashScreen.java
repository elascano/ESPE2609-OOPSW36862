package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.controller.ContactController;
import ec.edu.espe.contactsbook.controller.UserController;
import ec.edu.espe.contactsbook.utils.UiUtils;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/**
 * Splash screen: loads the data with a progress bar and then enables CONTINUE.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class ContactsBookSplashScreen extends JFrame {

    private final JProgressBar progress = new JProgressBar(0, 100);
    private final JLabel lblStatus = new JLabel("Starting...", SwingConstants.CENTER);
    private final JButton btnContinue = new JButton("CONTINUE");
    private Timer timer;

    public ContactsBookSplashScreen() {
        setTitle("Contacts Book");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setUndecorated(true);
        initComponents();
        pack();
        setLocationRelativeTo(null);
        startLoading();
    }

    private void initComponents() {
        JPanel root = new JPanel(new BorderLayout(0, 10));
        root.setBackground(UiUtils.PRIMARY);
        root.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 2),
                BorderFactory.createEmptyBorder(24, 40, 20, 40)));

        JLabel lblTitle = new JLabel("Mateo's Contact Book", SwingConstants.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 30));
        lblTitle.setForeground(Color.WHITE);
        JLabel lblSubtitle = new JLabel("OOP Java Developers for fun", SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("SansSerif", Font.ITALIC, 15));
        lblSubtitle.setForeground(new Color(0xDD, 0xE6, 0xF0));
        JPanel top = new JPanel(new GridLayout(2, 1, 0, 6));
        top.setOpaque(false);
        top.add(lblTitle);
        top.add(lblSubtitle);

        progress.setStringPainted(true);
        lblStatus.setForeground(Color.WHITE);
        btnContinue.setEnabled(false);
        btnContinue.addActionListener(e -> btnContinueActionPerformed());
        JButton btnExit = UiUtils.button("EXIT", e -> System.exit(0));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttons.setOpaque(false);
        buttons.add(btnContinue);
        buttons.add(btnExit);
        getRootPane().setDefaultButton(btnContinue);

        JPanel center = new JPanel(new GridLayout(3, 1, 0, 8));
        center.setOpaque(false);
        center.add(lblStatus);
        center.add(progress);
        center.add(buttons);

        JLabel lblCopyright = new JLabel("(C) 2026", SwingConstants.LEFT);
        JLabel lblVersion = new JLabel("0.9.0", SwingConstants.RIGHT);
        lblCopyright.setForeground(Color.WHITE);
        lblVersion.setForeground(Color.WHITE);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(lblCopyright, BorderLayout.WEST);
        bottom.add(lblVersion, BorderLayout.EAST);

        root.add(top, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);
        root.add(bottom, BorderLayout.SOUTH);
        setContentPane(root);
        root.setPreferredSize(new java.awt.Dimension(480, 260));
    }

    private void startLoading() {
        timer = new Timer(30, e -> {
            int value = progress.getValue() + 2;
            progress.setValue(value);
            if (value == 20) {
                lblStatus.setText("Loading users...");
                UserController.getInstance();
            } else if (value == 60) {
                lblStatus.setText("Loading contacts...");
                ContactController.getInstance();
            } else if (value >= 100) {
                timer.stop();
                lblStatus.setText("Ready");
                btnContinue.setEnabled(true);
                btnContinue.requestFocusInWindow();
            }
        });
        timer.start();
    }

    private void btnContinueActionPerformed() {
        FrmLogin frmLogin = new FrmLogin();
        frmLogin.setLocationRelativeTo(null);
        frmLogin.setVisible(true);
        dispose();
    }

    public static void main(String[] args) {
        UiUtils.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new ContactsBookSplashScreen().setVisible(true));
    }
}
