package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.utils.ReportService;
import ec.edu.espe.contactsbook.utils.ReportService.ReportData;
import ec.edu.espe.contactsbook.utils.UiUtils;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Reports in tables, with Print out and Save as PDF.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class FrmReports extends JFrame {

    private final JComboBox<String> cmbReport = new JComboBox<>(ReportService.REPORT_NAMES);
    private final DefaultTableModel model = UiUtils.readOnlyModel("");
    private final JTable table = UiUtils.createTable(model);
    private final JLabel lblCount = new JLabel(" ");
    private ReportData current;

    public FrmReports() {
        setTitle("Contacts Book - Reports");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setJMenuBar(NavigationMenu.create(this));
        initComponents();
        pack();
        UiUtils.minSize(this, 820, 460);
        setLocationRelativeTo(null);
        loadReport();
    }

    private void initComponents() {
        add(UiUtils.titlePanel("REPORTS"), BorderLayout.NORTH);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        top.add(new JLabel("Report:"));
        top.add(cmbReport);
        cmbReport.addActionListener(e -> loadReport());

        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        center.add(top, BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(820, 320));
        center.add(scroll, BorderLayout.CENTER);
        center.add(lblCount, BorderLayout.SOUTH);
        add(center, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        buttons.add(UiUtils.button("Print out", e -> ReportService.printTable(this, table, current.title())));
        buttons.add(UiUtils.button("Save as PDF", e -> ReportService.savePdf(this, current)));
        buttons.add(UiUtils.button("Menu", e -> AppNavigator.showMenu(this)));
        add(buttons, BorderLayout.SOUTH);
    }

    private void loadReport() {
        current = ReportService.build(cmbReport.getSelectedIndex());
        table.setModel(ReportService.toModel(current));
        lblCount.setText(current.rows().size() + " row(s)");
    }

    public static void main(String[] args) {
        UiUtils.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new FrmReports().setVisible(true));
    }
}
