/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.main.java.Exam2Code.model;

/**
 *
 * @author Mateo Nacimba
 */

public class F {
    private int id;
    private String description;
    private D owner;

    public F(int id, String description) {
        this.id = id;
        this.description = description;
    }

    public void setOwner(D owner) {
        if (this.owner == null) {
            this.owner = owner;
        }
    }

    public void showInfo() {
        System.out.println("F: " + id + " - " + description);
        System.out.println("Owner: " +
            (owner != null ? owner.getName() : "None"));
    }
}

