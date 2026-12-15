package ec.edu.espe.codeforjava.model;


import java.util.List;
import java.util.Optional;

/**
 * Contrato del repositorio de contactos.
 */
public interface ContactRepository {

    void save(Contact contact);

    boolean existsById(int id);

    Optional<Contact> findById(int id);

    List<Contact> findAll();
}
