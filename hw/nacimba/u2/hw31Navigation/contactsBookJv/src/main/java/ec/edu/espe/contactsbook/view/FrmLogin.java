package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.controller.UserController;
import ec.edu.espe.contactsbook.model.User;
import ec.edu.espe.contactsbook.utils.Session;
import ec.edu.espe.contactsbook.utils.UiUtils;
import ec.edu.espe.contactsbook.utils.Validator;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Login screen. The users are read from data/users.csv through UserController.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class FrmLogin extends JFrame {

    private static final int MAX_ATTEMPTS = 3;

    private final JTextField txtUserName = new JTextField(16);
    private final JPasswordField pwdPassword = new JPasswordField(16);
    private final JComboBox<String> cmbUserType
            = new JComboBox<>(new String[]{User.MANAGER, User.FRIEND});
    private final JCheckBox chkShow = new JCheckBox("Show password");
    private final JLabel lblMessage = new JLabel(" ");
    private final JButton btnLogin = new JButton("Login");
    private int attempts;

    public FrmLogin() {
        setTitle("Contacts Book - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initComponents();
        UiUtils.restrictInput(txtUserName, "[A-Za-z0-9_]*", 20);
        UiUtils.restrictInput(pwdPassword, "\\S*", 20);
        txtUserName.setToolTipText("3 to 20 letters, numbers or _");
        pwdPassword.setToolTipText("4 to 20 characters, no spaces");
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        add(UiUtils.titlePanel("LOGIN TO CONTACTS"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(18, 30, 6, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(new JLabel("User Name:"), gbc);
        gbc.gridx = 1;
        form.add(txtUserName, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        form.add(pwdPassword, gbc);
        gbc.gridx = 1;
        gbc.gridy = 2;
        form.add(chkShow, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        form.add(new JLabel("Type:"), gbc);
        gbc.gridx = 1;
        form.add(cmbUserType, gbc);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        lblMessage.setForeground(Color.RED);
        form.add(lblMessage, gbc);
        add(form, BorderLayout.CENTER);

        JButton btnCancel = UiUtils.button("Cancel", e -> System.exit(0));
        btnLogin.addActionListener(e -> btnLoginActionPerformed());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 12));
        buttons.add(btnLogin);
        buttons.add(btnCancel);
        add(buttons, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(btnLogin);

        char echo = pwdPassword.getEchoChar();
        chkShow.addActionListener(e -> pwdPassword.setEchoChar(chkShow.isSelected() ? (char) 0 : echo));
    }

    private void btnLoginActionPerformed() {
        String user = txtUserName.getText();
        char[] passwordChars = pwdPassword.getPassword();
        String password = new String(passwordChars);
        Arrays.fill(passwordChars, ' ');

        boolean userOk = Validator.isValidUserName(user);
        boolean passwordOk = Validator.isValidPassword(password);
        UiUtils.markInvalid(txtUserName, !userOk);
        UiUtils.markInvalid(pwdPassword, !passwordOk);
        if (!userOk) {
            lblMessage.setText("User name: 3 to 20 letters, numbers or _");
            txtUserName.requestFocus();
            return;
        }
        if (!passwordOk) {
            lblMessage.setText("Password: 4 to 20 characters, no spaces");
            pwdPassword.requestFocus();
            return;
        }

        User logged = UserController.getInstance()
                .authenticate(user, password, (String) cmbUserType.getSelectedItem());
        if (logged != null) {
            Session.setUser(logged);
            AppNavigator.showMenu(this);
            return;
        }
        attempts++;
        pwdPassword.setText("");
        if (attempts >= MAX_ATTEMPTS) {
            UiUtils.showError(this, "Too many wrong attempts. The program will close.");
            System.exit(0);
        }
        lblMessage.setText("User, password or type are wrong (attempt " + attempts + " of " + MAX_ATTEMPTS + ")");
        pwdPassword.requestFocus();
    }

    public static void main(String[] args) {
        UiUtils.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new FrmLogin().setVisible(true));
    }
}
