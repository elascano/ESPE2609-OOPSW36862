package ec.edu.espe.FromUmlToCode.model;

import java.util.List;

public class C extends A {
    private List<E> eList;

    public C(int id, List<E> eList) {
        super(id);
        this.eList = eList;
    }

    @Override
    public String toString() {
        return "C{id=" + getId() + ", eList=" + eList + "}";
    }
}
