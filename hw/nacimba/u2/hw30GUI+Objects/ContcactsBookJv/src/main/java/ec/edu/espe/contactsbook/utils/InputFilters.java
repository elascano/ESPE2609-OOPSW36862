package ec.edu.espe.contactsbook.utils;

import java.util.function.Predicate;
import java.util.regex.Pattern;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.JTextComponent;

/**
 * Blocks wrong characters while the user types (or pastes) in a text component.
 * A change is accepted only if the resulting full text still matches the rule.
 *
 * @author Nacimba Mateo, Group5, @ESPE
 */
public final class InputFilters {

    // Rules for "text that is allowed while typing" (they accept partial values)
    public static final Predicate<String> ID = regex("|[1-9]\\d{0,8}");
    public static final Predicate<String> FULL_NAME = regex("(?! )(?!.*  )[\\p{L} '\\-]{0,60}");
    public static final Predicate<String> EMAIL = regex("[A-Za-z0-9._%+\\-@]{0,100}");
    public static final Predicate<String> CELL_PHONE = regex("|0|09\\d{0,8}");
    public static final Predicate<String> INSTAGRAM = regex("@?[A-Za-z0-9._]{0,30}");
    public static final Predicate<String> FACEBOOK = regex("[A-Za-z0-9.]{0,50}");
    public static final Predicate<String> BIRTH_DATE = regex("[0-9/]{0,10}");
    public static final Predicate<String> COMMENTS = s -> s.length() <= 200;

    private InputFilters() { }

    private static Predicate<String> regex(String re) {
        Pattern p = Pattern.compile(re);
        return s -> p.matcher(s).matches();
    }

    /** Installs the rule in the component. If autoSlash is true, adds "/" after day and month (dd/MM/yyyy). */
    public static void apply(JTextComponent component, Predicate<String> allowed, boolean autoSlash) {
        ((AbstractDocument) component.getDocument()).setDocumentFilter(new RuleFilter(allowed, autoSlash));
    }

    public static void apply(JTextComponent component, Predicate<String> allowed) {
        apply(component, allowed, false);
    }

    private static final class RuleFilter extends DocumentFilter {
        private final Predicate<String> allowed;
        private final boolean autoSlash;

        RuleFilter(Predicate<String> allowed, boolean autoSlash) {
            this.allowed = allowed;
            this.autoSlash = autoSlash;
        }

        @Override
        public void insertString(FilterBypass fb, int offset, String text, AttributeSet attr) throws BadLocationException {
            replace(fb, offset, 0, text, attr);
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            String current = fb.getDocument().getText(0, fb.getDocument().getLength());
            String insert = text == null ? "" : text;
            StringBuilder result = new StringBuilder(current).replace(offset, offset + length, insert);
            if (!allowed.test(result.toString())) {
                java.awt.Toolkit.getDefaultToolkit().beep();
                return;
            }
            if (autoSlash && insert.length() == 1 && Character.isDigit(insert.charAt(0))
                    && offset + length == current.length()
                    && (result.length() == 2 || result.length() == 5)) {
                String withSlash = result + "/";
                if (allowed.test(withSlash)) {
                    insert = insert + "/";
                }
            }
            super.replace(fb, offset, length, insert, attrs);
        }
    }
}
