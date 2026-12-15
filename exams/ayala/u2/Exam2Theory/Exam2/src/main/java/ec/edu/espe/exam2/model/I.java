package ec.edu.espe.exam2.model;

/**
 *
 * @author Enrique Ayala, Logical Lords, @ESPE
 */

public class I {
    private String information;

    public I(String information) {
        if (information == null || information.isBlank()) {
            throw new IllegalArgumentException("The information cannot be empty.");
        }
        this.information = information;
    }

    public String getInformation() {
        return information;
    }

    @Override
    public String toString() {
        return "I{information='" + information + "'}";
    }
}
