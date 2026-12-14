package ec.edu.espe.codeforjava.utils;

/**
 * Contrato para proteger contraseñas antes de guardarlas.
 */
public interface PasswordEncryptor {

    /**
     * Convierte una contraseña en texto plano en un hash seguro.
     */
    String encrypt(String plainPassword);

    /**
     * Comprueba si una contraseña en texto plano corresponde al hash guardado.
     */
    boolean matches(String plainPassword, String encryptedPassword);
}
