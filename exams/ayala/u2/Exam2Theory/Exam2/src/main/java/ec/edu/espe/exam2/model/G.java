package ec.edu.espe.exam2.model;

/**
 *
 * @author Enrique Ayala, Logical Lords, @ESPE
 */

public class G implements H {
    private String object;

    public G(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The name cannot be empty.");
        }
        this.object = name;
    }

    public String getObject() {
        return object;
    }

    @Override
    public String getInterfaceDescription() {
        return "G -> " + object;
    }

    public String useDependency(J dependency) {
        if (dependency == null) {
            throw new IllegalArgumentException("The J dependency cannot be null.");
        }
        return dependency.provideInformation();
    }

    @Override
    public String toString() {
        return getInterfaceDescription();
    }
}
