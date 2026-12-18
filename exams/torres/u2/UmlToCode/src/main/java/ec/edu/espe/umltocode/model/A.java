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
public abstract class A {
    private String id;
    private A parentA;
    private List<A> subParts;

    public A(String id) {
        this.id = id;
        this.subParts = new ArrayList<>();
    }

    public A(String id, A parentA) {
        this.id = id;
        this.parentA = parentA;
        this.subParts = new ArrayList<>();
    }

    public void addSubPart(A part) {
        if (part != null) {
            part.setParentA(this);
            this.subParts.add(part);
        }
    }

    public abstract String describeBehavior();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public A getParentA() {
        return parentA;
    }

    public void setParentA(A parentA) {
        this.parentA = parentA;
    }

    public List<A> getSubParts() {
        return subParts;
    }

    public void setSubParts(List<A> subParts) {
        this.subParts = subParts;
    }

    @Override
    public String toString() {
        String parentId = (parentA != null) ? parentA.getId() : "None";
        return getClass().getSimpleName() + "{id='" + id + "', parentA='" + parentId + "', subPartsCount=" + subParts.size() + "}";
    }
}
