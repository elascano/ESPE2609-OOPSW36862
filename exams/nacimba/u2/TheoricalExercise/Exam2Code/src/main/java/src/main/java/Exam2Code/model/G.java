/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.main.java.Exam2Code.model;

/**
 *
 * @author Mateo Nacimba
 */

public class G implements H {
    private int id;
    private String name;

    public G(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public void performAction() {
        System.out.println("G is performing its action.");
    }

    public void useJ(J object) {
        if (object != null) {
            object.showInfo();
        }
    }

    public void showInfo() {
        System.out.println("G: " + id + " - " + name);
    }
}
