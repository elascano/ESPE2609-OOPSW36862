package ec.edu.espe.contactsbook.utils;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Window;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Modal dialog with a calendar widget to pick a date.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public final class CalendarPicker {

    private CalendarPicker() {
    }

    /**
     * @param initial date shown first (may be null)
     * @param maxDate last date that can be chosen (may be null)
     * @return the chosen date or null if the user cancelled
     */
    public static LocalDate pick(Component parent, LocalDate initial, LocalDate maxDate) {
        Window owner = parent == null ? null : SwingUtilities.getWindowAncestor(parent);
        JDialog dialog = new JDialog(owner, "Select a date", JDialog.ModalityType.APPLICATION_MODAL);
        LocalDate[] result = new LocalDate[1];

        CalendarPanel calendar = new CalendarPanel(initial);
        calendar.setMaxDate(maxDate);
        calendar.setOnSelect(date -> {
            result[0] = date;
            dialog.dispose();
        });

        JButton btnToday = UiUtils.button("Today", e -> {
            LocalDate today = LocalDate.now();
            if (maxDate == null || !today.isAfter(maxDate)) {
                result[0] = today;
                dialog.dispose();
            } else {
                calendar.setShownMonth(java.time.YearMonth.from(today));
            }
        });
        JButton btnCancel = UiUtils.button("Cancel", e -> dialog.dispose());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttons.add(btnToday);
        buttons.add(btnCancel);

        dialog.add(calendar, BorderLayout.CENTER);
        dialog.add(buttons, BorderLayout.SOUTH);
        dialog.pack();
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
        return result[0];
    }
}
