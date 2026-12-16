package ec.edu.espe.exam2.model;

/**
 *
 * @author Enrique Ayala, Logical Lords, @ESPE
 */

public class F {
    private String description;
    private D owner;

    public F(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("The description cannot be empty.");
        }
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public D getOwner() {
        return owner;
    }

    void setOwner(D owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "F{description='" + description + "'}";
    }
}
