# Credenciales del usuario de la aplicación. Por ahora están fijas en el código.
# @author Andrés Pachacama, ByteWorks, @ESPE


class LoginValidator:
    _USER_NAME = "Andres"
    _PASSWORD = "Pachacama"

    @staticmethod
    def is_valid(user_name: str, password: str) -> bool:
        return user_name.strip() == LoginValidator._USER_NAME and password == LoginValidator._PASSWORD
