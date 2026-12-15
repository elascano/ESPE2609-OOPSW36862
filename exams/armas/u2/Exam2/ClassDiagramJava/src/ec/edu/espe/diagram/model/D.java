package ec.edu.espe.diagram.model;

import java.util.ArrayList;
import java.util.List;

public class D extends A {
    private List<E> eList;
    private List<F> fList;

    public D(String id) {
        super(id);
        this.eList = new ArrayList<>();
        this.fList = new ArrayList<>();
        this.fList.add(new F(100));
    }

    public void addE(E e) {
        if (eList.size() < 4) {
            eList.add(e);
        }
    }

    public void createF(int code) {
        fList.add(new F(code));
    }

    public List<E> getEList() {
        return eList;
    }

    public List<F> getFList() {
        return fList;
    }

    @Override
    public String toString() {
        return "D{id=" + getId() + ", eList=" + eList + ", fList=" + fList + "}";
    }
}
