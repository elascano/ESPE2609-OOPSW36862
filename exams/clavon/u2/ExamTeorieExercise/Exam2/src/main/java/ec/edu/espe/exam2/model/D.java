/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.exam2.model;

import java.util.ArrayList;
import java.util.List;

public class D extends A {

    private final List<E> sharedElements;
    private final List<F> composedParts;

    public D() {
        super();
        this.sharedElements = new ArrayList<>();
        this.composedParts = new ArrayList<>();
    }

    public void addE(E e) {
        if (sharedElements.size() < 4) {
            sharedElements.add(e);
        }
    }

    public void addF() {
        composedParts.add(new F());
    }

    public List<E> getSharedElements() {
        return sharedElements;
    }

    public List<F> getComposedParts() {
        return composedParts;
    }

    @Override
    public String toString() {
        return "D{" + "sharedElements=" + sharedElements.size() + ", composedParts=" + composedParts.size() + '}';
    }
}
