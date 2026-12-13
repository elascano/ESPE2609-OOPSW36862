/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstore.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class DesktopComputer extends Product {
    private String towerType;
    private boolean hasMonitor;

    public DesktopComputer(String towerType, boolean hasMonitor, int id, String name, String brand, float price) {
        super(id, name, brand, price);
        this.towerType = towerType;
        this.hasMonitor = hasMonitor;
    }

    public void turnOn() {
        System.out.println("Turning on the desktop computer " + getName());
    }

    @Override
    public String toString() {
        return "DesktopComputer{" + super.toString() + " towerType=" + towerType + ", hasMonitor=" + hasMonitor + '}';
    }

    public String getTowerType() { return towerType; }
    public void setTowerType(String towerType) { this.towerType = towerType; }
    public boolean isHasMonitor() { return hasMonitor; }
    public void setHasMonitor(boolean hasMonitor) { this.hasMonitor = hasMonitor; }
}
