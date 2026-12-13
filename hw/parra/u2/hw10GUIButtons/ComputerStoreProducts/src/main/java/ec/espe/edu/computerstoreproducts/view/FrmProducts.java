/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstoreproducts.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ec.espe.edu.computerstoreproducts.model.Product;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class FrmProducts extends JFrame {

    private final JTextField txtId = new JTextField(8);
    private final JTextField txtName = new JTextField(18);
    private final JTextField txtPrice = new JTextField(8);
    private final JTextField txtStock = new JTextField(8);
    private final JLabel lblTotal = new JLabel("Inventory value: $0.00");
    private final DefaultTableModel tableModel = new DefaultTableModel(new String[]{"Id", "Name", "Price", "Stock"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tblProducts = new JTable(tableModel);
    private final List<Product> products = new ArrayList<>();

    public FrmProducts() {
        super("Carlos Computers Store - Products");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel pnlForm = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlForm.setBorder(BorderFactory.createTitledBorder("Product"));
        pnlForm.add(new JLabel("Id:"));
        pnlForm.add(txtId);
        pnlForm.add(new JLabel("Name:"));
        pnlForm.add(txtName);
        pnlForm.add(new JLabel("Price:"));
        pnlForm.add(txtPrice);
        pnlForm.add(new JLabel("Stock:"));
        pnlForm.add(txtStock);

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search by id");
        JButton btnClear = new JButton("Clear");
        JButton btnExit = new JButton("Exit");
        btnAdd.setBackground(new Color(46, 139, 87));
        btnAdd.setForeground(Color.WHITE);
        btnDelete.setBackground(new Color(178, 34, 34));
        btnDelete.setForeground(Color.WHITE);
        btnAdd.setToolTipText("Add a new product");
        btnUpdate.setToolTipText("Update the selected product");
        btnDelete.setToolTipText("Delete the selected product");

        JPanel pnlButtons = new JPanel(new FlowLayout());
        pnlButtons.add(btnAdd);
        pnlButtons.add(btnUpdate);
        pnlButtons.add(btnDelete);
        pnlButtons.add(btnSearch);
        pnlButtons.add(btnClear);
        pnlButtons.add(btnExit);

        JPanel pnlTop = new JPanel(new BorderLayout());
        pnlTop.add(pnlForm, BorderLayout.CENTER);
        pnlTop.add(pnlButtons, BorderLayout.SOUTH);

        lblTotal.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 14));

        setLayout(new BorderLayout());
        add(pnlTop, BorderLayout.NORTH);
        add(new JScrollPane(tblProducts), BorderLayout.CENTER);
        add(lblTotal, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addProduct());
        btnUpdate.addActionListener(e -> updateProduct());
        btnDelete.addActionListener(e -> deleteProduct());
        btnSearch.addActionListener(e -> searchProduct());
        btnClear.addActionListener(e -> clearForm());
        btnExit.addActionListener(e -> dispose());
        tblProducts.getSelectionModel().addListSelectionListener(e -> showSelected());

        products.add(new Product(1, "Laptop Lenovo IdeaPad 5", 750.0F, 4));
        products.add(new Product(2, "Mouse Logitech M185", 15.5F, 20));
        refreshTable();

        setSize(760, 420);
        setLocationRelativeTo(null);
    }

    private Product readForm() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            float price = Float.parseFloat(txtPrice.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());
            if (name.isEmpty() || price < 0 || stock < 0) {
                throw new NumberFormatException();
            }
            return new Product(id, name, price, stock);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Check the data: id, price and stock must be positive numbers and the name is required",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }

    private int findIndexById(int id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

    private void addProduct() {
        Product product = readForm();
        if (product == null) {
            return;
        }
        if (findIndexById(product.getId()) >= 0) {
            JOptionPane.showMessageDialog(this, "There is already a product with id " + product.getId());
            return;
        }
        products.add(product);
        refreshTable();
        clearForm();
    }

    private void updateProduct() {
        Product product = readForm();
        if (product == null) {
            return;
        }
        int index = findIndexById(product.getId());
        if (index < 0) {
            JOptionPane.showMessageDialog(this, "There is no product with id " + product.getId());
            return;
        }
        products.set(index, product);
        refreshTable();
    }

    private void deleteProduct() {
        int row = tblProducts.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a product in the table first");
            return;
        }
        int option = JOptionPane.showConfirmDialog(this, "Delete " + products.get(row).getName() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            products.remove(row);
            refreshTable();
            clearForm();
        }
    }

    private void searchProduct() {
        String text = JOptionPane.showInputDialog(this, "Id of the product:");
        if (text == null) {
            return;
        }
        try {
            int index = findIndexById(Integer.parseInt(text.trim()));
            if (index < 0) {
                JOptionPane.showMessageDialog(this, "Product not found");
            } else {
                tblProducts.setRowSelectionInterval(index, index);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "The id must be a number");
        }
    }

    private void showSelected() {
        int row = tblProducts.getSelectedRow();
        if (row >= 0) {
            Product product = products.get(row);
            txtId.setText(String.valueOf(product.getId()));
            txtName.setText(product.getName());
            txtPrice.setText(String.valueOf(product.getPrice()));
            txtStock.setText(String.valueOf(product.getStock()));
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtPrice.setText("");
        txtStock.setText("");
        tblProducts.clearSelection();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        float total = 0;
        for (Product product : products) {
            tableModel.addRow(new Object[]{product.getId(), product.getName(), product.getPrice(), product.getStock()});
            total += product.computeInventoryValue();
        }
        lblTotal.setText(String.format("Inventory value: $%.2f", total));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmProducts().setVisible(true));
    }
}
