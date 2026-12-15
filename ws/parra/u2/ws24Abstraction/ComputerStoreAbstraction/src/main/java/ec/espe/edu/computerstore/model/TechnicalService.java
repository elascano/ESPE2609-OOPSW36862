/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class TechnicalService extends Product {
    private int hours;

    public TechnicalService(int hours, int id, String name, float price) {
        super(id, name, price);
        this.hours = hours;
    }

    @Override
    public int getWarrantyMonths() {
        return 1;
    }

    @Override
    public float computeTax() {
        return 0;
    }

    @Override
    public float computeTotalPrice() {
        return getPrice() * hours;
    }

    @Override
    public String toString() {
        return "TechnicalService{" + super.toString() + " hours=" + hours + '}';
    }

    public int getHours() { return hours; }
    public void setHours(int hours) { this.hours = hours; }
}
