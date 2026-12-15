package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.controller.ContactController;
import ec.edu.espe.contactsbook.model.Contact;
import ec.edu.espe.contactsbook.utils.CalendarPanel;
import ec.edu.espe.contactsbook.utils.DateUtils;
import ec.edu.espe.contactsbook.utils.UiUtils;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.time.LocalDate;
import java.time.MonthDay;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Calendar of birthdays. Orange days have a birthday; click a day to filter the table.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class FrmCalendar extends JFrame {

    private final ContactController controller = ContactController.getInstance();
    private final CalendarPanel calendar = new CalendarPanel(null);
    private final DefaultTableModel model = UiUtils.readOnlyModel("Day", "Full Name", "Birth Date", "Turns", "Cell Phone");
    private final JTable table = UiUtils.createTable(model);
    private final JLabel lblInfo = new JLabel(" ");

    public FrmCalendar() {
        setTitle("Contacts Book - Birthdays calendar");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setJMenuBar(NavigationMenu.create(this));
        initComponents();
        pack();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        add(UiUtils.titlePanel("BIRTHDAYS CALENDAR"), BorderLayout.NORTH);

        Map<MonthDay, String> marks = new HashMap<>();
        for (Contact c : controller.findAll()) {
            marks.merge(MonthDay.from(DateUtils.toLocalDate(c.getBirthDate())), c.getFullName(),
                    (a, b) -> a + ", " + b);
        }
        calendar.setMarks(marks);
        calendar.setPreferredSize(new Dimension(410, 300));
        calendar.setOnSelect(date -> showBirthdays(date.getMonthValue(), date.getDayOfMonth(), date));
        calendar.setOnMonthChange(month -> showBirthdays(month.getMonthValue(), 0, null));

        JPanel left = new JPanel(new BorderLayout());
        left.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 5));
        left.add(calendar, BorderLayout.NORTH);
        add(left, BorderLayout.WEST);

        JPanel right = new JPanel(new BorderLayout(0, 6));
        right.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 10));
        right.add(lblInfo, BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(480, 300));
        right.add(scroll, BorderLayout.CENTER);
        add(right, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        buttons.add(UiUtils.button("Today", e -> {
            calendar.setSelected(LocalDate.now());
            showBirthdays(LocalDate.now().getMonthValue(), LocalDate.now().getDayOfMonth(), LocalDate.now());
        }));
        buttons.add(UiUtils.button("Menu", e -> AppNavigator.showMenu(this)));
        add(buttons, BorderLayout.SOUTH);

        showBirthdays(YearMonth.now().getMonthValue(), 0, null);
    }

    /** @param day 0 to show the whole month */
    private void showBirthdays(int month, int day, LocalDate selected) {
        model.setRowCount(0);
        for (Contact c : controller.findAll()) {
            LocalDate birth = DateUtils.toLocalDate(c.getBirthDate());
            if (birth.getMonthValue() == month && (day == 0 || birth.getDayOfMonth() == day)) {
                int turns = (selected != null ? selected.getYear() : calendar.getShownMonth().getYear())
                        - birth.getYear();
                model.addRow(new Object[]{birth.getDayOfMonth(), c.getFullName(), DateUtils.format(birth),
                    turns, c.getCellPhoneNumber()});
            }
        }
        String monthName = java.time.Month.of(month).getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        lblInfo.setText(model.getRowCount() + " birthday(s) "
                + (day == 0 ? "in " + monthName : "on " + monthName + " " + day));
    }

    public static void main(String[] args) {
        UiUtils.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> {
            ec.edu.espe.contactsbook.utils.Session.setUser(
                    new ec.edu.espe.contactsbook.model.User("Mateo", "", "Manager"));
            new FrmCalendar().setVisible(true);
        });
    }
}
