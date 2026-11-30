package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.controller.ContactController;
import ec.edu.espe.contactsbook.model.Contact;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.text.SimpleDateFormat;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

/**
 * Shows the saved contacts in a table. Written by hand (no form editor needed).
 *
 * @author Nacimba Mateo, Group5, @ESPE
 */
public class FrmContactList extends JFrame {

    private static final String[] COLUMNS = {"Id", "Full Name", "Email", "Cell Phone", "Instagram",
        "Facebook", "Known", "Type", "Gender", "Birth Date", "Hobbies", "Comments"};

    private final ContactController controller;
    private final DefaultTableModel model = new DefaultTableModel(COLUMNS, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);

    public FrmContactList(ContactController controller) {
        this.controller = controller;
        buildUi();
        reload();
    }

    private void buildUi() {
        setTitle("Contacts");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        JLabel lblTitle = new JLabel("CONTACT LIST", SwingConstants.CENTER);
        lblTitle.setFont(lblTitle.getFont().deriveFont(java.awt.Font.BOLD, 18f));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.getColumnModel().getColumn(1).setPreferredWidth(160);
        table.getColumnModel().getColumn(2).setPreferredWidth(180);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(10).setPreferredWidth(180);
        table.getColumnModel().getColumn(11).setPreferredWidth(200);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        JButton btnDelete = new JButton("Delete selected");
        JButton btnClose = new JButton("Back to menu");
        btnDelete.addActionListener(e -> deleteSelected());
        btnClose.addActionListener(e -> dispose());
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        pnlButtons.add(btnDelete);
        pnlButtons.add(btnClose);

        add(lblTitle, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(pnlButtons, BorderLayout.SOUTH);

        setPreferredSize(new Dimension(900, 400));
        pack();
    }

    private void reload() {
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        model.setRowCount(0);
        for (Contact c : controller.getAll()) {
            model.addRow(new Object[]{
                c.getId(), c.getFullName(), c.getEmail(), c.getCellPhoneNumber(),
                c.getInstagram(), c.getFacebook(), c.isIsKnown() ? "Yes" : "No",
                c.getType(), c.getGender(), df.format(c.getBirthDate()),
                String.join(", ", c.getHobbies()), c.getComments()
            });
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a contact first.", "Delete",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (Integer) model.getValueAt(row, 0);
        int option = JOptionPane.showConfirmDialog(this, "Delete contact " + id + "?", "Delete",
                JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            controller.removeById(id);
            reload();
        }
    }
}
