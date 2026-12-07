package ec.ecu.espe.contactsbook.utils;

import java.util.regex.Pattern;
import javax.swing.UIManager;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

/**
 * Filtro de entrada para JTextField: bloquea, mientras el usuario escribe o
 * pega texto, cualquier carácter no permitido y cualquier texto que supere la
 * longitud máxima.
 *
 * Se usa DocumentFilter en lugar de KeyTyped porque también intercepta el
 * texto pegado con Ctrl+V o arrastrado, que KeyTyped no detecta.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public final class InputFilter extends DocumentFilter {

    private static final String LETTERS_AND_SPACES = "[\\p{L} ]";
    private static final String DIGITS = "[0-9]";

    private final Pattern allowedCharacter;
    private final int maxLength;

    private InputFilter(String allowedCharacterRegex, int maxLength) {
        this.allowedCharacter = Pattern.compile(allowedCharacterRegex);
        this.maxLength = maxLength;
    }

    /**
     * Letras de cualquier alfabeto (incluye tildes, ñ y ü) y espacios.
     */
    public static InputFilter lettersAndSpaces(int maxLength) {
        return new InputFilter(LETTERS_AND_SPACES, maxLength);
    }

    /**
     * Solo dígitos 0-9.
     */
    public static InputFilter digitsOnly(int maxLength) {
        return new InputFilter(DIGITS, maxLength);
    }

    @Override
    public void insertString(FilterBypass bypass, int offset, String text, AttributeSet attributes)
            throws BadLocationException {
        if (isAllowed(bypass, text, 0)) {
            super.insertString(bypass, offset, text, attributes);
        } else {
            rejectInput();
        }
    }

    @Override
    public void replace(FilterBypass bypass, int offset, int length, String text, AttributeSet attributes)
            throws BadLocationException {
        if (isAllowed(bypass, text, length)) {
            super.replace(bypass, offset, length, text, attributes);
        } else {
            rejectInput();
        }
    }

    private boolean isAllowed(FilterBypass bypass, String text, int replacedLength) {
        if (text == null || text.isEmpty()) {
            return true;
        }
        return fitsMaxLength(bypass, text, replacedLength) && containsOnlyAllowedCharacters(text);
    }

    private boolean fitsMaxLength(FilterBypass bypass, String text, int replacedLength) {
        int resultingLength = bypass.getDocument().getLength() - replacedLength + text.length();
        return resultingLength <= maxLength;
    }

    private boolean containsOnlyAllowedCharacters(String text) {
        return text.codePoints()
                .mapToObj(Character::toString)
                .allMatch(character -> allowedCharacter.matcher(character).matches());
    }

    private void rejectInput() {
        UIManager.getLookAndFeel().provideErrorFeedback(null);
    }
}
