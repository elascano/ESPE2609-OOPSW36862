package ec.edu.espe.codeforjava.model;

/**
 * Excepción de la capa de persistencia.
 *
 * <p>Los controladores no deberían conocer detalles del driver de MongoDB;
 * esta excepción traduce esos fallos a un error del dominio de la aplicación.</p>
 */
public class DataAccessException extends RuntimeException {

    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
