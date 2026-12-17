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
public class D extends A {
    private List<E> eList; 
    private List<F> fList; 

    public D(String id) {
        super(id);
        this.eList = new ArrayList<>();
        this.fList = new ArrayList<>();
    }

    public boolean addE(E eObject) {
        if (eList.size() < 5 && eObject != null) {
            eList.add(eObject);
            return true;
        }
        return false; 
    }

    public void createAndAddF(String codeF) {
        F newF = new F(codeF);
        this.fList.add(newF);
    }

    @Override
    public String toString() {
        return "Class D (Inherits from A) [id=" + getId() + 
               ", Aggregations with E=" + eList.size() + "/5" + 
               ", Compositions with F=" + fList.size() + "]";
    }
}