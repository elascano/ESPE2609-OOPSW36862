package ec.edu.espe.codeforjava.model;

import com.mongodb.MongoException;
import com.mongodb.MongoWriteException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.Locale;
import java.util.Optional;

import static com.mongodb.client.model.Filters.eq;

/**
 * Implementación de {@link UserRepository} sobre MongoDB.
 */
public class MongoUserRepository implements UserRepository {

    private final MongoCollection<Document> collection;

    public MongoUserRepository(MongoDatabase database, String collectionName) {
        this.collection = database.getCollection(collectionName);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        try {
            Document document = collection.find(eq("username", normalize(username))).first();
            return Optional.ofNullable(UserDocumentMapper.fromDocument(document));
        } catch (MongoException ex) {
            throw new DataAccessException("No se pudo consultar el usuario en MongoDB.", ex);
        }
    }

    @Override
    public boolean existsByUsername(String username) {
        try {
            return collection.countDocuments(eq("username", normalize(username))) > 0;
        } catch (MongoException ex) {
            throw new DataAccessException("No se pudo verificar el usuario en MongoDB.", ex);
        }
    }

    @Override
    public void save(User user) {
        try {
            collection.insertOne(UserDocumentMapper.toDocument(user));
        } catch (MongoWriteException ex) {
            throw new DataAccessException("No se pudo guardar el usuario. Puede que ya exista.", ex);
        } catch (MongoException ex) {
            throw new DataAccessException("No se pudo guardar el usuario en MongoDB.", ex);
        }
    }

    @Override
    public long count() {
        try {
            return collection.countDocuments();
        } catch (MongoException ex) {
            throw new DataAccessException("No se pudo contar los usuarios en MongoDB.", ex);
        }
    }

    private String normalize(String username) {
        return username == null ? "" : username.trim().toLowerCase(Locale.ROOT);
    }
}
