/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class Laptop extends Product {
    private int ramInGb;

    public Laptop(int ramInGb, int id, String name, float price) {
        super(id, name, price);
        this.ramInGb = ramInGb;
    }

    @Override
    public void showInStore() {
        System.out.println("Showing the laptop " + getName() + " opened on the table");
    }

    @Override
    public String toString() {
        return "Laptop{" + super.toString() + " ramInGb=" + ramInGb + '}';
    }

    public int getRamInGb() { return ramInGb; }
    public void setRamInGb(int ramInGb) { this.ramInGb = ramInGb; }
}
