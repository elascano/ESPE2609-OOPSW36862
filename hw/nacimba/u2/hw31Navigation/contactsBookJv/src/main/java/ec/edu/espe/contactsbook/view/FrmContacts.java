package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.controller.ContactController;
import ec.edu.espe.contactsbook.model.Contact;
import ec.edu.espe.contactsbook.utils.CalendarPicker;
import ec.edu.espe.contactsbook.utils.DateUtils;
import ec.edu.espe.contactsbook.utils.UiUtils;
import ec.edu.espe.contactsbook.utils.Validator;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.function.Supplier;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Add / edit contact. Every field is restricted while typing and validated on focus lost and on Save.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class FrmContacts extends JFrame {

    private record Rule(JComponent component, Supplier<String> check) {
    }

    private final ContactController controller = ContactController.getInstance();
    private final Contact editing;
    private final List<Rule> rules = new ArrayList<>();

    private final JTextField txtId = new JTextField(10);
    private final JTextField txtFullName = new JTextField(24);
    private final JTextField txtEmail = new JTextField(24);
    private final JTextField txtCellPhoneNumber = new JTextField(12);
    private final JTextField txtInstagram = new JTextField(20);
    private final JTextField txtFacebook = new JTextField(20);
    private final JCheckBox chkIfKnown = new JCheckBox("yes");
    private final JComboBox<String> cmbTypeOfContact = new JComboBox<>();
    private final JRadioButton rdoMale = new JRadioButton("Male");
    private final JRadioButton rdoFemale = new JRadioButton("Female");
    private final JPanel pnlGender = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
    private final JTextField txtBirthDate = new JTextField(10);
    private final JList<String> lstHobbies = new JList<>(Validator.HOBBIES);
    private final JScrollPane scpHobbies = new JScrollPane(lstHobbies);
    private final JTextArea txaComments = new JTextArea(4, 24);
    private final JLabel lblCommentsCount = new JLabel("0/" + Validator.MAX_COMMENTS);
    private final JLabel lblStatus = new JLabel(" ");

    public FrmContacts() {
        this(null);
    }

    public FrmContacts(Contact toEdit) {
        this.editing = toEdit;
        setTitle(editing == null ? "Contacts Book - Add contact" : "Contacts Book - Edit contact");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setJMenuBar(NavigationMenu.create(this));
        initComponents();
        restrictInputs();
        defineRules();
        if (editing != null) {
            loadContact();
        }
        pack();
        setLocationRelativeTo(null);
    }

    // ---------------------------------------------------------------- layout
    private void initComponents() {
        add(UiUtils.titlePanel(editing == null ? "ADD CONTACT" : "EDIT CONTACT"), BorderLayout.NORTH);

        cmbTypeOfContact.addItem("-- Select --");
        for (String type : Validator.CONTACT_TYPES) {
            cmbTypeOfContact.addItem(type);
        }
        ButtonGroup group = new ButtonGroup();
        group.add(rdoMale);
        group.add(rdoFemale);
        pnlGender.add(rdoMale);
        pnlGender.add(rdoFemale);
        lstHobbies.setVisibleRowCount(4);
        lstHobbies.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        txaComments.setLineWrap(true);
        txaComments.setWrapStyleWord(true);

        JButton btnCalendar = UiUtils.button("Calendar...", e -> pickBirthDate());
        JPanel pnlDate = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        pnlDate.add(txtBirthDate);
        pnlDate.add(btnCalendar);

        JPanel pnlComments = new JPanel(new BorderLayout(0, 2));
        pnlComments.add(new JScrollPane(txaComments), BorderLayout.CENTER);
        pnlComments.add(lblCommentsCount, BorderLayout.SOUTH);

        JPanel data = new JPanel(new GridBagLayout());
        data.setBorder(BorderFactory.createEmptyBorder(12, 20, 4, 20));
        addRow(data, 0, "id:", txtId);
        addRow(data, 1, "Full Name:", txtFullName);
        addRow(data, 2, "Email:", txtEmail);
        addRow(data, 3, "Cell Phone Number:", txtCellPhoneNumber);
        addRow(data, 4, "Instagram:", txtInstagram);
        addRow(data, 5, "Facebook:", txtFacebook);
        addRow(data, 6, "Known:", chkIfKnown);
        addRow(data, 7, "Type:", cmbTypeOfContact);
        addRow(data, 8, "Gender:", pnlGender);
        addRow(data, 9, "Birth Date:", pnlDate);
        addRow(data, 10, "Hobbies:", scpHobbies);
        addRow(data, 11, "Comments:", pnlComments);

        lblStatus.setForeground(Color.RED);
        lblStatus.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        JButton btnSave = UiUtils.button("Save", e -> btnSaveActionPerformed());
        JButton btnClear = UiUtils.button("Clear", e -> clearForm());
        JButton btnCancel = UiUtils.button("Cancel", e -> cancel());
        JButton btnSystem = UiUtils.button("Menu", e -> AppNavigator.showMenu(this));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        buttons.add(btnSave);
        if (editing == null) {
            buttons.add(btnClear);
        }
        buttons.add(btnCancel);
        buttons.add(btnSystem);
        getRootPane().setDefaultButton(btnSave);

        JPanel south = new JPanel(new BorderLayout());
        south.add(lblStatus, BorderLayout.NORTH);
        south.add(buttons, BorderLayout.SOUTH);

        add(new JScrollPane(data, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER), BorderLayout.CENTER);
        add(south, BorderLayout.SOUTH);
    }

    private void addRow(JPanel panel, int row, String label, JComponent field) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.gridx = 0;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        panel.add(field, gbc);
    }

    // ------------------------------------------------------------ validation
    private void restrictInputs() {
        UiUtils.restrictInput(txtId, "[0-9]*", 9);
        UiUtils.restrictInput(txtFullName, "[\\p{L} ]*", 60);
        UiUtils.restrictInput(txtEmail, "[A-Za-z0-9._%+@-]*", 100);
        UiUtils.restrictInput(txtCellPhoneNumber, "[0-9]*", 10);
        UiUtils.restrictInput(txtInstagram, "[A-Za-z0-9._]*", 30);
        UiUtils.restrictInput(txtFacebook, "[A-Za-z0-9.]*", 50);
        UiUtils.restrictInput(txtBirthDate, "[0-9/]*", 10);
        UiUtils.restrictInput(txaComments, "(?s).*", Validator.MAX_COMMENTS);

        txtId.setToolTipText("Numbers only, greater than 0");
        txtFullName.setToolTipText("Name and last name. Ex: Matias Paucar");
        txtEmail.setToolTipText("Ex: user@espe.edu.ec");
        txtCellPhoneNumber.setToolTipText("10 digits starting with 09");
        txtInstagram.setToolTipText("Optional. Letters, numbers, '.' and '_'");
        txtFacebook.setToolTipText("Optional. At least 5 letters, numbers or '.'");
        txtBirthDate.setToolTipText("Format dd/MM/yyyy. Ex: 25/03/2007");
        lstHobbies.setToolTipText("Ctrl + click to choose several");

        txaComments.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateCount();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateCount();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateCount();
            }
        });
    }

    private void updateCount() {
        lblCommentsCount.setText(txaComments.getText().length() + "/" + Validator.MAX_COMMENTS);
    }

    private void defineRules() {
        int ignoreId = editing == null ? -1 : editing.getId();
        rules.add(new Rule(txtId, () -> {
            if (!Validator.isValidId(txtId.getText())) {
                return "- id: only numbers greater than 0 (max 9 digits)";
            }
            if (editing == null && controller.existsId(Integer.parseInt(txtId.getText()))) {
                return "- id: this id already exists";
            }
            return null;
        }));
        rules.add(new Rule(txtFullName, () -> Validator.isValidFullName(txtFullName.getText()) ? null
                : "- Full Name: name and last name, only letters (min. 2 each)"));
        rules.add(new Rule(txtEmail, () -> {
            if (!Validator.isValidEmail(txtEmail.getText())) {
                return "- Email: invalid format (ex: user@espe.edu.ec)";
            }
            return controller.existsEmail(txtEmail.getText(), ignoreId)
                    ? "- Email: already used by another contact" : null;
        }));
        rules.add(new Rule(txtCellPhoneNumber, () -> {
            if (!Validator.isValidCellPhone(txtCellPhoneNumber.getText())) {
                return "- Cell Phone Number: 10 digits starting with 09";
            }
            return controller.existsCellPhone(txtCellPhoneNumber.getText(), ignoreId)
                    ? "- Cell Phone Number: already used by another contact" : null;
        }));
        rules.add(new Rule(txtInstagram, () -> Validator.isValidInstagram(txtInstagram.getText()) ? null
                : "- Instagram: only letters, numbers, '.' and '_'"));
        rules.add(new Rule(txtFacebook, () -> Validator.isValidFacebook(txtFacebook.getText()) ? null
                : "- Facebook: at least 5 characters (letters, numbers and '.')"));
        rules.add(new Rule(cmbTypeOfContact, () -> cmbTypeOfContact.getSelectedIndex() > 0 ? null
                : "- Type: choose a type of contact"));
        rules.add(new Rule(pnlGender, () -> rdoMale.isSelected() || rdoFemale.isSelected() ? null
                : "- Gender: choose male or female"));
        rules.add(new Rule(txtBirthDate, () -> Validator.isValidBirthDate(txtBirthDate.getText()) ? null
                : "- Birth Date: real date in format dd/MM/yyyy, not in the future"));
        rules.add(new Rule(scpHobbies, () -> lstHobbies.getSelectedIndices().length > 0 ? null
                : "- Hobbies: choose at least one"));
        rules.add(new Rule(txaComments, () -> Validator.isValidComments(txaComments.getText()) ? null
                : "- Comments: maximum " + Validator.MAX_COMMENTS + " characters"));

        // live feedback when the user leaves a text field
        for (Rule rule : rules) {
            if (rule.component() instanceof JTextField || rule.component() == txaComments) {
                rule.component().addFocusListener(new FocusAdapter() {
                    @Override
                    public void focusLost(FocusEvent e) {
                        UiUtils.markInvalid(rule.component(), rule.check().get() != null);
                    }
                });
            }
        }
    }

    /** @return the error messages (empty when everything is valid); marks the wrong fields. */
    private String validateFields() {
        StringBuilder errors = new StringBuilder();
        JComponent first = null;
        for (Rule rule : rules) {
            String error = rule.check().get();
            UiUtils.markInvalid(rule.component(), error != null);
            if (error != null) {
                errors.append(error).append("\n");
                if (first == null) {
                    first = rule.component();
                }
            }
        }
        if (first != null) {
            first.requestFocus();
        }
        return errors.toString();
    }

    // --------------------------------------------------------------- actions
    private void pickBirthDate() {
        LocalDate initial = DateUtils.parse(txtBirthDate.getText());
        LocalDate chosen = CalendarPicker.pick(this, initial != null ? initial : LocalDate.now().minusYears(18),
                LocalDate.now());
        if (chosen != null) {
            txtBirthDate.setText(DateUtils.format(chosen));
            UiUtils.markInvalid(txtBirthDate, false);
        }
    }

    private void btnSaveActionPerformed() {
        String errors = validateFields();
        if (!errors.isEmpty()) {
            lblStatus.setText("Please correct the red fields.");
            UiUtils.showWarning(this, "Invalid data", "Please correct the following fields:\n" + errors);
            return;
        }
        int id = Integer.parseInt(txtId.getText());
        String fullName = Validator.normalizeSpaces(txtFullName.getText());
        String email = txtEmail.getText();
        String cellPhoneNumber = txtCellPhoneNumber.getText();
        String instagram = txtInstagram.getText();
        String facebook = txtFacebook.getText();
        boolean isKnown = chkIfKnown.isSelected();
        String type = (String) cmbTypeOfContact.getSelectedItem();
        char gender = rdoMale.isSelected() ? 'M' : 'F';
        ArrayList<String> hobbies = new ArrayList<>(lstHobbies.getSelectedValuesList());
        Date birthDate = DateUtils.toDate(DateUtils.parse(txtBirthDate.getText()));
        String comments = txaComments.getText().trim();

        Contact contact = new Contact(id, fullName, email, cellPhoneNumber, instagram, facebook,
                isKnown, type, gender, hobbies, birthDate, comments);
        if (editing == null) {
            controller.add(contact);
            UiUtils.showInfo(this, "Contact saved:\n" + contact);
            clearForm();
        } else {
            controller.update(contact);
            UiUtils.showInfo(this, "Contact updated:\n" + contact);
            AppNavigator.showSearch(this);
        }
    }

    private void cancel() {
        if (editing != null) {
            AppNavigator.showSearch(this);
        } else {
            AppNavigator.showMenu(this);
        }
    }

    private void clearForm() {
        for (JTextField field : new JTextField[]{txtId, txtFullName, txtEmail, txtCellPhoneNumber,
            txtInstagram, txtFacebook, txtBirthDate}) {
            field.setText("");
        }
        chkIfKnown.setSelected(false);
        cmbTypeOfContact.setSelectedIndex(0);
        rdoMale.getModel().getGroup().clearSelection();
        lstHobbies.clearSelection();
        txaComments.setText("");
        for (Rule rule : rules) {
            UiUtils.markInvalid(rule.component(), false);
        }
        lblStatus.setText(" ");
        txtId.requestFocus();
    }

    private void loadContact() {
        txtId.setText(String.valueOf(editing.getId()));
        txtId.setEnabled(false);
        txtFullName.setText(editing.getFullName());
        txtEmail.setText(editing.getEmail());
        txtCellPhoneNumber.setText(editing.getCellPhoneNumber());
        txtInstagram.setText(editing.getInstagram());
        txtFacebook.setText(editing.getFacebook());
        chkIfKnown.setSelected(editing.isIsKnown());
        cmbTypeOfContact.setSelectedItem(editing.getType());
        (editing.getGender() == 'M' ? rdoMale : rdoFemale).setSelected(true);
        txtBirthDate.setText(DateUtils.format(editing.getBirthDate()));
        txaComments.setText(editing.getComments());
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < Validator.HOBBIES.length; i++) {
            if (editing.getHobbies().contains(Validator.HOBBIES[i])) {
                indices.add(i);
            }
        }
        lstHobbies.setSelectedIndices(indices.stream().mapToInt(Integer::intValue).toArray());
    }

    public static void main(String[] args) {
        UiUtils.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> {
            ec.edu.espe.contactsbook.utils.Session.setUser(
                    new ec.edu.espe.contactsbook.model.User("Mateo", "", "Manager"));
            new FrmContacts().setVisible(true);
        });
    }
}
