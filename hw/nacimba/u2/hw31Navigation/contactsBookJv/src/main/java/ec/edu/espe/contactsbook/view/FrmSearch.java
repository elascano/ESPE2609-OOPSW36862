package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.controller.ContactController;
import ec.edu.espe.contactsbook.model.Contact;
import ec.edu.espe.contactsbook.utils.DateUtils;
import ec.edu.espe.contactsbook.utils.Session;
import ec.edu.espe.contactsbook.utils.UiUtils;
import ec.edu.espe.contactsbook.utils.Validator;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * Search screen: filters, results in a table, view / edit / delete.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class FrmSearch extends JFrame {

    private final ContactController controller = ContactController.getInstance();
    private final JTextField txtSearch = new JTextField(18);
    private final JComboBox<String> cmbField = new JComboBox<>(
            new String[]{"All fields", "ID", "Full Name", "Email", "Cell Phone"});
    private final JComboBox<String> cmbType = new JComboBox<>();
    private final JComboBox<String> cmbGender = new JComboBox<>(new String[]{"All genders", "Male", "Female"});
    private final JLabel lblMessage = new JLabel(" ");
    private final JLabel lblCount = new JLabel(" ");
    private final DefaultTableModel model = UiUtils.readOnlyModel("ID", "Full Name", "Email", "Cell Phone",
            "Instagram", "Facebook", "Known", "Type", "Gender", "Birth Date", "Hobbies");
    private final JTable table = UiUtils.createTable(model);
    private final JButton btnView = UiUtils.button("View details", e -> viewSelected());
    private final JButton btnEdit = UiUtils.button("Edit", e -> editSelected());
    private final JButton btnDelete = UiUtils.button("Delete", e -> deleteSelected());

    public FrmSearch() {
        setTitle("Contacts Book - Search contacts");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setJMenuBar(NavigationMenu.create(this));
        initComponents();
        pack();
        UiUtils.minSize(this, 900, 520);
        setLocationRelativeTo(null);
        search();
    }

    private void initComponents() {
        add(UiUtils.titlePanel("SEARCH CONTACTS"), BorderLayout.NORTH);

        cmbType.addItem("All types");
        for (String type : Validator.CONTACT_TYPES) {
            cmbType.addItem(type);
        }
        UiUtils.restrictInput(txtSearch, "[\\p{L}0-9 ._@%+\\-]*", 60);
        txtSearch.setToolTipText("Letters, numbers and . _ @ % + - (max. 60)");

        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        filters.add(new JLabel("Search:"));
        filters.add(txtSearch);
        filters.add(new JLabel("in"));
        filters.add(cmbField);
        filters.add(cmbType);
        filters.add(cmbGender);
        filters.add(UiUtils.button("Search", e -> search()));
        filters.add(UiUtils.button("Clear", e -> clear()));
        getRootPane().setDefaultButton((JButton) filters.getComponent(filters.getComponentCount() - 2));

        JPanel messages = new JPanel(new BorderLayout());
        lblMessage.setForeground(Color.RED);
        messages.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        messages.add(lblMessage, BorderLayout.WEST);
        messages.add(lblCount, BorderLayout.EAST);

        JPanel north = new JPanel(new BorderLayout());
        north.add(filters, BorderLayout.NORTH);
        north.add(messages, BorderLayout.SOUTH);

        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        center.add(north, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        buttons.add(btnView);
        buttons.add(btnEdit);
        buttons.add(btnDelete);
        buttons.add(UiUtils.button("Menu", e -> AppNavigator.showMenu(this)));
        add(buttons, BorderLayout.SOUTH);

        boolean manager = Session.isManager();
        btnEdit.setVisible(manager);
        btnDelete.setVisible(manager);
        setButtonsEnabled(false);
        table.getSelectionModel().addListSelectionListener(e -> setButtonsEnabled(table.getSelectedRow() >= 0));
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() >= 0) {
                    viewSelected();
                }
            }
        });
    }

    private void setButtonsEnabled(boolean enabled) {
        btnView.setEnabled(enabled);
        btnEdit.setEnabled(enabled);
        btnDelete.setEnabled(enabled);
    }

    private void search() {
        String text = txtSearch.getText().trim();
        String field = (String) cmbField.getSelectedItem();
        String error = null;
        if (!Validator.isValidSearchText(text)) {
            error = "Search text has invalid characters.";
        } else if (field.equals("ID") && !text.isEmpty() && !text.matches("[0-9]{1,9}")) {
            error = "To search by ID type only numbers.";
        } else if (field.equals("Cell Phone") && !text.isEmpty() && !text.matches("[0-9]{1,10}")) {
            error = "To search by Cell Phone type only numbers.";
        }
        UiUtils.markInvalid(txtSearch, error != null);
        lblMessage.setText(error == null ? " " : error);
        if (error != null) {
            txtSearch.requestFocus();
            return;
        }
        String type = cmbType.getSelectedIndex() == 0 ? null : (String) cmbType.getSelectedItem();
        char gender = switch (cmbGender.getSelectedIndex()) {
            case 1 -> 'M';
            case 2 -> 'F';
            default -> 0;
        };
        fill(controller.search(field, text, type, gender));
    }

    private void fill(List<Contact> contacts) {
        model.setRowCount(0);
        for (Contact c : contacts) {
            model.addRow(new Object[]{c.getId(), c.getFullName(), c.getEmail(), c.getCellPhoneNumber(),
                c.getInstagram(), c.getFacebook(), c.isIsKnown() ? "Yes" : "No", c.getType(),
                c.getGender() == 'M' ? "Male" : "Female", DateUtils.format(c.getBirthDate()),
                String.join(", ", c.getHobbies())});
        }
        lblCount.setText(contacts.size() + " contact(s) found");
    }

    private void clear() {
        txtSearch.setText("");
        cmbField.setSelectedIndex(0);
        cmbType.setSelectedIndex(0);
        cmbGender.setSelectedIndex(0);
        UiUtils.markInvalid(txtSearch, false);
        search();
    }

    private Contact selectedContact() {
        int row = table.getSelectedRow();
        if (row < 0) {
            UiUtils.showWarning(this, "No selection", "Select a contact in the table first.");
            return null;
        }
        int id = (Integer) model.getValueAt(table.convertRowIndexToModel(row), 0);
        return controller.findById(id);
    }

    private void viewSelected() {
        Contact c = selectedContact();
        if (c == null) {
            return;
        }
        JTextArea area = new JTextArea(String.format(
                "ID: %d%nFull Name: %s%nEmail: %s%nCell Phone: %s%nInstagram: %s%nFacebook: %s%nKnown: %s%n"
                + "Type: %s%nGender: %s%nBirth Date: %s (%d years)%nHobbies: %s%nComments: %s",
                c.getId(), c.getFullName(), c.getEmail(), c.getCellPhoneNumber(), c.getInstagram(),
                c.getFacebook(), c.isIsKnown() ? "Yes" : "No", c.getType(),
                c.getGender() == 'M' ? "Male" : "Female", DateUtils.format(c.getBirthDate()),
                DateUtils.age(c.getBirthDate()), String.join(", ", c.getHobbies()), c.getComments()));
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setColumns(38);
        area.setRows(12);
        javax.swing.JOptionPane.showMessageDialog(this, new JScrollPane(area), "Contact details",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void editSelected() {
        Contact c = selectedContact();
        if (c != null) {
            AppNavigator.showEdit(this, c);
        }
    }

    private void deleteSelected() {
        Contact c = selectedContact();
        if (c != null && UiUtils.confirm(this, "Delete " + c.getFullName() + "?")) {
            controller.delete(c.getId());
            search();
        }
    }

    public static void main(String[] args) {
        UiUtils.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> {
            Session.setUser(new ec.edu.espe.contactsbook.model.User("Mateo", "", "Manager"));
            new FrmSearch().setVisible(true);
        });
    }
}
