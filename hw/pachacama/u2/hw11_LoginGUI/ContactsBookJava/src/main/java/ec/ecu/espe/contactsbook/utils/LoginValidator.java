package ec.ecu.espe.contactsbook.utils;

/**
 * Credenciales del usuario de la aplicación. Por ahora están fijas en el
 * código; más adelante se pueden leer de un archivo o de una base de datos.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public final class LoginValidator {

    private static final String USER_NAME = "Andres";
    private static final String PASSWORD = "Pachacama";

    private LoginValidator() {
    }

    public static boolean isValid(String userName, char[] password) {
        return USER_NAME.equals(userName.trim()) && PASSWORD.equals(new String(password));
    }
}
