/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class Laptop extends Product implements Chargeable {
    private int batteryPercentage;

    public Laptop(int batteryPercentage, int id, String name, float price) {
        super(id, name, price);
        this.batteryPercentage = batteryPercentage;
    }

    @Override
    public int getWarrantyMonths() {
        return 24;
    }

    @Override
    public float computeTax() {
        return getPrice() * 0.15F;
    }

    @Override
    public void charge(int minutes) {
        batteryPercentage = Math.min(100, batteryPercentage + minutes);
        System.out.println("Charging the laptop " + getName() + " --> battery at " + batteryPercentage + "%");
    }

    @Override
    public String toString() {
        return "Laptop{" + super.toString() + " batteryPercentage=" + batteryPercentage + '}';
    }

    public int getBatteryPercentage() { return batteryPercentage; }
    public void setBatteryPercentage(int batteryPercentage) { this.batteryPercentage = batteryPercentage; }
}
