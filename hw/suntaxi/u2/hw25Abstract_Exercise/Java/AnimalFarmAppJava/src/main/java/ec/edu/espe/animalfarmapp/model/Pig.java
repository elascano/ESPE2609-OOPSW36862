package ec.edu.espe.animalfarmapp.model;

import java.util.Arrays;
import java.util.Date;

/**
 *
 * @author Renata Olalla, Binary Bosses, @ESPE
 */
public class Pig extends FarmAnimal implements Graze, Feed {

    private boolean isWallowing;
    private float weightGainPerWeek;

    public Pig(boolean isWallowing, float weightGainPerWeek, int id, String breed, Date bornOnDate, boolean isMeat) {
        super(id, breed, bornOnDate, isMeat);
        this.isWallowing = isWallowing;
        this.weightGainPerWeek = weightGainPerWeek;
    }

    public void showPigMeatCuts() {
        String meatCuts[] = {"head", "cheek", "picnic", "clear plate", "boston shoulder", "back fat", "loin", "ribs", "bacon", "leg", "ham", "hock"};
        System.out.println("Avalaible cuts for the pig" + Arrays.toString(meatCuts));
    }

    // ---------- interface Graze ----------
    @Override
    public void graze(String location) {
        System.out.println("pig " + getId() + " is grazing in " + location);
    }

    // ---------- interface Feed ----------
    @Override
    public void feed(String food, float kilograms) {
        System.out.println("pig " + getId() + " is eating " + kilograms + " kg of " + food);
    }

    // ---------- new methods ----------
    public void wallow() {
        isWallowing = true;
        System.out.println("pig " + getId() + " is wallowing in the mud");
    }

    public float calculateWeightAfterWeeks(float currentWeight, int weeks) {
        return currentWeight + (weightGainPerWeek * weeks);
    }

    @Override
    public String toString() {
        return "Pig{" + super.toString() + "isWallowing=" + isWallowing + ", weightGainPerWeek=" + weightGainPerWeek + '}';
    }

    /**
     * @return the isWallowing
     */
    public boolean isIsWallowing() {
        return isWallowing;
    }

    /**
     * @param isWallowing the isWallowing to set
     */
    public void setIsWallowing(boolean isWallowing) {
        this.isWallowing = isWallowing;
    }

    /**
     * @return the weightGainPerWeek
     */
    public double getWeightGainPerWeek() {
        return weightGainPerWeek;
    }

    /**
     * @param weightGainPerWeek the weightGainPerWeek to set
     */
    public void setWeightGainPerWeek(float weightGainPerWeek) {
        this.weightGainPerWeek = weightGainPerWeek;
    }

}
