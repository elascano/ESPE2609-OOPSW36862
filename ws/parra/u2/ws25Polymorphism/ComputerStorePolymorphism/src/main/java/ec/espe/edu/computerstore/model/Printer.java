/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class Printer extends Product {
    private boolean isColor;

    public Printer(boolean isColor, int id, String name, float price) {
        super(id, name, price);
        this.isColor = isColor;
    }

    @Override
    public void showInStore() {
        System.out.println("Showing the printer " + getName() + " printing a " + (isColor ? "color" : "black and white") + " page");
    }

    @Override
    public String toString() {
        return "Printer{" + super.toString() + " isColor=" + isColor + '}';
    }

    public boolean isIsColor() { return isColor; }
    public void setIsColor(boolean isColor) { this.isColor = isColor; }
}
