/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.model;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class Seller {
    private String name;

    public Seller(String name) {
        this.name = name;
    }

    // Overloading: same method name, different parameters
    public void sell(Product product) {
        System.out.println(name + " sold " + product.getName() + " for $" + product.getPrice());
    }

    public void sell(Product product, int quantity) {
        System.out.println(name + " sold " + quantity + " x " + product.getName() + " for $" + (product.getPrice() * quantity));
    }

    public void sell(Product product, int quantity, float discountPercentage) {
        float total = product.getPrice() * quantity * (1 - discountPercentage / 100);
        System.out.println(name + " sold " + quantity + " x " + product.getName() + " with " + discountPercentage + "% discount for $" + total);
    }

    public void sell(Product product, Date date) {
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        System.out.println(name + " sold " + product.getName() + " on " + format.format(date));
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
