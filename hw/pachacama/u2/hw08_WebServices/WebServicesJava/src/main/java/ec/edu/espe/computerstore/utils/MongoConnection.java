package ec.edu.espe.computerstore.utils;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import io.github.cdimascio.dotenv.Dotenv;
import org.bson.Document;

/**
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class MongoConnection {
    private static final String DATABASE_NAME = "oop";
    private static final String COLLECTION_NAME = "Customer";
    private static MongoClient client;

    public static MongoCollection<Document> getCustomerCollection() {
        if (client == null) {
            Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
            String uri = dotenv.get("MONGODB_URI");
            if (uri == null || uri.isBlank()) {
                throw new IllegalStateException("MONGODB_URI is missing. Create a .env file (see .env.example)");
            }
            client = MongoClients.create(uri);
            client.getDatabase(DATABASE_NAME).runCommand(new Document("ping", 1));
            System.out.println("System connected to MongoDB Database");
        }
        return client.getDatabase(DATABASE_NAME).getCollection(COLLECTION_NAME);
    }
}
