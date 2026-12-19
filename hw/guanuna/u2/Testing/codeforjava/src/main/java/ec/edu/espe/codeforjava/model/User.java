package ec.edu.espe.codeforjava.model;

import java.time.Instant;

/**
 * Entidad de dominio que representa a un usuario del sistema.
 *
 * <p>La contraseña se maneja siempre como un hash PBKDF2; el texto plano
 * solo existe mientras el usuario escribe sus credenciales en el login.</p>
 */
public class User {

    private final String username;
    private final String passwordHash;
    private final UserRole role;
    private final boolean active;
    private final Instant createdAt;

    public User(String username, String passwordHash, UserRole role, boolean active, Instant createdAt) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.active = active;
        this.createdAt = createdAt;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public UserRole getRole() {
        return role;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "User{username='" + username + "', role=" + role + ", active=" + active + '}';
    }
}
