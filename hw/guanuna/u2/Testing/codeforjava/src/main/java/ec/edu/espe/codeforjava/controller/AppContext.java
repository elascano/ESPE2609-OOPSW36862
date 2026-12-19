package ec.edu.espe.codeforjava.controller;

import ec.edu.espe.codeforjava.model.ContactRepository;
import ec.edu.espe.codeforjava.model.MongoConnection;
import ec.edu.espe.codeforjava.model.MongoContactRepository;
import ec.edu.espe.codeforjava.model.MongoUserRepository;
import ec.edu.espe.codeforjava.model.UserRepository;
import ec.edu.espe.codeforjava.utils.PasswordEncryptor;
import ec.edu.espe.codeforjava.utils.Pbkdf2PasswordEncryptor;
import ec.edu.espe.codeforjava.model.ContactValidator;
import ec.edu.espe.codeforjava.model.UserValidator;
import ec.edu.espe.codeforjava.utils.AppConfig;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Composition root de la aplicación.
 *
 * <p>Aquí se crean una sola vez las implementaciones concretas y se inyectan
 * en los controladores. Las vistas piden los controladores a este contexto,
 * pero siguen dependiendo de las abstracciones de cada capa.</p>
 */
public final class AppContext implements AutoCloseable {

    private static AppContext instance;

    private final MongoConnection mongoConnection;
    private final DatabaseBootstrap databaseBootstrap;
    private final LoginController loginController;
    private final ContactController contactController;
    private final AtomicBoolean closed = new AtomicBoolean(false);

    private AppContext() {
        AppConfig config = AppConfig.load();

        mongoConnection = new MongoConnection(config.getMongoUri(), config.getDatabaseName());

        UserRepository userRepository = new MongoUserRepository(
                mongoConnection.getDatabase(), config.getUsersCollection());
        ContactRepository contactRepository = new MongoContactRepository(
                mongoConnection.getDatabase(), config.getContactsCollection());

        PasswordEncryptor passwordEncryptor = new Pbkdf2PasswordEncryptor();
        UserValidator userValidator = new UserValidator();
        ContactValidator contactValidator = new ContactValidator();

        databaseBootstrap = new DatabaseBootstrap(
                mongoConnection, userRepository, passwordEncryptor, config);

        loginController = new LoginController(
                userRepository, passwordEncryptor, userValidator, databaseBootstrap);
        contactController = new ContactController(
                contactRepository, contactValidator, databaseBootstrap);

        Runtime.getRuntime().addShutdownHook(new Thread(this::close, "codeforjava-mongo-shutdown"));
    }

    public static synchronized AppContext getInstance() {
        if (instance == null) {
            instance = new AppContext();
        }
        return instance;
    }

    public LoginController getLoginController() {
        return loginController;
    }

    public ContactController getContactController() {
        return contactController;
    }

    /**
     * Crea los índices y los usuarios iniciales si todavía no existen.
     * Se usa también desde la clase {@code DatabaseSetup} para preparar
     * MongoDB sin abrir la interfaz gráfica.
     */
    public void initializeDatabase() {
        databaseBootstrap.ensureReady();
    }

    @Override
    public void close() {
        if (closed.compareAndSet(false, true)) {
            mongoConnection.close();
            synchronized (AppContext.class) {
                if (instance == this) {
                    instance = null;
                }
            }
        }
    }
}
