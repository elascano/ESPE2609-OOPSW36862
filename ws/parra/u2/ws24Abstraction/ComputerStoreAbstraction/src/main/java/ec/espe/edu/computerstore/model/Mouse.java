/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class Mouse extends Product implements Chargeable {
    private boolean isWireless;

    public Mouse(boolean isWireless, int id, String name, float price) {
        super(id, name, price);
        this.isWireless = isWireless;
    }

    @Override
    public int getWarrantyMonths() {
        return 6;
    }

    @Override
    public float computeTax() {
        return getPrice() * 0.15F;
    }

    @Override
    public void charge(int minutes) {
        if (isWireless) {
            System.out.println("Charging the wireless mouse " + getName() + " for " + minutes + " minutes");
        } else {
            System.out.println("The mouse " + getName() + " has a cable, it does not need charging");
        }
    }

    @Override
    public String toString() {
        return "Mouse{" + super.toString() + " isWireless=" + isWireless + '}';
    }

    public boolean isIsWireless() { return isWireless; }
    public void setIsWireless(boolean isWireless) { this.isWireless = isWireless; }
}
