package ec.edu.espe.codeforjava.model;

import ec.edu.espe.codeforjava.utils.DateUtils;
import org.bson.Document;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DocumentMapperTest {

    @Test
    void conservaTodosLosDatosDelContacto() {
        Contact original = new Contact(7, "Cristopher Guañuna", "cristopher@example.com",
                "0987654321", "@cris", "cristopher.guanuna", true, "Friend", 'M',
                new ArrayList<>(List.of("Reading")),
                DateUtils.toDate(LocalDate.of(2004, 5, 15)), "Comentario");

        Contact restored = ContactDocumentMapper.fromDocument(ContactDocumentMapper.toDocument(original));

        assertEquals(original.getId(), restored.getId());
        assertEquals(original.getFullName(), restored.getFullName());
        assertEquals(original.getEmail(), restored.getEmail());
        assertEquals(original.getCellPhoneNumber(), restored.getCellPhoneNumber());
        assertEquals(original.getInstagram(), restored.getInstagram());
        assertEquals(original.getFacebook(), restored.getFacebook());
        assertEquals(original.isIsKnow(), restored.isIsKnow());
        assertEquals(original.getType(), restored.getType());
        assertEquals(original.getGender(), restored.getGender());
        assertEquals(original.getHobbies(), restored.getHobbies());
        assertEquals(DateUtils.format(original.getBirthDate()), DateUtils.format(restored.getBirthDate()));
        assertEquals(original.getComments(), restored.getComments());
    }

    @Test
    void conservaElHashYElRolDelUsuario() {
        Instant createdAt = Instant.parse("2026-01-01T12:00:00Z");
        User original = new User("admin", "pbkdf2_sha256$1$abc$def",
                UserRole.MANAGER, true, createdAt);

        Document document = UserDocumentMapper.toDocument(original);
        User restored = UserDocumentMapper.fromDocument(document);

        assertEquals(original.getUsername(), restored.getUsername());
        assertEquals(original.getPasswordHash(), restored.getPasswordHash());
        assertEquals(original.getRole(), restored.getRole());
        assertTrue(restored.isActive());
        assertEquals(createdAt, restored.getCreatedAt());
    }
}
