package ec.edu.espe.contactbook.controller;

import ec.edu.espe.contactbook.model.Contact;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Validates user input and manages stored contacts in memory.
 *
 * @author Josselyn Ulcuango, CodeLex, @ESPE
 */
public class ContactController {

    private final List<Contact> contacts = new ArrayList<>();

    /**
     * Validates the provided form fields, creates a {@link Contact}, stores it,
     * and returns the created instance.
     *
     * @param idText raw ID text from the form
     * @param fullName full name text
     * @param email email address text
     * @param cellPhoneNumber cell phone number text
     * @param instagram Instagram handle text
     * @param facebook Facebook name text
     * @param known whether the person is known
     * @param type contact relationship type
     * @param gender contact gender
     * @param hobbies selected hobbies
     * @param birthDateText raw birth date text in YYYY-MM-DD format (optional)
     * @param comments comments text
     * @return the newly created and saved Contact
     * @throws IllegalArgumentException if validation fails
     */
    public Contact createAndSave(String idText, String fullName, String email,
            String cellPhoneNumber, String instagram, String facebook,
            boolean known, String type, String gender, List<String> hobbies,
            String birthDateText, String comments) {
        String trimmedId = trimOrEmpty(idText);
        if (trimmedId.isEmpty()) {
            throw new IllegalArgumentException("Please enter a valid numeric ID.");
        }

        int parsedId;
        try {
            parsedId = Integer.parseInt(trimmedId);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Please enter a valid numeric ID.", ex);
        }

        String trimmedName = trimOrEmpty(fullName);
        if (trimmedName.isEmpty()) {
            throw new IllegalArgumentException("Please enter the Full Name.");
        }

        String trimmedBirthDate = trimOrEmpty(birthDateText);
        LocalDate birthDate = null;
        if (!trimmedBirthDate.isEmpty()) {
            try {
                birthDate = LocalDate.parse(trimmedBirthDate);
            } catch (DateTimeParseException ex) {
                throw new IllegalArgumentException(
                        "Birth Date must be in YYYY-MM-DD format (e.g., 2005-11-06).", ex);
            }
        }

        Contact contact = new Contact(
                parsedId,
                trimmedName,
                trimOrEmpty(email),
                trimOrEmpty(cellPhoneNumber),
                trimOrEmpty(instagram),
                trimOrEmpty(facebook),
                known,
                trimOrEmpty(type),
                trimOrEmpty(gender),
                hobbies,
                birthDate,
                trimOrEmpty(comments)
        );
        contacts.add(contact);
        return contact;
    }

    /**
     * Returns an unmodifiable view of all saved contacts.
     *
     * @return list of saved contacts
     */
    public List<Contact> getContacts() {
        return Collections.unmodifiableList(contacts);
    }

    private static String trimOrEmpty(String value) {
        return value == null ? "" : value.trim();
    }
}
