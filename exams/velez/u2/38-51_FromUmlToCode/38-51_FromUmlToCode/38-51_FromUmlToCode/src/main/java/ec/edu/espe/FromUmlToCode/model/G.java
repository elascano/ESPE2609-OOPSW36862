package ec.edu.espe.FromUmlToCode.model;

public class G implements H {
    private int id;

    public G(int id) {
        this.id = id;
    }

    public void useJ(J j) {
        System.out.println("G(" + id + ") uses " + j);
    }

    @Override
    public void execute() {
        System.out.println("G(" + id + ") executing");
    }

    @Override
    public String toString() {
        return "G{id=" + id + "}";
    }
}
