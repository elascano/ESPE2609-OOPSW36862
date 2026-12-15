/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.main.java.Exam2Code.model;

/**
 *
 * @author Mateo Nacimba
 */

public class J {
    private int id;
    private String name;

    public J(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void showInfo() {
        System.out.println("J: " + id + " - " + name);
    }
}

