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
    private float batteryHours;

    public Laptop(int ramInGb, float batteryHours, int id, String name, String brand, float price) {
        super(id, name, brand, price);
        this.ramInGb = ramInGb;
        this.batteryHours = batteryHours;
    }

    public void openLid() {
        System.out.println("Opening the laptop " + getName());
    }

    @Override
    public void showSpecifications() {
        System.out.println("Laptop --> " + getName() + " with " + ramInGb + "GB RAM and " + batteryHours + " hours of battery");
    }

    @Override
    public String toString() {
        return "Laptop{" + super.toString() + " ramInGb=" + ramInGb + ", batteryHours=" + batteryHours + '}';
    }

    public int getRamInGb() { return ramInGb; }
    public void setRamInGb(int ramInGb) { this.ramInGb = ramInGb; }
    public float getBatteryHours() { return batteryHours; }
    public void setBatteryHours(float batteryHours) { this.batteryHours = batteryHours; }
}
