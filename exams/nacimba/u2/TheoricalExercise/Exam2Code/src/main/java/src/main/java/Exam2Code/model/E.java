/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.main.java.Exam2Code.model;

/**
 *
 * @author Mateo Nacimba
 */

public class E {
    private int id;
    private String description;

    public E(int id, String description) {
        this.id = id;
        this.description = description;
    }

    public void showInfo() {
        System.out.println("E: " + id + " - " + description);
    }

    @Override
    public String toString() {
        return "E [" + id + ", " + description + "]";
    }
}
