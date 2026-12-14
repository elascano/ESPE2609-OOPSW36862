package ec.edu.espe.codeforjava.view;

import ec.edu.espe.codeforjava.model.ValidationResult;
import org.junit.jupiter.api.Test;

import javax.swing.JTextField;
import java.awt.Color;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class FieldValidationGroupTest {

    @Test
    void pintaElCampoEnRojoYRestauraSuColorOriginal() {
        JTextField field = new JTextField();
        Color originalBackground = field.getBackground();

        FieldHighlighter.setHint(field, "Valor obligatorio");
        FieldValidationGroup group = new FieldValidationGroup();
        group.add(field, "name", value -> value.isBlank() ? "El valor es obligatorio." : null);

        field.setText("Cristopher");
        assertEquals(originalBackground, field.getBackground());

        field.setText("");
        assertNotEquals(originalBackground, field.getBackground());
        assertEquals("El valor es obligatorio.", field.getToolTipText());

        group.apply(new ValidationResult());
        assertEquals(originalBackground, field.getBackground());
        assertEquals("Valor obligatorio", field.getToolTipText());
    }

    @Test
    void aplicaElErrorQueDevuelveElControlador() {
        JTextField field = new JTextField("1");
        Color originalBackground = field.getBackground();
        FieldValidationGroup group = new FieldValidationGroup();
        group.add(field, "id", value -> null);

        ValidationResult result = new ValidationResult();
        result.addError("id", "Ya existe un contacto con ese ID.");
        group.apply(result);

        assertNotEquals(originalBackground, field.getBackground());
        assertEquals("Ya existe un contacto con ese ID.", field.getToolTipText());
    }
}
