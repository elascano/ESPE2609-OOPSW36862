/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.Exam2.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Leslye Cuichan
 */
public class C extends A {
    private List<E> eList; 

    public C(String id) {
        super(id);
        this.eList = new ArrayList<>();
    }

    public boolean addE(E eObject) {
        if (eList.size() < 3 && eObject != null) {
            eList.add(eObject);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Class C (Inherits from A) [id=" + getId() + ", Aggregations with E=" + eList.size() + "/3]";
    }
}