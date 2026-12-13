/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class GamingLaptop extends Laptop {
    private String graphicsCard;

    public GamingLaptop(String graphicsCard, int ramInGb, float batteryHours, int id, String name, String brand, float price) {
        super(ramInGb, batteryHours, id, name, brand, price);
        this.graphicsCard = graphicsCard;
    }

    public void playGame(String game) {
        System.out.println("Playing " + game + " using the " + graphicsCard);
    }

    @Override
    public String toString() {
        return "GamingLaptop{" + super.toString() + " graphicsCard=" + graphicsCard + '}';
    }

    public String getGraphicsCard() { return graphicsCard; }
    public void setGraphicsCard(String graphicsCard) { this.graphicsCard = graphicsCard; }
}
