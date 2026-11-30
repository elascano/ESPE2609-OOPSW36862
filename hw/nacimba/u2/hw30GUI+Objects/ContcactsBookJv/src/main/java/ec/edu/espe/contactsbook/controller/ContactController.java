package ec.edu.espe.contactsbook.controller;

import ec.edu.espe.contactsbook.model.Contact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Keeps the contacts in memory and shares them between the windows.
 *
 * @author Nacimba Mateo, Group5, @ESPE
 */
public class ContactController {

    private final List<Contact> contacts = new ArrayList<>();

    public boolean existsId(int id) {
        return contacts.stream().anyMatch(c -> c.getId() == id);
    }

    public void add(Contact contact) {
        if (existsId(contact.getId())) {
            throw new IllegalArgumentException("A contact with id " + contact.getId() + " already exists.");
        }
        contacts.add(contact);
    }

    public boolean removeById(int id) {
        return contacts.removeIf(c -> c.getId() == id);
    }

    public List<Contact> getAll() {
        return Collections.unmodifiableList(contacts);
    }

    public int count() {
        return contacts.size();
    }
}
