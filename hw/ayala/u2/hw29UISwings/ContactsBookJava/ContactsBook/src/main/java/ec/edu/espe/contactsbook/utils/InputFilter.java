package ec.edu.espe.contactsbook.utils;

import java.awt.Toolkit;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.JTextComponent;

/**
 * Blocks wrong characters while the user types or pastes.
 *
 * @author Enrique Ayala, LogicalLords, @ESPE
 */
public class InputFilter extends DocumentFilter {

    private final String allowedPattern;
    private final int maximumLength;

    private InputFilter(String allowedPattern, int maximumLength) {
        this.allowedPattern = allowedPattern;
        this.maximumLength = maximumLength;
    }

    /**
     * @param field text component to control
     * @param allowedPattern regular expression that every partial text must match
     * @param maximumLength maximum number of characters
     */
    public static void apply(JTextComponent field, String allowedPattern, int maximumLength) {
        AbstractDocument document = (AbstractDocument) field.getDocument();
        document.setDocumentFilter(new InputFilter(allowedPattern, maximumLength));
    }

    @Override
    public void insertString(FilterBypass bypass, int offset, String text, AttributeSet attributes)
            throws BadLocationException {
        replace(bypass, offset, 0, text, attributes);
    }

    @Override
    public void replace(FilterBypass bypass, int offset, int length, String text, AttributeSet attributes)
            throws BadLocationException {
        String current = bypass.getDocument().getText(0, bypass.getDocument().getLength());
        String added = text == null ? "" : text;
        String result = current.substring(0, offset) + added + current.substring(offset + length);

        if (result.length() <= maximumLength && result.matches(allowedPattern)) {
            super.replace(bypass, offset, length, text, attributes);
        } else {
            Toolkit.getDefaultToolkit().beep();
        }
    }
}
