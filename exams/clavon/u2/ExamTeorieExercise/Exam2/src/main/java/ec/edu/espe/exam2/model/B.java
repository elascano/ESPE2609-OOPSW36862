/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.exam2.model;

import java.util.ArrayList;
import java.util.List;

public class B extends A {

    private final List<H> r;

    public B() {
        super();
        this.r = new ArrayList<>();
    }

    public void addH(H h) {
        r.add(h);
    }

    public List<H> getR() {
        return r;
    }

    @Override
    public String toString() {
        return "B{" + "r=" + r.size() + '}';
    }
}
