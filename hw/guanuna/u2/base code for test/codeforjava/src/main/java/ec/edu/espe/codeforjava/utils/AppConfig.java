package ec.edu.espe.codeforjava.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuración de la aplicación cargada desde {@code application.properties}.
 *
 * <p>Las variables de entorno tienen prioridad sobre el archivo, lo que permite
 * cambiar la cadena de conexión sin recompilar.</p>
 */
public final class AppConfig {

    private static final String CONFIG_FILE = "/application.properties";

    private final String mongoUri;
    private final String databaseName;
    private final String usersCollection;
    private final String contactsCollection;
    private final boolean seedEnabled;
    private final String seedManagerUsername;
    private final String seedManagerPassword;
    private final String seedFriendUsername;
    private final String seedFriendPassword;

    private AppConfig(Properties properties) {
        this.mongoUri = value(properties, "MONGODB_URI", "mongodb.uri");
        this.databaseName = value(properties, "MONGODB_DB", "mongodb.database");
        this.usersCollection = value(properties, "MONGODB_USERS_COLLECTION", "mongodb.collection.users");
        this.contactsCollection = value(properties, "MONGODB_CONTACTS_COLLECTION", "mongodb.collection.contacts");
        this.seedEnabled = Boolean.parseBoolean(value(properties, "APP_SEED_ENABLED", "app.seed.enabled"));
        this.seedManagerUsername = value(properties, "APP_SEED_MANAGER_USERNAME", "app.seed.manager.username");
        this.seedManagerPassword = value(properties, "APP_SEED_MANAGER_PASSWORD", "app.seed.manager.password");
        this.seedFriendUsername = value(properties, "APP_SEED_FRIEND_USERNAME", "app.seed.friend.username");
        this.seedFriendPassword = value(properties, "APP_SEED_FRIEND_PASSWORD", "app.seed.friend.password");
    }

    public static AppConfig load() {
        Properties properties = new Properties();
        try (InputStream input = AppConfig.class.getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new IllegalStateException("No se encontró " + CONFIG_FILE + " en el classpath.");
            }
            properties.load(input);
        } catch (IOException ex) {
            throw new IllegalStateException("No se pudo leer " + CONFIG_FILE, ex);
        }
        return new AppConfig(properties);
    }

    private static String value(Properties properties, String environmentName, String propertyName) {
        String environmentValue = System.getenv(environmentName);
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue.trim();
        }
        String propertyValue = properties.getProperty(propertyName);
        if (propertyValue == null || propertyValue.isBlank()) {
            throw new IllegalStateException("Falta la propiedad '" + propertyName + "'.");
        }
        return propertyValue.trim();
    }

    public String getMongoUri() {
        return mongoUri;
    }

    public String getDatabaseName() {
        return databaseName;
    }

    public String getUsersCollection() {
        return usersCollection;
    }

    public String getContactsCollection() {
        return contactsCollection;
    }

    public boolean isSeedEnabled() {
        return seedEnabled;
    }

    public String getSeedManagerUsername() {
        return seedManagerUsername;
    }

    public String getSeedManagerPassword() {
        return seedManagerPassword;
    }

    public String getSeedFriendUsername() {
        return seedFriendUsername;
    }

    public String getSeedFriendPassword() {
        return seedFriendPassword;
    }
}
