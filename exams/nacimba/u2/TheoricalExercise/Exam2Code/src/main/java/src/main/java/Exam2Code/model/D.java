/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.main.java.Exam2Code.model;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * Mateo Nacimba
 */



public class D extends A {
    private List<E> elements = new ArrayList<>();
    private List<F> components = new ArrayList<>();

    public D(int id, String name) {
        super(id, name);
    }

    public void addE(E e) {
        if (e != null && elements.size() < 5) {
            elements.add(e);
        }
    }

    public void addF(F f) {
        if (f != null && components.size() < 100) {
            f.setOwner(this);
            components.add(f);
        }
    }

    public List<E> getElements() {
        return elements;
    }

    public List<F> getComponents() {
        return components;
    }

    @Override
    public void showInfo() {
        System.out.println("D: " + id + " - " + name);
        System.out.println("E objects: " + elements.size());
        System.out.println("F objects: " + components.size());
    }
}
