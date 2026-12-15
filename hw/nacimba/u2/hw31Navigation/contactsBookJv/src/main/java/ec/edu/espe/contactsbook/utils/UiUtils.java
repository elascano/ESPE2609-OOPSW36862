package ec.edu.espe.contactsbook.utils;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Window;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.JTextComponent;

/**
 * Small helpers shared by every screen.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public final class UiUtils {

    public static final Color PRIMARY = new Color(0x2F, 0x5D, 0x8A);
    public static final Color INVALID = new Color(255, 205, 205);
    public static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 22);

    private static final String ORIGINAL_BORDER = "originalBorder";

    private UiUtils() {
    }

    public static void installLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UiUtils.class.getName())
                    .log(java.util.logging.Level.WARNING, null, ex);
        }
    }

    /** Blue banner with a white title, used at the top of every screen. */
    public static JPanel titlePanel(String text) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 12));
        panel.setBackground(PRIMARY);
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(TITLE_FONT);
        label.setForeground(Color.WHITE);
        panel.add(label);
        return panel;
    }

    public static JButton button(String text, ActionListener listener) {
        JButton button = new JButton(text);
        button.addActionListener(listener);
        return button;
    }

    /** Red background for text fields, red border for any other component. */
    public static void markInvalid(JComponent component, boolean invalid) {
        if (component instanceof JTextComponent) {
            component.setBackground(invalid ? INVALID : Color.WHITE);
            return;
        }
        if (component.getClientProperty(ORIGINAL_BORDER) == null) {
            Border original = component.getBorder();
            component.putClientProperty(ORIGINAL_BORDER, original == null ? BorderFactory.createEmptyBorder() : original);
        }
        component.setBorder(invalid
                ? BorderFactory.createLineBorder(Color.RED, 2)
                : (Border) component.getClientProperty(ORIGINAL_BORDER));
    }

    /** Only lets the user type characters that match the regex (per typed text) up to maxLength. */
    public static void restrictInput(JTextComponent field, String allowedPattern, int maxLength) {
        ((AbstractDocument) field.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String text, AttributeSet attr)
                    throws BadLocationException {
                replace(fb, offset, 0, text, attr);
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                    throws BadLocationException {
                String value = text == null ? "" : text;
                int newLength = fb.getDocument().getLength() - length + value.length();
                if (value.matches(allowedPattern) && newLength <= maxLength) {
                    super.replace(fb, offset, length, value, attrs);
                } else {
                    java.awt.Toolkit.getDefaultToolkit().beep();
                }
            }
        });
    }

    public static DefaultTableModel readOnlyModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int column) {
                if (getRowCount() > 0 && getValueAt(0, column) != null) {
                    return getValueAt(0, column).getClass();
                }
                return Object.class;
            }
        };
    }

    public static JTable createTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setAutoCreateRowSorter(true);
        table.setRowHeight(24);
        table.setFillsViewportHeight(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        return table;
    }

    public static void showInfo(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Contacts Book", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showWarning(Component parent, String title, String message) {
        JOptionPane.showMessageDialog(parent, message, title, JOptionPane.WARNING_MESSAGE);
    }

    public static void showError(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirm(Component parent, String message) {
        return JOptionPane.showConfirmDialog(parent, message, "Confirm",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    public static void minSize(Window window, int width, int height) {
        window.setMinimumSize(new Dimension(width, height));
    }
}
