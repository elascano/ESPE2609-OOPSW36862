package ec.edu.espe.codeforjava.controller;

import com.mongodb.MongoException;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import ec.edu.espe.codeforjava.utils.AppConfig;
import ec.edu.espe.codeforjava.model.DataAccessException;
import ec.edu.espe.codeforjava.model.User;
import ec.edu.espe.codeforjava.model.UserRole;
import ec.edu.espe.codeforjava.model.MongoConnection;
import ec.edu.espe.codeforjava.model.UserRepository;
import ec.edu.espe.codeforjava.utils.PasswordEncryptor;

import java.time.Instant;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Prepara la base de datos la primera vez que se usa la aplicación:
 * crea los índices y los usuarios iniciales.
 *
 * <p>Las contraseñas iniciales se guardan con PBKDF2, nunca en texto plano.</p>
 */
public class DatabaseBootstrap {

    private static final Logger LOGGER = Logger.getLogger(DatabaseBootstrap.class.getName());

    private final MongoConnection connection;
    private final UserRepository userRepository;
    private final PasswordEncryptor passwordEncryptor;
    private final AppConfig config;

    private boolean ready;

    public DatabaseBootstrap(MongoConnection connection, UserRepository userRepository,
            PasswordEncryptor passwordEncryptor, AppConfig config) {
        this.connection = connection;
        this.userRepository = userRepository;
        this.passwordEncryptor = passwordEncryptor;
        this.config = config;
    }

    public synchronized void ensureReady() {
        if (ready) {
            return;
        }

        createIndexes();
        seedInitialUsers();
        ready = true;
    }

    private void createIndexes() {
        try {
            connection.getDatabase()
                    .getCollection(config.getUsersCollection())
                    .createIndex(Indexes.ascending("username"),
                            new IndexOptions().unique(true).name("ux_users_username"));

            connection.getDatabase()
                    .getCollection(config.getContactsCollection())
                    .createIndex(Indexes.ascending("id"),
                            new IndexOptions().unique(true).name("ux_contacts_id"));
        } catch (MongoException ex) {
            // Si ya existen datos duplicados el índice no se puede crear;
            // la aplicación sigue funcionando y se registra el problema.
            LOGGER.log(Level.WARNING, "No se pudieron crear todos los índices de MongoDB.", ex);
        }
    }

    private void seedInitialUsers() {
        if (!config.isSeedEnabled()) {
            return;
        }

        try {
            if (userRepository.count() > 0) {
                return;
            }

            seedUser(config.getSeedManagerUsername(), config.getSeedManagerPassword(), UserRole.MANAGER);
            seedUser(config.getSeedFriendUsername(), config.getSeedFriendPassword(), UserRole.FRIEND);
            LOGGER.info("Usuarios iniciales creados en MongoDB.");
        } catch (DataAccessException ex) {
            throw new DataAccessException("No se pudieron preparar los usuarios iniciales.", ex);
        }
    }

    private void seedUser(String username, String plainPassword, UserRole role) {
        String normalizedUsername = username.trim().toLowerCase(Locale.ROOT);
        if (userRepository.existsByUsername(normalizedUsername)) {
            return;
        }

        User user = new User(normalizedUsername, passwordEncryptor.encrypt(plainPassword),
                role, true, Instant.now());
        userRepository.save(user);
        LOGGER.info(() -> "Usuario inicial creado: " + normalizedUsername);
    }
}
