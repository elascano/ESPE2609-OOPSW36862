package ec.edu.espe.diagram.model;

public class J {
    private String message;

    public J(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "J{message=" + message + "}";
    }
}
