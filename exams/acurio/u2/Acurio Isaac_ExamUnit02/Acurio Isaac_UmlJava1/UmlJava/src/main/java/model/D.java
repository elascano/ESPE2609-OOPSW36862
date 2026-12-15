package model;

import java.util.ArrayList;
/**
 *
 * @author Isaac Acurio, Logical Lords, @ESPE
 */


public class D extends A {
    private E element;
    private ArrayList<F> parts = new ArrayList<>();

    public D(String name) {
        super(name);
    }

    public void setElement(E element) {
        this.element = element;
    }

    public F addPart(String name) {
        F part = new F(name);
        parts.add(part);
        return part;
    }

    @Override
    public String toString() {
        return "D: " + getName() + ", " + element + ", parts: " + parts;
    }
}
