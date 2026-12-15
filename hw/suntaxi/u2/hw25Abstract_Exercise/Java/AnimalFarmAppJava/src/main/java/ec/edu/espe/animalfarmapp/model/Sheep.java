package ec.edu.espe.animalfarmapp.model;

import java.util.Date;

/**
 *
 * @author Renata Olalla, Binary Bosses, @ESPE
 */
public class Sheep extends FarmAnimal implements Graze, Feed {

    private boolean isSheared;
    private Date lastSheering;

    public Sheep(boolean isSheared, Date lastSheering, int id, String breed, Date bornOnDate, boolean isMeat) {
        super(id, breed, bornOnDate, isMeat);
        this.isSheared = isSheared;
        this.lastSheering = lastSheering;
    }

    public void shearSheep() {
        isSheared = true;
        lastSheering = new Date();
        System.out.println("Sheep is sheared");
    }

    // ---------- interface Graze ----------
    @Override
    public void graze(String location) {
        System.out.println("sheep " + getId() + " is grazing in " + location);
    }

    // ---------- interface Feed ----------
    @Override
    public void feed(String food, float kilograms) {
        System.out.println("sheep " + getId() + " is eating " + kilograms + " kg of " + food);
    }

    // ---------- new methods ----------
    public boolean isReadyToShear() {
        return !isSheared;
    }

    public void growWool() {
        isSheared = false;
        System.out.println("sheep " + getId() + " has grown its wool again");
    }

    @Override
    public String toString() {
        return "Sheep{" + super.toString() + "isSheared=" + isSheared + ", lastSheering=" + lastSheering + '}';
    }

    /**
     * @return the isSheared
     */
    public boolean isIsSheared() {
        return isSheared;
    }

    /**
     * @param isSheared the isSheared to set
     */
    public void setIsSheared(boolean isSheared) {
        this.isSheared = isSheared;
    }

    /**
     * @return the lastSheering
     */
    public Date getLastSheering() {
        return lastSheering;
    }

    /**
     * @param lastSheering the lastSheering to set
     */
    public void setLastSheering(Date lastSheering) {
        this.lastSheering = lastSheering;
    }
}
