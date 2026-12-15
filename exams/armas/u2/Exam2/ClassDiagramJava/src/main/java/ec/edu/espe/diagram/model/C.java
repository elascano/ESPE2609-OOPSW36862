package ec.edu.espe.diagram.model;

import java.util.ArrayList;
import java.util.List;

public class C extends A {
    private List<E> eList;

    public C(String id) {
        super(id);
        this.eList = new ArrayList<>();
    }

    public void addE(E e) {
        if (eList.size() < 3) {
            eList.add(e);
        }
    }

    public List<E> getEList() {
        return eList;
    }

    @Override
    public String toString() {
        return "C{id=" + getId() + ", eList=" + eList + "}";
    }
}
