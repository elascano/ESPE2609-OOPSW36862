package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.controller.ContactController;
import ec.edu.espe.contactsbook.model.Contact;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Date;

public class FrmContacts extends JFrame {

    private final ContactController controller;

    // Columna Izquierda
    private JTextField txtId;
    private JTextField txtFullName;
    private JTextField txtEmail;
    private JTextField txtCellPhoneNumber;
    private JTextField txtInstagram;
    private JTextField txtFacebook;
    private JCheckBox chkKnown;

    // Columna Derecha
    private JComboBox<String> cmbTypeOfContact;
    private JComboBox<String> cmbGender;
    private JTextField txtBirthDate;
    private JList<String> lstHobbies;
    private JTextArea txaComments;

    // Botones inferiores
    private JButton btnSave;
    private JButton btnCancel;

    public FrmContacts() {
        controller = new ContactController();
        initComponents();
    }

    private void initComponents() {
        setTitle("FrmContacts");
        setSize(760, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. pnlTitle: ADD CONTACT
        JPanel pnlTitle = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 15));
        JLabel lblTitle = new JLabel("ADD CONTACT");
        lblTitle.setFont(new Font("SansSerif", Font.PLAIN, 15));
        pnlTitle.add(lblTitle);
        add(pnlTitle, BorderLayout.NORTH);

        // 2. pnlData
        JPanel pnlData = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 12, 7, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Controles Izquierda
        txtId = new JTextField(6);
        txtFullName = new JTextField(16);
        txtEmail = new JTextField(16);
        txtCellPhoneNumber = new JTextField(16);
        txtInstagram = new JTextField(16);
        txtFacebook = new JTextField(16);
        chkKnown = new JCheckBox("Yes", false);

        // Controles Derecha
        cmbTypeOfContact = new JComboBox<>(new String[]{"Friend", "Family", "HighSchool", "Job", "Team mate", "Gym"});
        cmbGender = new JComboBox<>(new String[]{"M", "F"});
        txtBirthDate = new JTextField(14);

        lstHobbies = new JList<>(new String[]{
            "Play the guitar",
            "Watch movies",
            "Play soccer",
            "Play Basketball",
            "Reading",
            "Cooking",
            "Running",
            "Swimming"
        });
        lstHobbies.setVisibleRowCount(8);
        JScrollPane scrHobbies = new JScrollPane(lstHobbies);

        txaComments = new JTextArea(3, 22);
        txaComments.setLineWrap(true);
        txaComments.setWrapStyleWord(true);
        JScrollPane scrComments = new JScrollPane(
                txaComments,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS
        );

        // --- COLUMNA IZQUIERDA ---
        addLabelRight(pnlData, gbc, "Id:", 0, 0);
        gbc.gridx = 1; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.WEST;
        pnlData.add(txtId, gbc);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addLabelRight(pnlData, gbc, "Full Name:", 0, 1);
        gbc.gridx = 1; gbc.gridy = 1;
        pnlData.add(txtFullName, gbc);

        addLabelRight(pnlData, gbc, "Email:", 0, 2);
        gbc.gridx = 1; gbc.gridy = 2;
        pnlData.add(txtEmail, gbc);

        addLabelRight(pnlData, gbc, "Cell Phone Number:", 0, 3);
        gbc.gridx = 1; gbc.gridy = 3;
        pnlData.add(txtCellPhoneNumber, gbc);

        addLabelRight(pnlData, gbc, "Instagram:", 0, 4);
        gbc.gridx = 1; gbc.gridy = 4;
        pnlData.add(txtInstagram, gbc);

        addLabelRight(pnlData, gbc, "Facebook:", 0, 5);
        gbc.gridx = 1; gbc.gridy = 5;
        pnlData.add(txtFacebook, gbc);

        addLabelRight(pnlData, gbc, "Known:", 0, 6);
        gbc.gridx = 1; gbc.gridy = 6;
        pnlData.add(chkKnown, gbc);

        // --- COLUMNA DERECHA ---
        addLabelRight(pnlData, gbc, "Type:", 2, 0);
        gbc.gridx = 3; gbc.gridy = 0;
        pnlData.add(cmbTypeOfContact, gbc);

        addLabelRight(pnlData, gbc, "Gender:", 2, 2);
        gbc.gridx = 3; gbc.gridy = 2;
        pnlData.add(cmbGender, gbc);

        addLabelRight(pnlData, gbc, "Birth Date:", 2, 3);
        gbc.gridx = 3; gbc.gridy = 3;
        pnlData.add(txtBirthDate, gbc);

        addLabelRight(pnlData, gbc, "Hobbies:", 2, 4);
        gbc.gridx = 3; gbc.gridy = 4; gbc.gridheight = 3;
        pnlData.add(scrHobbies, gbc);
        gbc.gridheight = 1;

        addLabelRight(pnlData, gbc, "Comments:", 2, 7);
        gbc.gridx = 3; gbc.gridy = 7;
        pnlData.add(scrComments, gbc);

        add(pnlData, BorderLayout.CENTER);

        // 3. pnlButtons (Solo Save y Cancel)
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 90, 18));
        btnSave = new JButton("Save");
        btnCancel = new JButton("Cancel");

        pnlButtons.add(btnSave);
        pnlButtons.add(btnCancel);

        add(pnlButtons, BorderLayout.SOUTH);

        // Eventos
        btnSave.addActionListener(evt -> btnSaveActionPerformed(evt));
        btnCancel.addActionListener(evt -> btnCancelActionPerformed(evt));
    }

    private void addLabelRight(JPanel panel, GridBagConstraints gbc, String text, int x, int y) {
        JLabel label = new JLabel(text, SwingConstants.RIGHT);
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(label, gbc);
        gbc.anchor = GridBagConstraints.CENTER;
    }

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {
        Contact contact;
        int id;
        String fullName;
        String email;
        String cellPhoneNumber;
        String instagram;
        String facebook;
        boolean isKnown;
        String type; //Family/HighSchool/Job/Team mate/Gym/Friend
        char gender; //male/female
        ArrayList<String> hobbies;
        Date birthDate;
        String comments;

        id = Integer.parseInt(txtId.getText());
        fullName = txtFullName.getText();
        email = txtEmail.getText();
        cellPhoneNumber = txtCellPhoneNumber.getText();
        instagram = txtInstagram.getText();
        facebook = txtFacebook.getText();
        isKnown = chkKnown.isSelected();
        type = cmbTypeOfContact.getSelectedItem().toString();
        gender = cmbGender.getSelectedItem().toString().charAt(0);
        hobbies = new ArrayList<>(lstHobbies.getSelectedValuesList());
        birthDate = new Date();
        comments = txaComments.getText();

        contact = new Contact(id, fullName, email, cellPhoneNumber, instagram, facebook, isKnown, type, gender, hobbies, birthDate, comments);
        controller.addContact(contact);
        JOptionPane.showMessageDialog(rootPane, contact);
    }

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {
        clearForm();
    }

    private void clearForm() {
        txtId.setText("");
        txtFullName.setText("");
        txtEmail.setText("");
        txtCellPhoneNumber.setText("");
        txtInstagram.setText("");
        txtFacebook.setText("");
        chkKnown.setSelected(false);
        cmbTypeOfContact.setSelectedIndex(0);
        cmbGender.setSelectedIndex(0);
        txtBirthDate.setText("");
        lstHobbies.clearSelection();
        txaComments.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmContacts().setVisible(true));
    }
}