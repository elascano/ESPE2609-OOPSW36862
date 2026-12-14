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
public class B extends A {
    private List<H> r; 

    public B(String id) {
        super(id);
        this.r = new ArrayList<>();
    }

    public void addH(G hObject) {
        if (hObject != null) {
            this.r.add(hObject);
        }
    }

    @Override
    public String toString() {
        return "Class B (Inherits from A) [id=" + getId() + ", Associations 'r' with H=" + r.size() + "]";
    }
}