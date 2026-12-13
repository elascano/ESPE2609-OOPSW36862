/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstorelogin.view;

import java.awt.*;
import javax.swing.*;
import ec.espe.edu.computerstorelogin.model.User;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class FrmMainMenu extends JFrame {

    public FrmMainMenu(User user) {
        super("Carlos Computers Store - Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu mnuFile = new JMenu("File");
        JMenuItem itmLogout = new JMenuItem("Log out");
        JMenuItem itmExit = new JMenuItem("Exit");
        mnuFile.add(itmLogout);
        mnuFile.addSeparator();
        mnuFile.add(itmExit);
        JMenu mnuStore = new JMenu("Store");
        JMenuItem itmProducts = new JMenuItem("Products");
        JMenuItem itmCustomers = new JMenuItem("Customers");
        JMenuItem itmReports = new JMenuItem("Reports");
        mnuStore.add(itmProducts);
        mnuStore.add(itmCustomers);
        mnuStore.add(itmReports);
        itmReports.setEnabled("admin".equals(user.getRole()));
        menuBar.add(mnuFile);
        menuBar.add(mnuStore);
        setJMenuBar(menuBar);

        JLabel lblWelcome = new JLabel("Welcome " + user.getUserName() + " - role: " + user.getRole(), SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(lblWelcome, BorderLayout.CENTER);

        itmLogout.addActionListener(e -> {
            dispose();
            new FrmLogin().setVisible(true);
        });
        itmExit.addActionListener(e -> System.exit(0));
        itmProducts.addActionListener(e -> JOptionPane.showMessageDialog(this, "Products module (see hw10GUIButtons)"));
        itmCustomers.addActionListener(e -> JOptionPane.showMessageDialog(this, "Customers module (see hw09GUI)"));
        itmReports.addActionListener(e -> JOptionPane.showMessageDialog(this, "Reports module, only for admin"));

        setSize(520, 300);
        setLocationRelativeTo(null);
    }
}
