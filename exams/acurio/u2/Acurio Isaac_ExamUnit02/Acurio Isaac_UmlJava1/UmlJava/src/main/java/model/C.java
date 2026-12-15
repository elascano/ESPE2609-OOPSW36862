package model;
/**
 *
 * @author Isaac Acurio, Logical Lords, @ESPE
 */

public class C extends A {
    private E element;

    public C(String name) {
        super(name);
    }

    public void setElement(E element) {
        this.element = element;
    }

    @Override
    public String toString() {
        return "C: " + getName() + ", " + element;
    }
}
