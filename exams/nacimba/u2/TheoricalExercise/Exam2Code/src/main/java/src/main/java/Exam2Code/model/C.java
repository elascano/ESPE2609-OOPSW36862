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



public class C extends A {
    private List<E> elements = new ArrayList<>();

    public C(int id, String name) {
        super(id, name);
    }

    public void addE(E e) {
        if (e != null && elements.size() < 5) {
            elements.add(e);
        }
    }

    public List<E> getElements() {
        return elements;
    }

    @Override
    public void showInfo() {
        System.out.println("C: " + id + " - " + name);
        System.out.println("E objects: " + elements.size());
    }
}
