/**
 * Credenciales del usuario de la aplicación. Por ahora están fijas en el código.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
export class LoginValidator {
    private static readonly USER_NAME = "Andres";
    private static readonly PASSWORD = "Pachacama";

    public static isValid(userName: string, password: string): boolean {
        return userName.trim() === LoginValidator.USER_NAME && password === LoginValidator.PASSWORD;
    }
}
