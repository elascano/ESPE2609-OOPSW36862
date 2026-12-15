/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.exam2.model;

import java.util.ArrayList;
import java.util.List;

public class A {

    private final List<A> composedChildren;

    public A() {
        this.composedChildren = new ArrayList<>();
    }

    public void addComposedChild() {
        composedChildren.add(new A());
    }

    public List<A> getComposedChildren() {
        return composedChildren;
    }

    @Override
    public String toString() {
        return "A{" + "composedChildren=" + composedChildren.size() + '}';
    }
}
