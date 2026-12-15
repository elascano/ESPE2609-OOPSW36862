package ec.edu.espe.codeforjava.model;

/**
 * Se lanza cuando ya existe un contacto con el mismo ID en MongoDB.
 */
public class DuplicateContactException extends DataAccessException {

    public DuplicateContactException(String message, Throwable cause) {
        super(message, cause);
    }
}
