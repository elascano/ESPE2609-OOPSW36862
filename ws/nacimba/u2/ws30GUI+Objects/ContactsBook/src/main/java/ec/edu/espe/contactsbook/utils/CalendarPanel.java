package ec.edu.espe.contactsbook.utils;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.Month;
import java.time.MonthDay;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;

/**
 * Calendar widget: month/year selectors and a grid of days.
 * Days can be marked (e.g. birthdays) and dates after a maximum can be disabled.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class CalendarPanel extends JPanel {

    private static final String[] DAYS = {"Mo", "Tu", "We", "Th", "Fr", "Sa", "Su"};
    private static final Color MARK_COLOR = new Color(255, 226, 170);

    private YearMonth shown;
    private LocalDate selected;
    private LocalDate maxDate;
    private Map<MonthDay, String> marks = new HashMap<>();
    private Consumer<LocalDate> onSelect = date -> { };
    private Consumer<YearMonth> onMonthChange = month -> { };

    private final JComboBox<String> cmbMonth = new JComboBox<>();
    private final JSpinner spnYear;
    private final JPanel grid = new JPanel(new GridLayout(7, 7, 2, 2));
    private boolean updating;

    public CalendarPanel(LocalDate initial) {
        super(new BorderLayout(4, 4));
        LocalDate start = initial != null ? initial : LocalDate.now();
        shown = YearMonth.from(start);
        selected = initial;

        for (Month month : Month.values()) {
            cmbMonth.addItem(month.getDisplayName(TextStyle.FULL, Locale.ENGLISH));
        }
        spnYear = new JSpinner(new SpinnerNumberModel(shown.getYear(), 1900, 2100, 1));
        spnYear.setEditor(new JSpinner.NumberEditor(spnYear, "#"));

        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER, 3, 2));
        header.add(navButton("<<", -12));
        header.add(navButton("<", -1));
        header.add(cmbMonth);
        header.add(spnYear);
        header.add(navButton(">", 1));
        header.add(navButton(">>", 12));

        cmbMonth.addActionListener(e -> controlsChanged());
        spnYear.addChangeListener(e -> controlsChanged());

        grid.setBackground(Color.WHITE);
        add(header, BorderLayout.NORTH);
        add(grid, BorderLayout.CENTER);
        setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        setPreferredSize(new Dimension(410, 270));
        syncControls();
        refresh();
    }

    private JButton navButton(String text, int months) {
        JButton button = new JButton(text);
        button.setMargin(new Insets(2, 6, 2, 6));
        button.setFocusable(false);
        button.addActionListener(e -> {
            YearMonth target = shown.plusMonths(months);
            if (target.getYear() >= 1900 && target.getYear() <= 2100) {
                setShownMonth(target);
            }
        });
        return button;
    }

    private void controlsChanged() {
        if (updating) {
            return;
        }
        shown = YearMonth.of((Integer) spnYear.getValue(), cmbMonth.getSelectedIndex() + 1);
        refresh();
        onMonthChange.accept(shown);
    }

    private void syncControls() {
        updating = true;
        cmbMonth.setSelectedIndex(shown.getMonthValue() - 1);
        spnYear.setValue(shown.getYear());
        updating = false;
    }

    public void setShownMonth(YearMonth month) {
        shown = month;
        syncControls();
        refresh();
        onMonthChange.accept(shown);
    }

    public YearMonth getShownMonth() {
        return shown;
    }

    public LocalDate getSelected() {
        return selected;
    }

    public void setSelected(LocalDate date) {
        selected = date;
        if (date != null) {
            shown = YearMonth.from(date);
            syncControls();
        }
        refresh();
    }

    public void setMaxDate(LocalDate maxDate) {
        this.maxDate = maxDate;
        refresh();
    }

    /** Marks days by month and day (every year), with a tooltip text. */
    public void setMarks(Map<MonthDay, String> marks) {
        this.marks = marks == null ? new HashMap<>() : marks;
        refresh();
    }

    public void setOnSelect(Consumer<LocalDate> onSelect) {
        this.onSelect = onSelect;
    }

    public void setOnMonthChange(Consumer<YearMonth> onMonthChange) {
        this.onMonthChange = onMonthChange;
    }

    private void refresh() {
        grid.removeAll();
        for (String day : DAYS) {
            JLabel label = new JLabel(day, SwingConstants.CENTER);
            label.setFont(label.getFont().deriveFont(Font.BOLD));
            label.setOpaque(true);
            label.setBackground(new Color(0xDD, 0xE6, 0xF0));
            grid.add(label);
        }
        int offset = shown.atDay(1).getDayOfWeek().getValue() - 1;
        int length = shown.lengthOfMonth();
        LocalDate today = LocalDate.now();
        for (int i = 0; i < 42; i++) {
            int day = i - offset + 1;
            if (day < 1 || day > length) {
                JLabel empty = new JLabel();
                empty.setOpaque(true);
                empty.setBackground(Color.WHITE);
                grid.add(empty);
                continue;
            }
            grid.add(createCell(shown.atDay(day), today, i % 7 >= 5));
        }
        grid.revalidate();
        grid.repaint();
    }

    private JLabel createCell(LocalDate date, LocalDate today, boolean weekend) {
        JLabel cell = new JLabel(String.valueOf(date.getDayOfMonth()), SwingConstants.CENTER);
        cell.setOpaque(true);
        boolean disabled = maxDate != null && date.isAfter(maxDate);
        String mark = marks.get(MonthDay.from(date));

        Color background = mark != null ? MARK_COLOR : Color.WHITE;
        Color foreground = weekend ? new Color(0xB0, 0x30, 0x30) : Color.BLACK;
        if (date.equals(selected)) {
            background = UiUtils.PRIMARY;
            foreground = Color.WHITE;
        }
        if (disabled) {
            foreground = Color.LIGHT_GRAY;
        }
        cell.setBackground(background);
        cell.setForeground(foreground);
        cell.setBorder(date.equals(today)
                ? BorderFactory.createLineBorder(UiUtils.PRIMARY, 2)
                : BorderFactory.createLineBorder(new Color(228, 228, 228)));
        if (mark != null) {
            cell.setToolTipText(mark);
        }
        if (!disabled) {
            cell.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            cell.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    selected = date;
                    refresh();
                    onSelect.accept(date);
                }
            });
        }
        return cell;
    }
}
