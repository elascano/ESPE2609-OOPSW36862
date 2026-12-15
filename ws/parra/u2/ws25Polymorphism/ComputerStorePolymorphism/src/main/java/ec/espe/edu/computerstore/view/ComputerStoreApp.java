/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.view;

import ec.espe.edu.computerstore.model.Laptop;
import ec.espe.edu.computerstore.model.Monitor;
import ec.espe.edu.computerstore.model.Printer;
import ec.espe.edu.computerstore.model.Product;
import ec.espe.edu.computerstore.model.Seller;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class ComputerStoreApp {

    public static void main(String[] args) {
        System.out.println("Hello this is Carlos's Computer Store - Polymorphism");
        System.out.println("===========================================================");

        ArrayList<Product> products = new ArrayList<>();
        products.add(new Laptop(16, 1, "Aspire 5", 640.0F));
        products.add(new Monitor(27.0F, 2, "UltraGear 27GN", 320.0F));
        products.add(new Printer(true, 3, "EcoTank L3250", 210.0F));

        System.out.println("Overriding (dynamic polymorphism):");
        for (Product product : products) {
            System.out.println("product is a --> " + product.getClass().getSimpleName());
            product.showInStore();
        }
        System.out.println("-----------------------------------------------------------");

        System.out.println("Overloading (static polymorphism):");
        Seller seller = new Seller("Carlos");
        Product laptop = products.get(0);
        seller.sell(laptop);
        seller.sell(laptop, 3);
        seller.sell(laptop, 3, 10.0F);
        seller.sell(laptop, new Date());
    }
}
