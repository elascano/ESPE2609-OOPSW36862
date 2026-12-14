package ec.edu.espe.codeforjava.model;

import com.mongodb.MongoException;
import com.mongodb.MongoWriteException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Sorts.ascending;

/**
 * Implementación de {@link ContactRepository} sobre MongoDB.
 */
public class MongoContactRepository implements ContactRepository {

    private static final int DUPLICATE_KEY_ERROR = 11000;

    private final MongoCollection<Document> collection;

    public MongoContactRepository(MongoDatabase database, String collectionName) {
        this.collection = database.getCollection(collectionName);
    }

    @Override
    public void save(Contact contact) {
        try {
            collection.insertOne(ContactDocumentMapper.toDocument(contact));
        } catch (MongoWriteException ex) {
            if (ex.getError().getCode() == DUPLICATE_KEY_ERROR) {
                throw new DuplicateContactException(
                        "Ya existe un contacto con el ID " + contact.getId() + ".", ex);
            }
            throw new DataAccessException("No se pudo guardar el contacto en MongoDB.", ex);
        } catch (MongoException ex) {
            throw new DataAccessException("No se pudo guardar el contacto en MongoDB.", ex);
        }
    }

    @Override
    public boolean existsById(int id) {
        try {
            return collection.countDocuments(eq("id", id)) > 0;
        } catch (MongoException ex) {
            throw new DataAccessException("No se pudo verificar el contacto en MongoDB.", ex);
        }
    }

    @Override
    public Optional<Contact> findById(int id) {
        try {
            Document document = collection.find(eq("id", id)).first();
            return Optional.ofNullable(ContactDocumentMapper.fromDocument(document));
        } catch (MongoException ex) {
            throw new DataAccessException("No se pudo consultar el contacto en MongoDB.", ex);
        }
    }

    @Override
    public List<Contact> findAll() {
        try {
            List<Contact> contacts = new ArrayList<>();
            for (Document document : collection.find().sort(ascending("id"))) {
                Contact contact = ContactDocumentMapper.fromDocument(document);
                if (contact != null) {
                    contacts.add(contact);
                }
            }
            return contacts;
        } catch (MongoException ex) {
            throw new DataAccessException("No se pudieron listar los contactos de MongoDB.", ex);
        }
    }
}
