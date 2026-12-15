package ec.edu.espe.codeforjava.model;


import java.util.Optional;

/**
 * Contrato del repositorio de usuarios.
 *
 * <p>El controlador depende de esta interfaz, no de MongoDB. Eso permite
 * cambiar la persistencia o crear pruebas con otra implementación.</p>
 */
public interface UserRepository {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    void save(User user);

    long count();
}
