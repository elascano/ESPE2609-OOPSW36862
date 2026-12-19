package ec.edu.espe.codeforjava.controller;

import ec.edu.espe.codeforjava.model.DataAccessException;
import ec.edu.espe.codeforjava.model.User;
import ec.edu.espe.codeforjava.model.UserRole;
import ec.edu.espe.codeforjava.model.UserRepository;
import ec.edu.espe.codeforjava.utils.PasswordEncryptor;
import ec.edu.espe.codeforjava.model.UserValidator;
import ec.edu.espe.codeforjava.model.ValidationResult;

import java.util.Locale;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controlador de inicio de sesión.
 *
 * <p>Coordina validación, acceso a datos y verificación de contraseña.
 * La vista no conoce ni MongoDB ni PBKDF2.</p>
 */
public class LoginController {

    private static final Logger LOGGER = Logger.getLogger(LoginController.class.getName());

    private final UserRepository userRepository;
    private final PasswordEncryptor passwordEncryptor;
    private final UserValidator userValidator;
    private final DatabaseBootstrap databaseBootstrap;

    public LoginController(UserRepository userRepository, PasswordEncryptor passwordEncryptor,
            UserValidator userValidator, DatabaseBootstrap databaseBootstrap) {
        this.userRepository = userRepository;
        this.passwordEncryptor = passwordEncryptor;
        this.userValidator = userValidator;
        this.databaseBootstrap = databaseBootstrap;
    }

    public LoginResult login(String username, String password, String roleDisplayName) {
        ValidationResult validation = userValidator.validate(
                new UserValidator.Credentials(username, password, roleDisplayName));
        if (!validation.isValid()) {
            return LoginResult.validationFailure(validation);
        }

        try {
            databaseBootstrap.ensureReady();

            String normalizedUsername = username.trim().toLowerCase(Locale.ROOT);
            Optional<User> storedUser = userRepository.findByUsername(normalizedUsername);
            if (storedUser.isEmpty() || !storedUser.get().isActive()) {
                return LoginResult.authenticationFailure();
            }

            User user = storedUser.get();
            if (!passwordEncryptor.matches(password, user.getPasswordHash())) {
                return LoginResult.authenticationFailure();
            }

            Optional<UserRole> selectedRole = UserRole.fromDisplayName(roleDisplayName);
            if (selectedRole.isEmpty() || selectedRole.get() != user.getRole()) {
                return LoginResult.roleMismatch();
            }

            return LoginResult.success(user);
        } catch (DataAccessException ex) {
            LOGGER.log(Level.SEVERE, "Error de acceso a MongoDB durante el login.", ex);
            return LoginResult.error("No se pudo conectar con MongoDB. Revisa tu conexión a Internet.");
        }
    }

    public UserValidator getValidator() {
        return userValidator;
    }
}
