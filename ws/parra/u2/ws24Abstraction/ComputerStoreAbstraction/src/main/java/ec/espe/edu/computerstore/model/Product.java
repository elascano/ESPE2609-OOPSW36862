/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public abstract class Product {
    private int id;
    private String name;
    private float price;

    public Product(int id, String name, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    /**
     * Each product has its own months of warranty
     * @return the months of warranty
     */
    public abstract int getWarrantyMonths();

    /**
     * Each product computes its own tax
     * @return the tax value
     */
    public abstract float computeTax();

    public float computeTotalPrice() {
        return price + computeTax();
    }

    @Override
    public String toString() {
        return "id=" + id + ", name=" + name + ", price=" + price + ",";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }
}
