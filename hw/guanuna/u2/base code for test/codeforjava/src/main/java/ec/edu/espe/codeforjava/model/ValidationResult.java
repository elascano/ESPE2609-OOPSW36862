package ec.edu.espe.codeforjava.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringJoiner;

/**
 * Resultado de una validación.
 *
 * <p>Asocia el nombre lógico de cada campo con el mensaje de error que debe
 * mostrarse. De esta forma la vista puede pintar en rojo exactamente los
 * campos que fallaron, sin repetir las reglas de validación.</p>
 */
public final class ValidationResult {

    private final Map<String, String> errors = new LinkedHashMap<>();

    public void addError(String field, String message) {
        if (message != null && !message.isBlank()) {
            errors.put(field, message);
        }
    }

    public boolean isValid() {
        return errors.isEmpty();
    }

    public boolean hasError(String field) {
        return errors.containsKey(field);
    }

    public String getMessage(String field) {
        return errors.get(field);
    }

    public Map<String, String> getErrors() {
        return Collections.unmodifiableMap(errors);
    }

    public String getSummary() {
        if (errors.isEmpty()) {
            return "";
        }
        StringJoiner joiner = new StringJoiner("\n", "", "");
        for (String message : errors.values()) {
            joiner.add("- " + message);
        }
        return joiner.toString();
    }
}
