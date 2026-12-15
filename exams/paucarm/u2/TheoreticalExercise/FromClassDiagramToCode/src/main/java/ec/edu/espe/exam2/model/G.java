package ec.edu.espe.exam2.model;


public class G implements H {
    private String name;

    public G(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The name cannot be empty.");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String getInterfaceDescription() {
        return "G -> " + name;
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
