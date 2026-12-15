package ec.edu.espe.exam2.model;

/**
 *
 * @author Enrique Ayala, Logical Lords, @ESPE
 */


public class J {
    private String information;

    public J(String information) {
        if (information == null || information.isBlank()) {
            throw new IllegalArgumentException("The information cannot be empty.");
        }
        this.information = information;
    }

    public String provideInformation() {
        return "J dependency -> " + information;
    }

    @Override
    public String toString() {
        return "J{information='" + information + "'}";
    }
}
