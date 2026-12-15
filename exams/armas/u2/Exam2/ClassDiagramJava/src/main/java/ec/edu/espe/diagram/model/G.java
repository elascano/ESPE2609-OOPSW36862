package ec.edu.espe.diagram.model;

public class G implements H {
    private String label;

    public G(String label) {
        this.label = label;
    }

    public void useJ(J j) {
        System.out.println("G is using " + j.toString());
    }

    @Override
    public void doAction() {
        System.out.println("G action executed: " + label);
    }

    @Override
    public String toString() {
        return "G{label=" + label + "}";
    }
}
