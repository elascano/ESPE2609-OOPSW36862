package ec.edu.espe.codeforjava.model;

import java.util.Optional;

/**
 * Roles disponibles para iniciar sesión en la aplicación.
 */
public enum UserRole {

    MANAGER("Manager"),
    FRIEND("Friends");

    private final String displayName;

    UserRole(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Optional<UserRole> fromDisplayName(String displayName) {
        if (displayName == null) {
            return Optional.empty();
        }
        for (UserRole role : values()) {
            if (role.displayName.equalsIgnoreCase(displayName.trim())) {
                return Optional.of(role);
            }
        }
        return Optional.empty();
    }
}
