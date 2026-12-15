package model;
/**
 *
 * @author Isaac Acurio, Logical Lords, @ESPE
 */

public class B extends A {
    private H helper;

    public B(String name) {
        super(name);
    }

    public void setHelper(H helper) {
        this.helper = helper;
    }

    public void useHelper() {
        helper.showInfo();
    }

    @Override
    public String toString() {
        return "B: " + getName();
    }
}
