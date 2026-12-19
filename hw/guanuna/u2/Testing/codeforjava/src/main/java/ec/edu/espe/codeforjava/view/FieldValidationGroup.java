package ec.edu.espe.codeforjava.view;

import ec.edu.espe.codeforjava.model.ValidationResult;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.JTextComponent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * Agrupa varios campos de texto y aplica la misma regla de validación en vivo
 * mientras el usuario escribe y al perder el foco.
 *
 * <p>También permite aplicar el {@link ValidationResult} que devuelve el
 * controlador, de modo que los errores de persistencia (por ejemplo, un ID
 * repetido) se muestren en el campo correspondiente.</p>
 */
public final class FieldValidationGroup {

    private final Map<JTextComponent, FieldBinding> bindings = new LinkedHashMap<>();

    public void add(JTextComponent field, String fieldKey, Function<String, String> rule) {
        FieldBinding binding = new FieldBinding(fieldKey, rule);
        bindings.put(field, binding);

        field.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent event) {
                validate(field, binding);
            }

            @Override
            public void removeUpdate(DocumentEvent event) {
                validate(field, binding);
            }

            @Override
            public void changedUpdate(DocumentEvent event) {
                validate(field, binding);
            }
        });

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent event) {
                validate(field, binding);
            }
        });
    }

    public void apply(ValidationResult result) {
        for (Map.Entry<JTextComponent, FieldBinding> entry : bindings.entrySet()) {
            JTextComponent field = entry.getKey();
            FieldBinding binding = entry.getValue();
            String error = result.getMessage(binding.fieldKey);

            if (error != null) {
                FieldHighlighter.markInvalid(field, error);
            } else {
                FieldHighlighter.markValid(field);
            }
        }
    }

    public void validateAll() {
        for (Map.Entry<JTextComponent, FieldBinding> entry : bindings.entrySet()) {
            validate(entry.getKey(), entry.getValue());
        }
    }

    public void clearAll() {
        for (JTextComponent field : bindings.keySet()) {
            FieldHighlighter.markValid(field);
        }
    }

    private void validate(JTextComponent field, FieldBinding binding) {
        String error = binding.rule.apply(field.getText());
        if (error != null) {
            FieldHighlighter.markInvalid(field, error);
        } else {
            FieldHighlighter.markValid(field);
        }
    }

    private static final class FieldBinding {

        private final String fieldKey;
        private final Function<String, String> rule;

        private FieldBinding(String fieldKey, Function<String, String> rule) {
            this.fieldKey = fieldKey;
            this.rule = rule;
        }
    }
}
