package ec.edu.espe.exam2.model;


/**
 *
 * @author Enrique Ayala, Logical Lords, @ESPE
 */

public class E {
    private String description;

    public E(String description) {
        setDescription(description);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Nothing in description");
        }
        this.description = description;
    }

    @Override
    public String toString() {
        return "E{description='" + description + "'}";
    }
}
