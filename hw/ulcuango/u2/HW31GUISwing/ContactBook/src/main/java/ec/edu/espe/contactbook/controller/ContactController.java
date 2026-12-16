package ec.edu.espe.contactbook.controller;

import ec.edu.espe.contactbook.model.Contact;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Manages contact records in memory and persists them to CSV storage.
 *
 * @author Josselyn Ulcuango, CodeLex, @ESPE
 */
public class ContactController {

    private static final String CSV_HEADER =
            "ID,Full Name,E-mail,Cell Phone Number,Instagram,Facebook,Known,Type,Gender,Hobbies,Birth Date,Comments";

    private final List<Contact> contacts = new ArrayList<>();
    private final Path storagePath;

    public ContactController() {
        this(Paths.get("contacts.csv"));
    }

    public ContactController(Path storagePath) {
        this.storagePath = Objects.requireNonNull(storagePath, "storagePath must not be null");
    }

    public void save(Contact contact) throws IOException {
        Objects.requireNonNull(contact, "contact must not be null");
        boolean needsHeader = !Files.exists(storagePath) || Files.size(storagePath) == 0L;

        Path parent = storagePath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        StringBuilder content = new StringBuilder();
        if (needsHeader) {
            content.append(CSV_HEADER).append(System.lineSeparator());
        }
        content.append(contact.toCsvLine()).append(System.lineSeparator());

        Files.writeString(
                storagePath,
                content.toString(),
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);

        contacts.add(contact);
    }

    public boolean existsById(int id) {
        for (Contact contact : contacts) {
            if (contact.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public List<Contact> getContacts() {
        return Collections.unmodifiableList(new ArrayList<>(contacts));
    }

    public int count() {
        return contacts.size();
    }
}
