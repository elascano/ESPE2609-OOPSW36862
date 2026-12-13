/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class Monitor extends Product {
    private float inches;

    public Monitor(float inches, int id, String name, float price) {
        super(id, name, price);
        this.inches = inches;
    }

    @Override
    public void showInStore() {
        System.out.println("Showing the " + inches + "\" monitor " + getName() + " playing a demo video");
    }

    @Override
    public String toString() {
        return "Monitor{" + super.toString() + " inches=" + inches + '}';
    }

    public float getInches() { return inches; }
    public void setInches(float inches) { this.inches = inches; }
}
