package ec.edu.espe.contactsbook.controller;

import ec.edu.espe.contactsbook.model.Contact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Keeps the contacts in memory while the application is open.
 *
 * @author Enrique Ayala, LogicalLords, @ESPE
 */
public class ContactController {

    private final List<Contact> contacts = new ArrayList<>();

    public boolean existsId(int id) {
        return contacts.stream().anyMatch(contact -> contact.getId() == id);
    }

    public void add(Contact contact) {
        contacts.add(contact);
    }

    public void remove(int index) {
        contacts.remove(index);
    }

    public List<Contact> getContacts() {
        return Collections.unmodifiableList(contacts);
    }
}
