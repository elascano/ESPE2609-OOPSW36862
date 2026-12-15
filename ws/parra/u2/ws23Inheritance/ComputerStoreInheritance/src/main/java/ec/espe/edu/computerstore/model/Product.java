/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class Product {
    private int id;
    private String name;
    private String brand;
    private float price;

    public Product(int id, String name, String brand, float price) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
    }

    public void showSpecifications() {
        System.out.println("Product --> " + name + " of " + brand);
    }

    @Override
    public String toString() {
        return "id=" + id + ", name=" + name + ", brand=" + brand + ", price=" + price + ",";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }
}
