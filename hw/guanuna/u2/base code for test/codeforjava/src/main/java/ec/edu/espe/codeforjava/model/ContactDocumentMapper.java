package ec.edu.espe.codeforjava.model;

import org.bson.Document;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Convierte entre la entidad {@link Contact} y un documento BSON.
 */
public final class ContactDocumentMapper {

    private ContactDocumentMapper() {
    }

    public static Document toDocument(Contact contact) {
        Document document = new Document();
        document.put("id", contact.getId());
        document.put("fullName", contact.getFullName());
        document.put("email", contact.getEmail());
        document.put("cellPhoneNumber", contact.getCellPhoneNumber());
        document.put("instagram", contact.getInstagram());
        document.put("facebook", contact.getFacebook());
        document.put("isKnow", contact.isIsKnow());
        document.put("type", contact.getType());
        document.put("gender", String.valueOf(contact.getGender()));
        document.put("hobbies", contact.getHobbies() == null
                ? new ArrayList<>()
                : new ArrayList<>(contact.getHobbies()));
        document.put("birthDate", contact.getBirthDate());
        document.put("comments", contact.getComments());
        return document;
    }

    public static Contact fromDocument(Document document) {
        if (document == null) {
            return null;
        }

        Integer id = document.getInteger("id", 0);
        List<String> storedHobbies = document.getList("hobbies", String.class);
        ArrayList<String> hobbies = storedHobbies == null
                ? new ArrayList<>()
                : new ArrayList<>(storedHobbies);

        String storedGender = document.getString("gender");
        char gender = storedGender == null || storedGender.isEmpty()
                ? ' '
                : storedGender.charAt(0);

        Date birthDate = document.getDate("birthDate");

        return new Contact(id, document.getString("fullName"), document.getString("email"),
                document.getString("cellPhoneNumber"), document.getString("instagram"),
                document.getString("facebook"), Boolean.TRUE.equals(document.getBoolean("isKnow")),
                document.getString("type"), gender, hobbies, birthDate,
                document.getString("comments"));
    }
}
