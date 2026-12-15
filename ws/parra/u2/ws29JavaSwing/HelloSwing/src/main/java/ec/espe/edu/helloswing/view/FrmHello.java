/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.helloswing.view;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class FrmHello extends JFrame {

    private final JTextField txtName = new JTextField(15);
    private final JLabel lblGreeting = new JLabel("Write your name and press Greet");

    public FrmHello() {
        super("Carlos's first Swing window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel pnlInput = new JPanel(new FlowLayout());
        pnlInput.add(new JLabel("Name:"));
        pnlInput.add(txtName);
        JButton btnGreet = new JButton("Greet");
        pnlInput.add(btnGreet);

        lblGreeting.setHorizontalAlignment(SwingConstants.CENTER);
        lblGreeting.setFont(new Font("Segoe UI", Font.BOLD, 16));

        add(pnlInput, BorderLayout.NORTH);
        add(lblGreeting, BorderLayout.CENTER);

        btnGreet.addActionListener(e -> greet());
        txtName.addActionListener(e -> greet());

        setSize(420, 160);
        setLocationRelativeTo(null);
    }

    private void greet() {
        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please write a name", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        lblGreeting.setText("Hello " + name + ", welcome to Java Swing!");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmHello().setVisible(true));
    }
}
