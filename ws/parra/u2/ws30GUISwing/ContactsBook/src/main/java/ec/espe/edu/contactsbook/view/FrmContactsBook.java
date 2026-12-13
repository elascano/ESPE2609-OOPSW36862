/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.contactsbook.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ec.espe.edu.contactsbook.controller.ContactFileManager;
import ec.espe.edu.contactsbook.model.Contact;
import java.util.List;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class FrmContactsBook extends JFrame {

    private final JTextField txtName = new JTextField(18);
    private final JTextField txtPhone = new JTextField(18);
    private final JTextField txtEmail = new JTextField(18);
    private final DefaultTableModel tableModel = new DefaultTableModel(new String[]{"Name", "Phone", "Email"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tblContacts = new JTable(tableModel);
    private final ContactFileManager fileManager = new ContactFileManager("contacts.csv");
    private final List<Contact> contacts;

    public FrmContactsBook(String userName) {
        super("Contacts Book - " + userName);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        contacts = fileManager.load();

        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBorder(BorderFactory.createTitledBorder("Contact"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;
        addRow(pnlForm, c, 0, "Name:", txtName);
        addRow(pnlForm, c, 1, "Phone:", txtPhone);
        addRow(pnlForm, c, 2, "Email:", txtEmail);

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");
        JPanel pnlButtons = new JPanel(new FlowLayout());
        pnlButtons.add(btnAdd);
        pnlButtons.add(btnUpdate);
        pnlButtons.add(btnDelete);
        pnlButtons.add(btnClear);

        JPanel pnlTop = new JPanel(new BorderLayout());
        pnlTop.add(pnlForm, BorderLayout.CENTER);
        pnlTop.add(pnlButtons, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(pnlTop, BorderLayout.NORTH);
        add(new JScrollPane(tblContacts), BorderLayout.CENTER);

        btnAdd.addActionListener(e -> addContact());
        btnUpdate.addActionListener(e -> updateContact());
        btnDelete.addActionListener(e -> deleteContact());
        btnClear.addActionListener(e -> clearForm());
        tblContacts.getSelectionModel().addListSelectionListener(e -> showSelected());

        refreshTable();
        setSize(560, 460);
        setLocationRelativeTo(null);
    }

    private void addRow(JPanel panel, GridBagConstraints c, int row, String label, JComponent field) {
        c.gridx = 0;
        c.gridy = row;
        panel.add(new JLabel(label), c);
        c.gridx = 1;
        panel.add(field, c);
    }

    private Contact readForm() {
        String name = txtName.getText().trim();
        String phone = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();
        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and phone are required", "Warning", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (!phone.matches("\\d{7,10}")) {
            JOptionPane.showMessageDialog(this, "The phone must have 7 to 10 digits", "Warning", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (!email.isEmpty() && !email.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.]+$")) {
            JOptionPane.showMessageDialog(this, "The email is not valid", "Warning", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return new Contact(name, phone, email);
    }

    private void addContact() {
        Contact contact = readForm();
        if (contact == null) {
            return;
        }
        contacts.add(contact);
        saveAndRefresh();
        clearForm();
    }

    private void updateContact() {
        int row = tblContacts.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a contact in the table first");
            return;
        }
        Contact contact = readForm();
        if (contact == null) {
            return;
        }
        contacts.set(row, contact);
        saveAndRefresh();
    }

    private void deleteContact() {
        int row = tblContacts.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a contact in the table first");
            return;
        }
        int option = JOptionPane.showConfirmDialog(this, "Delete " + contacts.get(row).getName() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            contacts.remove(row);
            saveAndRefresh();
            clearForm();
        }
    }

    private void showSelected() {
        int row = tblContacts.getSelectedRow();
        if (row >= 0) {
            Contact contact = contacts.get(row);
            txtName.setText(contact.getName());
            txtPhone.setText(contact.getPhone());
            txtEmail.setText(contact.getEmail());
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        tblContacts.clearSelection();
        txtName.requestFocus();
    }

    private void saveAndRefresh() {
        fileManager.save(contacts);
        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Contact contact : contacts) {
            tableModel.addRow(new Object[]{contact.getName(), contact.getPhone(), contact.getEmail()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmContactsBook("Carlos Parra").setVisible(true));
    }
}
