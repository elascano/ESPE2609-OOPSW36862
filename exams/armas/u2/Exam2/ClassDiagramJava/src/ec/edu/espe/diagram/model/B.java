package ec.edu.espe.diagram.model;

import java.util.ArrayList;
import java.util.List;

public class B extends A {
    private List<H> r;

    public B(String id) {
        super(id);
        this.r = new ArrayList<>();
    }

    public void addH(H item) {
        r.add(item);
    }

    public List<H> getR() {
        return r;
    }

    @Override
    public String toString() {
        return "B{id=" + getId() + ", hCount=" + r.size() + "}";
    }
}
