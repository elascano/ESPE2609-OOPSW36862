package ec.ecu.espe.contactsbook.view;

import ec.ecu.espe.contactsbook.utils.LoginValidator;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

/**
 * Ventana de inicio de sesión. Si el usuario y la contraseña son correctos,
 * abre la ventana principal; CANCEL regresa a la pantalla de bienvenida.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class FrmLogin extends JFrame {

    private final JTextField txtUserName = new JTextField(18);
    private final JPasswordField pwdPassword = new JPasswordField(18);
    private final JComboBox<String> cmbUserType = new JComboBox<>(new String[]{"Manager", "Friend"});
    private final JButton btnLogin = new JButton("LOGIN");
    private final JButton btnCancel = new JButton("CANCEL");

    public FrmLogin() {
        setTitle("Login to Contacts");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        buildContent();
        btnLogin.addActionListener(evt -> btnLoginActionPerformed());
        btnCancel.addActionListener(evt -> btnCancelActionPerformed());
        getRootPane().setDefaultButton(btnLogin);
        pack();
        setLocationRelativeTo(null);
    }

    private void buildContent() {
        JLabel lblTitle = new JLabel("LOGIN TO CONTACTS", SwingConstants.CENTER);
        lblTitle.setFont(lblTitle.getFont().deriveFont(Font.BOLD, 20f));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 20, 5, 20));

        JPanel pnlData = new JPanel(new GridBagLayout());
        pnlData.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        addRow(pnlData, 0, "User Name:", txtUserName);
        addRow(pnlData, 1, "Password:", pwdPassword);
        addRow(pnlData, 2, "Type:", cmbUserType);

        JPanel pnlButtons = new JPanel();
        pnlButtons.setBorder(BorderFactory.createEmptyBorder(5, 0, 18, 0));
        pnlButtons.add(btnLogin);
        pnlButtons.add(btnCancel);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(lblTitle, BorderLayout.NORTH);
        getContentPane().add(pnlData, BorderLayout.CENTER);
        getContentPane().add(pnlButtons, BorderLayout.SOUTH);
    }

    private void addRow(JPanel panel, int row, String text, java.awt.Component field) {
        GridBagConstraints label = new GridBagConstraints();
        label.gridx = 0;
        label.gridy = row;
        label.anchor = GridBagConstraints.LINE_END;
        label.insets = new Insets(6, 0, 6, 10);
        panel.add(new JLabel(text), label);

        GridBagConstraints input = new GridBagConstraints();
        input.gridx = 1;
        input.gridy = row;
        input.fill = GridBagConstraints.HORIZONTAL;
        input.insets = new Insets(6, 0, 6, 0);
        panel.add(field, input);
    }

    private void btnLoginActionPerformed() {
        String userName = txtUserName.getText().trim();
        char[] password = pwdPassword.getPassword();
        try {
            if (userName.isEmpty() || password.length == 0) {
                JOptionPane.showMessageDialog(rootPane, "Ingrese el usuario y la contraseña.",
                        "Login", JOptionPane.WARNING_MESSAGE);
                (userName.isEmpty() ? txtUserName : pwdPassword).requestFocusInWindow();
                return;
            }
            if (LoginValidator.isValid(userName, password)) {
                new FrmContactsBook(userName, cmbUserType.getSelectedItem().toString()).setVisible(true);
                dispose();
                return;
            }
        } finally {
            Arrays.fill(password, '\0');
        }
        rejectLogin();
    }

    private void rejectLogin() {
        pwdPassword.setText("");
        JOptionPane.showMessageDialog(rootPane, "Usuario o contraseña incorrectos.",
                "Login", JOptionPane.ERROR_MESSAGE);
        txtUserName.requestFocusInWindow();
        txtUserName.selectAll();
    }

    private void btnCancelActionPerformed() {
        new ContactsBookSplashScreen().setVisible(true);
        dispose();
    }
}
