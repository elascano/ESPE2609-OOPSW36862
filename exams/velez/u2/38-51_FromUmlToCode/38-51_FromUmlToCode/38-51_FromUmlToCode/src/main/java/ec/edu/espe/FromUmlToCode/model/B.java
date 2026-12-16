package ec.edu.espe.FromUmlToCode.model;

public class B extends A {
    private H h;

    public B(int id, H h) {
        super(id);
        this.h = h;
    }

    @Override
    public String toString() {
        return "B{id=" + getId() + ", h=" + h + "}";
    }
}
