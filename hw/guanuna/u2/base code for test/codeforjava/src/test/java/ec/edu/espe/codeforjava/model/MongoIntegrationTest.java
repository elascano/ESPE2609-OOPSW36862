package ec.edu.espe.codeforjava.model;

import com.mongodb.client.MongoCollection;
import ec.edu.espe.codeforjava.utils.AppConfig;
import ec.edu.espe.codeforjava.controller.AppContext;
import ec.edu.espe.codeforjava.controller.ContactSaveResult;
import ec.edu.espe.codeforjava.controller.LoginResult;
import ec.edu.espe.codeforjava.utils.DateUtils;
import org.bson.Document;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static com.mongodb.client.model.Filters.eq;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Prueba de integración real contra MongoDB Atlas.
 *
 * <p>No se ejecuta por defecto para que el build no dependa de Internet.
 * Para ejecutarla:</p>
 *
 * <pre>
 * PowerShell: $env:RUN_MONGO_TESTS="true"; mvn test
 * Linux/macOS: RUN_MONGO_TESTS=true mvn test
 * </pre>
 */
@EnabledIfEnvironmentVariable(named = "RUN_MONGO_TESTS", matches = "true")
class MongoIntegrationTest {

    @Test
    void creaUsuariosConHashYGuardaUnContactoEnMongo() {
        AppConfig config = AppConfig.load();
        int testId = ThreadLocalRandom.current().nextInt(8_000_000, 9_000_000);

        try (MongoConnection cleanupConnection = new MongoConnection(
                config.getMongoUri(), config.getDatabaseName())) {
            cleanupConnection.getDatabase()
                    .getCollection(config.getContactsCollection())
                    .deleteOne(eq("id", testId));
        }

        try (AppContext context = AppContext.getInstance()) {
            context.initializeDatabase();

            LoginResult managerLogin = context.getLoginController()
                    .login("admin", "1234", "Manager");
            assertTrue(managerLogin.isSuccess(), managerLogin.getMessage());

            LoginResult wrongPassword = context.getLoginController()
                    .login("admin", "incorrecta", "Manager");
            assertFalse(wrongPassword.isSuccess());
            assertTrue(wrongPassword.isAuthenticationFailure());

            Contact contact = new Contact(testId, "Integracion MongoDB",
                    "integracion@example.com", "0987654321", "@integracion",
                    "integracion.mongo", true, "Friend", 'M',
                    new ArrayList<>(List.of("Reading")),
                    DateUtils.toDate(LocalDate.of(2004, 5, 15)), "Prueba automática");

            ContactSaveResult saved = context.getContactController().save(contact);
            assertTrue(saved.isSuccess(), saved.getMessage());

            ContactSaveResult duplicated = context.getContactController().save(contact);
            assertFalse(duplicated.isSuccess());
            assertTrue(duplicated.getValidation().hasError(ContactValidator.ID));
        }

        try (MongoConnection verificationConnection = new MongoConnection(
                config.getMongoUri(), config.getDatabaseName())) {
            MongoCollection<Document> contacts = verificationConnection.getDatabase()
                    .getCollection(config.getContactsCollection());
            Document storedContact = contacts.find(eq("id", testId)).first();
            assertNotNull(storedContact);
            assertEquals("Integracion MongoDB", storedContact.getString("fullName"));
            assertEquals("integracion@example.com", storedContact.getString("email"));

            Document storedUser = verificationConnection.getDatabase()
                    .getCollection(config.getUsersCollection())
                    .find(eq("username", "admin")).first();
            assertNotNull(storedUser);
            assertFalse("1234".equals(storedUser.getString("passwordHash")));
            assertTrue(storedUser.getString("passwordHash").startsWith("pbkdf2_sha256$"));

            contacts.deleteOne(eq("id", testId));
        }
    }
}
