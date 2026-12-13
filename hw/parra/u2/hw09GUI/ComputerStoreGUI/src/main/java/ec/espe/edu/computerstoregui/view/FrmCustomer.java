/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstoregui.view;

import java.awt.*;
import javax.swing.*;
import ec.espe.edu.computerstoregui.model.Customer;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class FrmCustomer extends JFrame {

    private final JTextField txtId = new JTextField(10);
    private final JTextField txtName = new JTextField(20);
    private final JSpinner spnAge = new JSpinner(new SpinnerNumberModel(18, 1, 120, 1));
    private final JComboBox<String> cmbCity = new JComboBox<>(new String[]{"Quito", "Guayaquil", "Cuenca", "Sangolqui", "Ambato"});
    private final JRadioButton rbtLaptop = new JRadioButton("Laptop", true);
    private final JRadioButton rbtDesktop = new JRadioButton("Desktop");
    private final JRadioButton rbtAccessories = new JRadioButton("Accessories");
    private final JCheckBox chkNewsletter = new JCheckBox("I want to receive offers");
    private final JTextArea txaCustomers = new JTextArea(8, 40);
    private final List<Customer> customers = new ArrayList<>();

    public FrmCustomer() {
        super("Carlos Computers Store - Customer Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ButtonGroup grpProduct = new ButtonGroup();
        grpProduct.add(rbtLaptop);
        grpProduct.add(rbtDesktop);
        grpProduct.add(rbtAccessories);
        JPanel pnlProduct = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pnlProduct.add(rbtLaptop);
        pnlProduct.add(rbtDesktop);
        pnlProduct.add(rbtAccessories);

        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBorder(BorderFactory.createTitledBorder("Customer data"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;
        addRow(pnlForm, c, 0, "Id:", txtId);
        addRow(pnlForm, c, 1, "Name:", txtName);
        addRow(pnlForm, c, 2, "Age:", spnAge);
        addRow(pnlForm, c, 3, "City:", cmbCity);
        addRow(pnlForm, c, 4, "Preferred product:", pnlProduct);
        addRow(pnlForm, c, 5, "", chkNewsletter);

        JButton btnSave = new JButton("Save");
        JButton btnClear = new JButton("Clear");
        JPanel pnlButtons = new JPanel(new FlowLayout());
        pnlButtons.add(btnSave);
        pnlButtons.add(btnClear);

        txaCustomers.setEditable(false);
        JScrollPane scrCustomers = new JScrollPane(txaCustomers);
        scrCustomers.setBorder(BorderFactory.createTitledBorder("Registered customers"));

        JPanel pnlTop = new JPanel(new BorderLayout());
        pnlTop.add(pnlForm, BorderLayout.CENTER);
        pnlTop.add(pnlButtons, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(pnlTop, BorderLayout.NORTH);
        add(scrCustomers, BorderLayout.CENTER);

        btnSave.addActionListener(e -> saveCustomer());
        btnClear.addActionListener(e -> clearForm());

        pack();
        setLocationRelativeTo(null);
    }

    private void addRow(JPanel panel, GridBagConstraints c, int row, String label, JComponent field) {
        c.gridx = 0;
        c.gridy = row;
        panel.add(new JLabel(label), c);
        c.gridx = 1;
        panel.add(field, c);
    }

    private String getSelectedProduct() {
        if (rbtDesktop.isSelected()) {
            return "Desktop";
        }
        if (rbtAccessories.isSelected()) {
            return "Accessories";
        }
        return "Laptop";
    }

    private void saveCustomer() {
        int id;
        try {
            id = Integer.parseInt(txtId.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "The id must be a number", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "The name is required", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Customer customer = new Customer(id, name, (Integer) spnAge.getValue(),
                (String) cmbCity.getSelectedItem(), getSelectedProduct(), chkNewsletter.isSelected());
        customers.add(customer);
        txaCustomers.append(customer + "\n");
        JOptionPane.showMessageDialog(this, "Customer " + name + " saved");
        clearForm();
    }

    private void clearForm() {
        txtId.setText("");
        txtName.setText("");
        spnAge.setValue(18);
        cmbCity.setSelectedIndex(0);
        rbtLaptop.setSelected(true);
        chkNewsletter.setSelected(false);
        txtId.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmCustomer().setVisible(true));
    }
}
