/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.view;

import ec.espe.edu.computerstore.model.DesktopComputer;
import ec.espe.edu.computerstore.model.GamingLaptop;
import ec.espe.edu.computerstore.model.Laptop;
import ec.espe.edu.computerstore.model.Product;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class ComputerStoreApp {

    public static void main(String[] args) {
        System.out.println("Hello this is Carlos's Computer Store - Inheritance");
        System.out.println("===========================================================");

        Laptop laptop = new Laptop(16, 8.5F, 1, "IdeaPad 5", "Lenovo", 750.0F);
        DesktopComputer desktop = new DesktopComputer("Mid Tower", true, 2, "OptiPlex 7010", "Dell", 890.0F);
        GamingLaptop gamingLaptop = new GamingLaptop("RTX 4060", 32, 5.0F, 3, "ROG Strix G16", "ASUS", 1599.99F);

        System.out.println("laptop --> " + laptop);
        System.out.println("desktop --> " + desktop);
        System.out.println("gamingLaptop --> " + gamingLaptop);
        System.out.println("-----------------------------------------------------------");

        laptop.openLid();
        desktop.turnOn();
        gamingLaptop.openLid();
        gamingLaptop.playGame("Minecraft");
        System.out.println("-----------------------------------------------------------");

        Product product = gamingLaptop;
        System.out.println("product is a --> " + product.getClass().getSimpleName());
        System.out.println("product is a Laptop? --> " + (product instanceof Laptop));
        System.out.println("product is a Product? --> " + (product instanceof Product));
        product.showSpecifications();
    }
}
