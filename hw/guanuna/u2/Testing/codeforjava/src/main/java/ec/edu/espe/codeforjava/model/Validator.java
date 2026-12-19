package ec.edu.espe.codeforjava.model;

/**
 * Contrato genérico para validadores de entidades.
 *
 * @param <T> tipo de objeto que se va a validar
 */
public interface Validator<T> {

    ValidationResult validate(T target);
}
