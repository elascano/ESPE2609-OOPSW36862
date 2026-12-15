/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.view;

import ec.espe.edu.computerstore.model.Chargeable;
import ec.espe.edu.computerstore.model.Laptop;
import ec.espe.edu.computerstore.model.Mouse;
import ec.espe.edu.computerstore.model.Product;
import ec.espe.edu.computerstore.model.TechnicalService;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class ComputerStoreApp {

    public static void main(String[] args) {
        System.out.println("Hello this is Carlos's Computer Store - Abstraction");
        System.out.println("===========================================================");

        // Product product = new Product(1, "x", 1); --> not allowed, Product is abstract
        Product laptop = new Laptop(40, 1, "ThinkPad E14", 820.0F);
        Product mouse = new Mouse(true, 2, "MX Master 3S", 99.0F);
        Product service = new TechnicalService(3, 3, "Formatting and cleaning", 15.0F);

        Product[] products = {laptop, mouse, service};
        for (Product product : products) {
            System.out.println(product);
            System.out.println("   warranty --> " + product.getWarrantyMonths() + " months");
            System.out.println("   tax --> " + product.computeTax());
            System.out.println("   total --> " + product.computeTotalPrice());
        }
        System.out.println("-----------------------------------------------------------");

        Chargeable chargeable = (Chargeable) laptop;
        chargeable.charge(30);
        ((Chargeable) mouse).charge(15);
    }
}
