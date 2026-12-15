package ec.edu.espe.diagram.model;

import java.util.ArrayList;
import java.util.List;

public class A {
    private String id;
    private List<A> subParts;

    public A(String id) {
        this.id = id;
        this.subParts = new ArrayList<>();
    }

    public void addSubPart(A part) {
        subParts.add(part);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<A> getSubParts() {
        return subParts;
    }

    @Override
    public String toString() {
        return "A{id=" + id + ", subParts=" + subParts.size() + "}";
    }
}
