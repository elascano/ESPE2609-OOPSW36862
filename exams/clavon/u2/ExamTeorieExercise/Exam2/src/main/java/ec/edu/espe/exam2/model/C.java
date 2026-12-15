/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.exam2.model;

import java.util.ArrayList;
import java.util.List;

public class C extends A {

    private final List<E> aggregatedElements;

    public C() {
        super();
        this.aggregatedElements = new ArrayList<>();
    }

    public void addE(E e) {
        if (aggregatedElements.size() < 3) {
            aggregatedElements.add(e);
        }
    }

    public List<E> getAggregatedElements() {
        return aggregatedElements;
    }

    @Override
    public String toString() {
        return "C{" + "aggregatedElements=" + aggregatedElements.size() + '}';
    }
}
