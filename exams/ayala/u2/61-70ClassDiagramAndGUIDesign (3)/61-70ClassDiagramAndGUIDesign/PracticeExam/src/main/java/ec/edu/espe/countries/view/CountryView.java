package ec.edu.espe.countries.view;

import ec.edu.espe.countries.model.Country;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Locale;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public final class CountryView extends JFrame {
    private boolean busy;
    private boolean editing;

    public CountryView() {
        initComponents();
        tblCountries.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    public String idInput() {
        return txtId.getText().strip();
    }

    public String nameInput() {
        return txtName.getText();
    }

    public String isoInput() {
        return txtIsoCode.getText();
    }

    public String populationInput() {
        return txtPopulation.getText().strip();
    }

    public String areaInput() {
        return txtAreaSqKm.getText().strip();
    }

    public String gdpInput() {
        return txtGdpUsd.getText().strip();
    }

    public int selectedRow() {
        int row = tblCountries.getSelectedRow();
        return row < 0 ? -1 : tblCountries.convertRowIndexToModel(row);
    }

    public void displayCountry(Country country) {
        txtId.setText(country.getId());
        txtName.setText(country.getName());
        txtIsoCode.setText(country.getIsoCode());
        txtPopulation.setText(Long.toString(country.getPopulation()));
        txtAreaSqKm.setText(Double.toString(country.getAreaSqKm()));
        txtGdpUsd.setText(Double.toString(country.getGrossDomesticProductUsd()));
        editing = true;
        updateButtons();
    }

    public void renderTable(List<Country> countries) {
        tblCountries.clearSelection();
        DefaultTableModel tableModel = (DefaultTableModel) tblCountries.getModel();
        tableModel.setRowCount(0);
        for (Country country : countries) {
            tableModel.addRow(new Object[]{country.getName(), country.getIsoCode(), country.getPopulation(),
                format(country.getAreaSqKm()), format(country.getGrossDomesticProductUsd()),
                format(country.getPopulationDensity()), format(country.calculateGdpPerCapita()),
                country.classifyDensity()});
        }
    }

    private String format(double number) {
        return String.format(Locale.US, "%,.2f", number);
    }

    public void clearForm() {
        tblCountries.clearSelection();
        for (JTextField input : inputFields()) {
            input.setText("");
        }
        editing = false;
        updateButtons();
        txtName.requestFocusInWindow();
    }

    public String promptDeletionThreshold() {
        return JOptionPane.showInputDialog(this, "Umbral que impide el borrado si el total lo alcanza:", "5");
    }

    public boolean confirmDelete(String countryName) {
        return JOptionPane.showConfirmDialog(this, "¿Eliminar " + countryName + "?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public void showStatus(String message) {
        lblStatus.setText(message);
    }

    public void setBusy(boolean busy) {
        this.busy = busy;
        tblCountries.setEnabled(!busy);
        for (JTextField input : inputFields()) {
            input.setEditable(!busy);
        }
        updateButtons();
    }

    private JTextField[] inputFields() {
        return new JTextField[]{txtId, txtName, txtIsoCode, txtPopulation, txtAreaSqKm, txtGdpUsd};
    }

    private void updateButtons() {
        btnCreate.setEnabled(!busy && !editing);
        btnUpdate.setEnabled(!busy && editing);
        btnDelete.setEnabled(!busy && editing);
        btnClear.setEnabled(!busy);
        btnFind.setEnabled(!busy);
        btnRefresh.setEnabled(!busy);
    }

    public void onCreate(ActionListener action) {
        btnCreate.addActionListener(action);
    }

    public void onUpdate(ActionListener action) {
        btnUpdate.addActionListener(action);
    }

    public void onDelete(ActionListener action) {
        btnDelete.addActionListener(action);
    }

    public void onClear(ActionListener action) {
        btnClear.addActionListener(action);
    }

    public void onFind(ActionListener action) {
        btnFind.addActionListener(action);
    }

    public void onRefresh(ActionListener action) {
        btnRefresh.addActionListener(action);
    }

    public void onTableSelection(ListSelectionListener listener) {
        tblCountries.getSelectionModel().addListSelectionListener(listener);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblId = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        lblIsoCode = new javax.swing.JLabel();
        lblPopulation = new javax.swing.JLabel();
        lblAreaSqKm = new javax.swing.JLabel();
        lblGdpUsd = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        txtName = new javax.swing.JTextField();
        txtIsoCode = new javax.swing.JTextField();
        txtPopulation = new javax.swing.JTextField();
        txtAreaSqKm = new javax.swing.JTextField();
        txtGdpUsd = new javax.swing.JTextField();
        btnCreate = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnFind = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        scrCountries = new javax.swing.JScrollPane();
        tblCountries = new javax.swing.JTable();
        lblStatus = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Countries MVC — Registro de países");

        lblId.setLabelFor(txtId);
        lblId.setText("ID de MongoDB");
        lblName.setLabelFor(txtName);
        lblName.setText("País");
        lblIsoCode.setLabelFor(txtIsoCode);
        lblIsoCode.setText("ISO (3 letras)");
        lblPopulation.setLabelFor(txtPopulation);
        lblPopulation.setText("Población");
        lblAreaSqKm.setLabelFor(txtAreaSqKm);
        lblAreaSqKm.setText("Área (km²)");
        lblGdpUsd.setLabelFor(txtGdpUsd);
        lblGdpUsd.setText("PIB (USD)");

        btnCreate.setText("Crear");
        btnUpdate.setText("Actualizar");
        btnUpdate.setEnabled(false);
        btnDelete.setText("Eliminar");
        btnDelete.setEnabled(false);
        btnClear.setText("Limpiar");
        btnFind.setText("Buscar ID");
        btnRefresh.setText("Recargar");

        tblCountries.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {},
            new String[] {"País", "ISO", "Población", "Área (km²)", "PIB (USD)", "Hab./km²", "PIB por hab.", "Densidad"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        tblCountries.setFillsViewportHeight(true);
        tblCountries.setRowHeight(24);
        scrCountries.setViewportView(tblCountries);
        lblStatus.setText(" ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblId)
                            .addComponent(txtId, javax.swing.GroupLayout.DEFAULT_SIZE, 185, Short.MAX_VALUE))
                        .addGap(10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblName)
                            .addComponent(txtName, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE))
                        .addGap(10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblIsoCode)
                            .addComponent(txtIsoCode, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE))
                        .addGap(10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPopulation)
                            .addComponent(txtPopulation, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE))
                        .addGap(10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblAreaSqKm)
                            .addComponent(txtAreaSqKm, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE))
                        .addGap(10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblGdpUsd)
                            .addComponent(txtGdpUsd, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnCreate)
                        .addGap(8)
                        .addComponent(btnUpdate)
                        .addGap(8)
                        .addComponent(btnDelete)
                        .addGap(8)
                        .addComponent(btnClear)
                        .addGap(8)
                        .addComponent(btnFind)
                        .addGap(8)
                        .addComponent(btnRefresh))
                    .addComponent(scrCountries, javax.swing.GroupLayout.DEFAULT_SIZE, 930, Short.MAX_VALUE)
                    .addComponent(lblStatus))
                .addGap(16)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblIsoCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPopulation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAreaSqKm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblGdpUsd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtIsoCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPopulation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAreaSqKm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtGdpUsd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCreate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFind, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12)
                .addComponent(scrCountries, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                .addGap(10)
                .addComponent(lblStatus)
                .addGap(14)));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnCreate;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnFind;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel lblAreaSqKm;
    private javax.swing.JLabel lblGdpUsd;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIsoCode;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblPopulation;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JScrollPane scrCountries;
    private javax.swing.JTable tblCountries;
    private javax.swing.JTextField txtAreaSqKm;
    private javax.swing.JTextField txtGdpUsd;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtIsoCode;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPopulation;
    // End of variables declaration//GEN-END:variables
}
