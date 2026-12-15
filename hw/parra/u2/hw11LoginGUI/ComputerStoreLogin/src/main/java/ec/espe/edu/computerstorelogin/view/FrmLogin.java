/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstorelogin.view;

import java.awt.*;
import javax.swing.*;
import ec.espe.edu.computerstorelogin.controller.LoginController;
import ec.espe.edu.computerstorelogin.model.User;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class FrmLogin extends JFrame {

    private final JTextField txtUser = new JTextField(15);
    private final JPasswordField txtPassword = new JPasswordField(15);
    private final JLabel lblMessage = new JLabel(" ");
    private final LoginController controller = new LoginController();

    public FrmLogin() {
        super("Carlos Computers Store - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JLabel lblTitle = new JLabel("Carlos Computers Store", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JPanel pnlForm = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0; c.gridy = 0;
        pnlForm.add(new JLabel("User:"), c);
        c.gridx = 1;
        pnlForm.add(txtUser, c);
        c.gridx = 0; c.gridy = 1;
        pnlForm.add(new JLabel("Password:"), c);
        c.gridx = 1;
        pnlForm.add(txtPassword, c);

        JButton btnLogin = new JButton("Log in");
        JButton btnExit = new JButton("Exit");
        JPanel pnlButtons = new JPanel(new FlowLayout());
        pnlButtons.add(btnLogin);
        pnlButtons.add(btnExit);

        lblMessage.setForeground(Color.RED);
        lblMessage.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel pnlSouth = new JPanel(new BorderLayout());
        pnlSouth.add(lblMessage, BorderLayout.NORTH);
        pnlSouth.add(pnlButtons, BorderLayout.SOUTH);

        JPanel pnlMain = new JPanel(new BorderLayout(10, 10));
        pnlMain.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        pnlMain.add(lblTitle, BorderLayout.NORTH);
        pnlMain.add(pnlForm, BorderLayout.CENTER);
        pnlMain.add(pnlSouth, BorderLayout.SOUTH);
        setContentPane(pnlMain);

        btnLogin.addActionListener(e -> login());
        txtPassword.addActionListener(e -> login());
        btnExit.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(btnLogin);

        pack();
        setLocationRelativeTo(null);
    }

    private void login() {
        String userName = txtUser.getText().trim();
        String password = new String(txtPassword.getPassword());
        if (userName.isEmpty() || password.isEmpty()) {
            lblMessage.setText("Write your user and password");
            return;
        }
        User user = controller.login(userName, password);
        if (user != null) {
            JOptionPane.showMessageDialog(this, "Welcome " + user.getUserName() + " (" + user.getRole() + ")");
            new FrmMainMenu(user).setVisible(true);
            dispose();
            return;
        }
        txtPassword.setText("");
        if (controller.isBlocked()) {
            JOptionPane.showMessageDialog(this, "Too many failed attempts, the application will close", "Blocked", JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        }
        lblMessage.setText("Wrong user or password. Remaining attempts: " + controller.getRemainingAttempts());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmLogin().setVisible(true));
    }
}
