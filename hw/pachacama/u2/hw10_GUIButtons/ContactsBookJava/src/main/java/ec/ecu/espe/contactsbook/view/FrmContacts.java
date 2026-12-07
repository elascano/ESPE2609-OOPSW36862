/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ec.ecu.espe.contactsbook.view;

import ec.ecu.espe.contactsbook.model.Contact;
import ec.ecu.espe.contactsbook.utils.ContactValidator;
import ec.ecu.espe.contactsbook.utils.InputFilter;
import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Stream;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.border.Border;
import javax.swing.text.AbstractDocument;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.DocumentFilter;
import javax.swing.text.JTextComponent;
import javax.swing.text.MaskFormatter;

/**
 *
 * @author Andres Pachacama, Byte Work, @ESPE
 */
public class FrmContacts extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmContacts.class.getName());

    private static final Color INVALID_COLOR = new Color(211, 47, 47);
    private static final Color VALID_COLOR = new Color(46, 125, 50);
    private static final Border INVALID_BORDER = createFieldBorder(INVALID_COLOR);
    private static final Border VALID_BORDER = createFieldBorder(VALID_COLOR);
    private static final String DEFAULT_BORDER_KEY = "defaultBorder";

    /**
     * Creates new form FrmContacts
     */
    public FrmContacts() {
        initComponents();
        configureValidations();
        btnCancel.addActionListener(this::btnCancelActionPerformed);
    }

    // ------------------------------------------------------------------
    // Configuración de los campos (se ejecuta una sola vez)
    // ------------------------------------------------------------------

    private void configureValidations() {
        rememberDefaultBorders();
        configureIdField();
        configureFullNameField();
        configureCellPhoneField();
        configureEmailField();
        configureBirthDateField();
    }

    private void rememberDefaultBorders() {
        for (JComponent field : validatedFieldsInOrder()) {
            field.putClientProperty(DEFAULT_BORDER_KEY, field.getBorder());
        }
    }

    private void configureIdField() {
        applyFilter(txtId, InputFilter.digitsOnly(ContactValidator.ID_MAX_LENGTH));
        txtId.setToolTipText("Solo números, máximo " + ContactValidator.ID_MAX_LENGTH + " dígitos");
    }

    private void configureFullNameField() {
        applyFilter(txtFullName, InputFilter.lettersAndSpaces(ContactValidator.NAME_MAX_LENGTH));
        txtFullName.setToolTipText("Solo letras (se permiten tildes y ñ) y espacios");
    }

    private void configureCellPhoneField() {
        applyFilter(txtCellPhoneNumber, InputFilter.digitsOnly(ContactValidator.PHONE_LENGTH));
        txtCellPhoneNumber.setToolTipText("10 dígitos, por ejemplo 0991234567");
    }

    private void configureEmailField() {
        txtEmail.setToolTipText("Ejemplo: usuario@espe.edu.ec");
        validateOnFocusLost(txtEmail, this::validateEmail);
    }

    private void configureBirthDateField() {
        installDateMask();
        txtDate.setFocusLostBehavior(JFormattedTextField.PERSIST);
        txtDate.setToolTipText("Formato dd/MM/aaaa");
        validateOnFocusLost(txtDate, this::validateBirthDate);
    }

    private void installDateMask() {
        try {
            MaskFormatter dateMask = new MaskFormatter(ContactValidator.DATE_MASK);
            dateMask.setPlaceholderCharacter(ContactValidator.DATE_PLACEHOLDER);
            txtDate.setFormatterFactory(new DefaultFormatterFactory(dateMask));
        } catch (ParseException e) {
            logger.log(java.util.logging.Level.SEVERE, "Máscara de fecha inválida", e);
        }
    }

    private void applyFilter(JTextComponent field, DocumentFilter filter) {
        ((AbstractDocument) field.getDocument()).setDocumentFilter(filter);
    }

    /**
     * Al salir del campo solo se pinta el borde (sin JOptionPane): abrir un
     * diálogo modal dentro de focusLost roba el foco y genera ciclos molestos.
     * El mensaje completo se muestra al presionar SAVE.
     */
    private void validateOnFocusLost(JTextComponent field, Supplier<Optional<String>> validation) {
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent event) {
                if (hasUserInput(field)) {
                    validation.get();
                }
            }
        });
    }

    private boolean hasUserInput(JTextComponent field) {
        return field.getText().chars().anyMatch(Character::isLetterOrDigit);
    }

    // ------------------------------------------------------------------
    // Validaciones: cada método pinta el borde y devuelve el error, si hay
    // ------------------------------------------------------------------

    private List<String> validateForm() {
        return Stream.of(
                validateId(),
                validateFullName(),
                validateEmail(),
                validateCellPhone(),
                validateBirthDate())
                .flatMap(Optional::stream)
                .toList();
    }

    private Optional<String> validateId() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            return markInvalid(txtId, "El campo id es obligatorio.");
        }
        if (!ContactValidator.isValidId(id)) {
            return markInvalid(txtId, "El id debe ser un número mayor que 0.");
        }
        return markValid(txtId);
    }

    private Optional<String> validateFullName() {
        String fullName = txtFullName.getText().trim();
        if (fullName.isEmpty()) {
            return markInvalid(txtFullName, "El campo Full Name es obligatorio.");
        }
        if (!ContactValidator.isValidName(fullName)) {
            return markInvalid(txtFullName,
                    "Full Name solo admite letras y un único espacio entre palabras.");
        }
        return markValid(txtFullName);
    }

    private Optional<String> validateEmail() {
        String email = txtEmail.getText().trim();
        if (email.isEmpty()) {
            return markInvalid(txtEmail, "El campo Email es obligatorio.");
        }
        if (!ContactValidator.isValidEmail(email)) {
            return markInvalid(txtEmail,
                    "El Email \"" + email + "\" no tiene un formato válido (ejemplo: usuario@espe.edu.ec).");
        }
        return markValid(txtEmail);
    }

    private Optional<String> validateCellPhone() {
        String phone = txtCellPhoneNumber.getText().trim();
        if (phone.isEmpty()) {
            return markInvalid(txtCellPhoneNumber, "El campo Cell Phone Number es obligatorio.");
        }
        if (!ContactValidator.isValidPhone(phone)) {
            return markInvalid(txtCellPhoneNumber, "El celular debe tener "
                    + ContactValidator.PHONE_LENGTH + " dígitos y empezar con 09 (tiene " + phone.length() + ").");
        }
        return markValid(txtCellPhoneNumber);
    }

    private Optional<String> validateBirthDate() {
        try {
            LocalDate birthDate = ContactValidator.parseBirthDate(txtDate.getText());
            Optional<String> result = markValid(txtDate);
            txtDate.setToolTipText("Edad: " + ContactValidator.calculateAge(birthDate) + " años");
            return result;
        } catch (IllegalArgumentException e) {
            return markInvalid(txtDate, e.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Retroalimentación visual
    // ------------------------------------------------------------------

    private static Border createFieldBorder(Color color) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2),
                BorderFactory.createEmptyBorder(2, 4, 2, 4));
    }

    private Optional<String> markInvalid(JComponent field, String message) {
        field.setBorder(INVALID_BORDER);
        field.setToolTipText(message);
        return Optional.of(message);
    }

    private Optional<String> markValid(JComponent field) {
        field.setBorder(VALID_BORDER);
        field.setToolTipText(null);
        return Optional.empty();
    }

    private void restoreDefaultBorders() {
        for (JComponent field : validatedFieldsInOrder()) {
            field.setBorder((Border) field.getClientProperty(DEFAULT_BORDER_KEY));
        }
    }

    private void showValidationErrors(List<String> errors) {
        String message = "No se puede guardar el contacto. Corrija lo siguiente:\n\n• "
                + String.join("\n• ", errors);
        JOptionPane.showMessageDialog(rootPane, message, "Datos inválidos", JOptionPane.ERROR_MESSAGE);
        focusFirstInvalidField();
    }

    private void focusFirstInvalidField() {
        validatedFieldsInOrder().stream()
                .filter(field -> field.getBorder() == INVALID_BORDER)
                .findFirst()
                .ifPresent(JComponent::requestFocusInWindow);
    }

    private List<JComponent> validatedFieldsInOrder() {
        return List.of(txtId, txtFullName, txtEmail, txtCellPhoneNumber, txtDate);
    }

    // ------------------------------------------------------------------
    // Limpieza del formulario (botón CANCEL y después de guardar)
    // ------------------------------------------------------------------

    private boolean hasAnyInput() {
        boolean hasText = Stream.of(txtId, txtFullName, txtEmail, txtCellPhoneNumber, txtInstagram,
                txtFacebook, txtDate, txtaComments)
                .anyMatch(this::hasUserInput);
        return hasText || chkIsKnow.isSelected() || !lstHobbies.isSelectionEmpty();
    }

    private void clearForm() {
        txtId.setText("");
        txtFullName.setText("");
        txtEmail.setText("");
        txtCellPhoneNumber.setText("");
        txtInstagram.setText("");
        txtFacebook.setText("");
        chkIsKnow.setSelected(false);
        cmbTyperOfContact.setSelectedIndex(0);
        cmbGender.setSelectedIndex(0);
        lstHobbies.clearSelection();
        txtDate.setValue(null);
        txtDate.setText("");
        txtDate.setToolTipText("Formato dd/MM/aaaa");
        txtaComments.setText("");
        restoreDefaultBorders();
        txtId.requestFocusInWindow();
    }

    // ------------------------------------------------------------------
    // Construcción del modelo (solo se llama con datos ya validados)
    // ------------------------------------------------------------------

    private Contact buildContact() {
        int id = Integer.parseInt(txtId.getText().trim());
        String fullName = txtFullName.getText().trim();
        String email = txtEmail.getText().trim();
        String cellPhoneNumber = txtCellPhoneNumber.getText().trim();
        String instagram = txtInstagram.getText().trim();
        String facebook = txtFacebook.getText().trim();
        boolean isKnow = chkIsKnow.isSelected();
        String type = cmbTyperOfContact.getSelectedItem().toString().trim();
        char gender = cmbGender.getSelectedItem().toString().charAt(0);
        ArrayList<String> hobbies = new ArrayList<>(lstHobbies.getSelectedValuesList());
        LocalDate birthDay = ContactValidator.parseBirthDate(txtDate.getText());
        String comments = txtaComments.getText();

        return new Contact(id, fullName, email, cellPhoneNumber, instagram, facebook,
                isKnow, type, gender, hobbies, birthDay, comments);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTitle = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        pnlData = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        txtFullName = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtCellPhoneNumber = new javax.swing.JTextField();
        txtInstagram = new javax.swing.JTextField();
        txtFacebook = new javax.swing.JTextField();
        chkIsKnow = new javax.swing.JCheckBox();
        cmbTyperOfContact = new javax.swing.JComboBox<>();
        cmbGender = new javax.swing.JComboBox<>();
        txtDate = new javax.swing.JFormattedTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        lstHobbies = new javax.swing.JList<>();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtaComments = new javax.swing.JTextArea();
        pnlButtons = new javax.swing.JPanel();
        btnSave = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("ADD CONTACT");

        javax.swing.GroupLayout pnlTitleLayout = new javax.swing.GroupLayout(pnlTitle);
        pnlTitle.setLayout(pnlTitleLayout);
        pnlTitleLayout.setHorizontalGroup(
            pnlTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTitleLayout.createSequentialGroup()
                .addGap(321, 321, 321)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlTitleLayout.setVerticalGroup(
            pnlTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTitleLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel1)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        jLabel2.setText("id:");

        jLabel3.setText("Full Name:");

        jLabel4.setText("Email:");

        jLabel5.setText("Cell Phone Number:");

        jLabel6.setText("Instagram:");

        jLabel7.setText("Facebook:");

        jLabel8.setText("Know:");

        jLabel9.setText("Type:");

        jLabel10.setText("Gender:");

        jLabel11.setText("Hobbies:");

        jLabel12.setText("Birth Day:");

        jLabel13.setText("Comments:");

        chkIsKnow.setText("Yes");
        chkIsKnow.addActionListener(this::chkIsKnowActionPerformed);

        cmbTyperOfContact.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Friend ", "Gym ", "High School", "Job", " " }));
        cmbTyperOfContact.addActionListener(this::cmbTyperOfContactActionPerformed);

        cmbGender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "F", "M" }));

        lstHobbies.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "The guitar ", "The listen to music ", "The basketball ", "The soccer", " " };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(lstHobbies);

        txtaComments.setColumns(20);
        txtaComments.setRows(5);
        jScrollPane3.setViewportView(txtaComments);

        javax.swing.GroupLayout pnlDataLayout = new javax.swing.GroupLayout(pnlData);
        pnlData.setLayout(pnlDataLayout);
        pnlDataLayout.setHorizontalGroup(
            pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDataLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(pnlDataLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtFullName, javax.swing.GroupLayout.DEFAULT_SIZE, 155, Short.MAX_VALUE)
                            .addComponent(txtId)))
                    .addGroup(pnlDataLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlDataLayout.createSequentialGroup()
                                .addComponent(chkIsKnow, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 77, Short.MAX_VALUE))
                            .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCellPhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtInstagram, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFacebook, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(72, 72, 72)
                .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11)
                    .addComponent(jLabel9)
                    .addComponent(jLabel12)
                    .addComponent(jLabel13))
                .addGap(18, 18, 18)
                .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(cmbTyperOfContact, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbGender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 165, Short.MAX_VALUE)
                        .addComponent(txtDate))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(124, Short.MAX_VALUE))
        );
        pnlDataLayout.setVerticalGroup(
            pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDataLayout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlDataLayout.createSequentialGroup()
                        .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(txtFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(14, 14, 14)
                        .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCellPhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(18, 18, 18)
                        .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtInstagram, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(10, 10, 10)
                        .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlDataLayout.createSequentialGroup()
                                .addComponent(txtFacebook, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)
                                .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel8)
                                    .addComponent(chkIsKnow)))
                            .addGroup(pnlDataLayout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel12)
                                    .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel13)
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(pnlDataLayout.createSequentialGroup()
                        .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(cmbTyperOfContact, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(cmbGender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(38, 38, 38)
                        .addGroup(pnlDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(109, Short.MAX_VALUE))
        );

        btnSave.setText("SAVE");
        btnSave.addActionListener(this::btnSaveActionPerformed);

        btnCancel.setText("CANCEL");

        javax.swing.GroupLayout pnlButtonsLayout = new javax.swing.GroupLayout(pnlButtons);
        pnlButtons.setLayout(pnlButtonsLayout);
        pnlButtonsLayout.setHorizontalGroup(
            pnlButtonsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlButtonsLayout.createSequentialGroup()
                .addGap(225, 225, 225)
                .addComponent(btnSave)
                .addGap(76, 76, 76)
                .addComponent(btnCancel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlButtonsLayout.setVerticalGroup(
            pnlButtonsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlButtonsLayout.createSequentialGroup()
                .addContainerGap(53, Short.MAX_VALUE)
                .addGroup(pnlButtonsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave)
                    .addComponent(btnCancel))
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pnlButtons, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlData, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlData, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(pnlButtons, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void chkIsKnowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkIsKnowActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_chkIsKnowActionPerformed

    private void cmbTyperOfContactActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTyperOfContactActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTyperOfContactActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        List<String> errors = validateForm();
        if (!errors.isEmpty()) {
            showValidationErrors(errors);
            return;
        }

        Contact contact = buildContact();
        JOptionPane.showMessageDialog(rootPane, contact, "Contacto guardado", JOptionPane.INFORMATION_MESSAGE);
        clearForm();
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {
        if (!hasAnyInput()) {
            clearForm();
            return;
        }
        int option = JOptionPane.showConfirmDialog(rootPane,
                "¿Desea descartar los datos ingresados?", "Cancelar",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (option == JOptionPane.YES_OPTION) {
            clearForm();
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmContacts().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnSave;
    private javax.swing.JCheckBox chkIsKnow;
    private javax.swing.JComboBox<String> cmbGender;
    private javax.swing.JComboBox<String> cmbTyperOfContact;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JList<String> lstHobbies;
    private javax.swing.JPanel pnlButtons;
    private javax.swing.JPanel pnlData;
    private javax.swing.JPanel pnlTitle;
    private javax.swing.JTextField txtCellPhoneNumber;
    private javax.swing.JFormattedTextField txtDate;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFacebook;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtInstagram;
    private javax.swing.JTextArea txtaComments;
    // End of variables declaration//GEN-END:variables
}
