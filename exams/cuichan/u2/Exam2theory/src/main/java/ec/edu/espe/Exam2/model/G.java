/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.Exam2.model;

import ec.edu.espe.Exam2.model.H;
import ec.edu.espe.Exam2.model.J;

/**
 *
 * @author Leslye Cuichan
 */
public class G implements H {
    private String nameG;

    public G(String nameG) {
        this.nameG = nameG;
    }

    @Override
    public void showRole() {
        System.out.println("-> Executing showRole() in Class G: " + nameG + " implementing Interface H.");
    }

    public void performActionWithJ(J jObject) {
        System.out.println("-> Class G temporarily using J: " + jObject.toString());
    }

    @Override
    public String toString() {
        return "Class G [nameG=" + nameG + " - Implements H]";
    }
}