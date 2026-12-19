package ec.edu.espe.codeforjava.model;

import org.bson.Document;

import java.time.Instant;
import java.util.Date;

/**
 * Convierte entre la entidad {@link User} y un documento BSON.
 */
public final class UserDocumentMapper {

    private UserDocumentMapper() {
    }

    public static Document toDocument(User user) {
        return new Document("username", user.getUsername())
                .append("passwordHash", user.getPasswordHash())
                .append("role", user.getRole().name())
                .append("active", user.isActive())
                .append("createdAt", Date.from(user.getCreatedAt()));
    }

    public static User fromDocument(Document document) {
        if (document == null) {
            return null;
        }

        String username = document.getString("username");
        String passwordHash = document.getString("passwordHash");
        UserRole role = UserRole.valueOf(document.getString("role"));
        boolean active = !Boolean.FALSE.equals(document.getBoolean("active"));
        Date createdAt = document.getDate("createdAt");

        return new User(username, passwordHash, role, active,
                createdAt == null ? Instant.now() : createdAt.toInstant());
    }
}
