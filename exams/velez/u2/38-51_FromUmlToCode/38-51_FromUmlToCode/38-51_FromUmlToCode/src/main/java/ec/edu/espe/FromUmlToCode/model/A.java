package ec.edu.espe.FromUmlToCode.model;

import java.util.ArrayList;
import java.util.List;

public class A {
    private int id;
    private List<A> parts = new ArrayList<>();

    public A(int id) {
        this.id = id;
    }

    public void addPart(A part) {
        parts.add(part);
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "A{id=" + id + ", parts=" + parts + "}";
    }
}
