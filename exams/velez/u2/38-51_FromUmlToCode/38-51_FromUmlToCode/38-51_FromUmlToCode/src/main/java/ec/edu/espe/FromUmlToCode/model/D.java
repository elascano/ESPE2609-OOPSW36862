package ec.edu.espe.FromUmlToCode.model;

import java.util.ArrayList;
import java.util.List;

public class D extends A {
    private List<E> eList;
    private List<F> fList = new ArrayList<>();

    public D(int id, List<E> eList) {
        super(id);
        this.eList = eList;
        this.fList.add(new F(1));
        this.fList.add(new F(2));
    }

    @Override
    public String toString() {
        return "D{id=" + getId() + ", eList=" + eList + ", fList=" + fList + "}";
    }
}
