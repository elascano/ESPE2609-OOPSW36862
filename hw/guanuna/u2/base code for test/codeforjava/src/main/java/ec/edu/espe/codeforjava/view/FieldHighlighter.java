package ec.edu.espe.codeforjava.view;

import javax.swing.BorderFactory;
import javax.swing.border.Border;
import javax.swing.text.JTextComponent;
import java.awt.Color;

/**
 * Pinta en rojo los campos de texto inválidos y restaura su apariencia
 * original cuando el valor vuelve a ser correcto.
 *
 * <p>No modifica el diseño del formulario: solo cambia el fondo, el borde y
 * el tooltip del componente mientras el dato es inválido.</p>
 */
public final class FieldHighlighter {

    private static final Color INVALID_BACKGROUND = new Color(255, 205, 210);
    private static final Color INVALID_BORDER = new Color(198, 40, 40);

    private static final String ORIGINAL_BACKGROUND = "validation.originalBackground";
    private static final String ORIGINAL_BORDER = "validation.originalBorder";
    private static final String ORIGINAL_TOOLTIP = "validation.originalTooltip";

    private FieldHighlighter() {
    }

    public static void markInvalid(JTextComponent field, String message) {
        if (field == null) {
            return;
        }

        rememberAppearance(field);
        field.setBackground(INVALID_BACKGROUND);
        field.setBorder(BorderFactory.createLineBorder(INVALID_BORDER, 1));
        field.setToolTipText(message);
    }

    public static void markValid(JTextComponent field) {
        if (field == null) {
            return;
        }

        Object background = field.getClientProperty(ORIGINAL_BACKGROUND);
        if (background instanceof Color color) {
            field.setBackground(color);
        }

        Object border = field.getClientProperty(ORIGINAL_BORDER);
        if (border instanceof Border originalBorder) {
            field.setBorder(originalBorder);
        }

        Object tooltip = field.getClientProperty(ORIGINAL_TOOLTIP);
        field.setToolTipText(tooltip == null ? null : tooltip.toString());
    }

    private static void rememberAppearance(JTextComponent field) {
        if (field.getClientProperty(ORIGINAL_BACKGROUND) == null) {
            field.putClientProperty(ORIGINAL_BACKGROUND, field.getBackground());
        }
        if (field.getClientProperty(ORIGINAL_BORDER) == null) {
            field.putClientProperty(ORIGINAL_BORDER, field.getBorder());
        }
        if (field.getClientProperty(ORIGINAL_TOOLTIP) == null && field.getToolTipText() != null) {
            field.putClientProperty(ORIGINAL_TOOLTIP, field.getToolTipText());
        }
    }

    /**
     * Permite registrar el tooltip inicial antes de cualquier validación.
     */
    public static void setHint(JTextComponent field, String hint) {
        if (field == null) {
            return;
        }
        field.setToolTipText(hint);
        field.putClientProperty(ORIGINAL_TOOLTIP, hint);
    }
}
