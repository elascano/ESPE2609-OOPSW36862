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


public class A {
    protected int id;
    protected String name;
    private List<A> children = new ArrayList<>();
    private A parent;

    public A(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addChild(A child) {
        if (child != null && child != this && child.parent == null) {
            child.parent = this;
            children.add(child);
        }
    }

    public List<A> getChildren() {
        return children;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void showInfo() {
        System.out.println("A: " + id + " - " + name);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [" + id + ", " + name + "]";
    }
}

