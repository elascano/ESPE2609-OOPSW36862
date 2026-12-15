package ec.edu.espe.contactsbook.view;

import ec.edu.espe.contactsbook.controller.ContactController;
import ec.edu.espe.contactsbook.model.Contact;
import ec.edu.espe.contactsbook.utils.CalendarPanel;
import ec.edu.espe.contactsbook.utils.DateUtils;
import ec.edu.espe.contactsbook.utils.Session;
import ec.edu.espe.contactsbook.utils.UiUtils;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.MonthDay;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Main menu: navigation buttons, statistics, calendar widget and next birthdays.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class FrmContactsBook extends JFrame {

    private final ContactController controller = ContactController.getInstance();
    private final JLabel lblClock = new JLabel();
    private Timer clock;

    public FrmContactsBook() {
        setTitle("Contacts Book - Main menu");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setJMenuBar(NavigationMenu.create(this));
        initComponents();
        pack();
        UiUtils.minSize(this, 760, 480);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        add(UiUtils.titlePanel("MATEO'S CONTACT BOOK"), BorderLayout.NORTH);

        // ---- left: welcome + buttons + statistics
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 10));

        JLabel lblWelcome = new JLabel("Welcome, " + Session.getUser().getUserName()
                + " (" + Session.getUser().getType() + ")");
        lblWelcome.setFont(lblWelcome.getFont().deriveFont(Font.BOLD, 16f));
        left.add(lblWelcome);
        left.add(Box.createVerticalStrut(14));

        JPanel buttons = new JPanel(new GridLayout(2, 2, 10, 10));
        JButton btnAdd = UiUtils.button("Add contact", e -> AppNavigator.showAdd(this));
        btnAdd.setEnabled(Session.isManager());
        buttons.add(btnAdd);
        buttons.add(UiUtils.button("Search contacts", e -> AppNavigator.showSearch(this)));
        buttons.add(UiUtils.button("Birthdays calendar", e -> AppNavigator.showCalendar(this)));
        buttons.add(UiUtils.button("Reports", e -> AppNavigator.showReports(this)));
        for (java.awt.Component c : buttons.getComponents()) {
            c.setPreferredSize(new Dimension(150, 48));
        }
        buttons.setAlignmentX(LEFT_ALIGNMENT);
        left.add(buttons);
        left.add(Box.createVerticalStrut(16));

        List<Contact> all = controller.findAll();
        long known = all.stream().filter(Contact::isIsKnown).count();
        int thisMonth = (int) all.stream().filter(c -> DateUtils.toLocalDate(c.getBirthDate()).getMonth()
                == LocalDate.now().getMonth()).count();
        left.add(new JLabel("Total contacts: " + all.size() + "   |   Known: " + known
                + "   |   Birthdays this month: " + thisMonth));
        left.add(Box.createVerticalStrut(12));

        JLabel lblNext = new JLabel("Next birthdays:");
        lblNext.setFont(lblNext.getFont().deriveFont(Font.BOLD));
        left.add(lblNext);
        LocalDate today = LocalDate.now();
        for (Contact c : controller.upcomingBirthdays(4)) {
            LocalDate next = DateUtils.nextBirthday(c.getBirthDate(), today);
            long days = ChronoUnit.DAYS.between(today, next);
            left.add(new JLabel("  - " + c.getFullName() + "  " + next.format(DateTimeFormatter.ofPattern("dd/MM"))
                    + (days == 0 ? "  (TODAY!)" : "  (in " + days + " days)")));
        }
        add(left, BorderLayout.CENTER);

        // ---- right: calendar widget
        Map<MonthDay, String> marks = new HashMap<>();
        for (Contact c : all) {
            marks.merge(MonthDay.from(DateUtils.toLocalDate(c.getBirthDate())), "Birthday: " + c.getFullName(),
                    (a, b) -> a + ", " + b.substring(10));
        }
        CalendarPanel calendar = new CalendarPanel(null);
        calendar.setMarks(marks);
        calendar.setBorder(BorderFactory.createTitledBorder("Calendar (orange = birthday)"));
        calendar.setPreferredSize(new Dimension(410, 300));
        JPanel right = new JPanel(new BorderLayout());
        right.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 14));
        right.add(calendar, BorderLayout.NORTH);
        add(right, BorderLayout.EAST);

        // ---- bottom: status bar with the clock
        JPanel status = new JPanel(new BorderLayout());
        status.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        status.add(new JLabel("Contacts Book 0.9.0"), BorderLayout.WEST);
        status.add(lblClock, BorderLayout.EAST);
        add(status, BorderLayout.SOUTH);
        updateClock();
        clock = new Timer(1000, e -> updateClock());
        clock.start();
    }

    private void updateClock() {
        lblClock.setText(java.time.LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy  HH:mm:ss", Locale.ENGLISH)));
    }

    @Override
    public void dispose() {
        if (clock != null) {
            clock.stop();
        }
        super.dispose();
    }

    public static void main(String[] args) {
        UiUtils.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> {
            Session.setUser(new ec.edu.espe.contactsbook.model.User("Mateo", "", "Manager"));
            new FrmContactsBook().setVisible(true);
        });
    }
}
