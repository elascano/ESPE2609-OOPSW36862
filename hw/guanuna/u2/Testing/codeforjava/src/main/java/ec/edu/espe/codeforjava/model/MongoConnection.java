package ec.edu.espe.codeforjava.model;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

import java.util.concurrent.TimeUnit;

/**
 * Encapsula el cliente de MongoDB y la base de datos de la aplicación.
 *
 * <p>La conexión real es perezosa: el driver se conecta en la primera
 * operación. El método {@link #close()} libera los recursos del cliente.</p>
 */
public final class MongoConnection implements AutoCloseable {

    private final MongoClient client;
    private final MongoDatabase database;

    public MongoConnection(String connectionString, String databaseName) {
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new ConnectionString(connectionString))
                .applyToClusterSettings(builder -> builder.serverSelectionTimeout(10, TimeUnit.SECONDS))
                .build();

        this.client = MongoClients.create(settings);
        this.database = client.getDatabase(databaseName);
    }

    public MongoDatabase getDatabase() {
        return database;
    }

    @Override
    public void close() {
        client.close();
    }
}
