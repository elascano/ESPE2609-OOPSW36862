/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.umltocode.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ostin Torres, CodeLex, @ESPE
 */
public class B extends A {
    private List<H> r;

    public B(String id, H initialH) {
        super(id);
        this.r = new ArrayList<>();
        if (initialH != null) {
            this.r.add(initialH);
        }
    }

    public void addH(H hItem) {
        if (hItem != null) {
            this.r.add(hItem);
        }
    }

    public List<H> getR() {
        return r;
    }

    public void setR(List<H> r) {
        if (r != null && !r.isEmpty()) {
            this.r = r;
        }
    }

    @Override
    public String describeBehavior() {
        return "B specializes A and associates with " + r.size() + " H instance(s) via role 'r'.";
    }

    @Override
    public String toString() {
        return "B{" + super.toString() + ", rSize=" + r.size() + "}";
    }
}
