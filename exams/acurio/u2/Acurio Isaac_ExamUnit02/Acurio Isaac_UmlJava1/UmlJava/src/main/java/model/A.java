package model;

import java.util.ArrayList;
/**
 *
 * @author Isaac Acurio, Logical Lords, @ESPE
 */


public class A {
    private String name;
    private ArrayList<A> children = new ArrayList<>();

    public A(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addChild(A child) {
        children.add(child);
    }

    public int getChildrenCount() {
        return children.size();
    }

    @Override
    public String toString() {
        return "A: " + name;
    }
}
