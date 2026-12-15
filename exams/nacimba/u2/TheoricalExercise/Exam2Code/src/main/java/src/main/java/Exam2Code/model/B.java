/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.main.java.Exam2Code.model;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Mateo Nacimba
 */


public class B extends A {
    private List<H> interfaces = new ArrayList<>();

    public B(int id, String name) {
        super(id, name);
    }

    public void addH(H h) {
        if (h != null && !interfaces.contains(h)) {
            interfaces.add(h);
        }
    }

    public List<H> getInterfaces() {
        return interfaces;
    }

    @Override
    public void showInfo() {
        System.out.println("B: " + id + " - " + name);
        System.out.println("Associated H objects: " + interfaces.size());
    }
}

