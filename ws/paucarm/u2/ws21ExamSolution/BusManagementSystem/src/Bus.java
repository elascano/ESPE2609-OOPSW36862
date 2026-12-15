import java.util.Locale;

/**
 * A bus and the maximum income of one trip.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class Bus {
    private int id;
    private String plate;
    private String model;
    private int capacity;
    private double farePerPassenger;
    private double maxIncome;

    public Bus(int id, String plate, String model, int capacity, double farePerPassenger) {
        this.id = id;
        this.plate = plate;
        this.model = model;
        this.capacity = capacity;
        this.farePerPassenger = farePerPassenger;
        this.maxIncome = calculateMaxIncome();
    }

    public double calculateMaxIncome() {
        return capacity * farePerPassenger;
    }

    public int getId() {
        return id;
    }

    public String getPlate() {
        return plate;
    }

    public String getModel() {
        return model;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getFarePerPassenger() {
        return farePerPassenger;
    }

    public double getMaxIncome() {
        return maxIncome;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
        this.maxIncome = calculateMaxIncome();
    }

    public void setFarePerPassenger(double farePerPassenger) {
        this.farePerPassenger = farePerPassenger;
        this.maxIncome = calculateMaxIncome();
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Plate: " + plate +
                " | Model: " + model +
                " | Capacity: " + capacity +
                " | Fare: $" + String.format(Locale.US, "%.2f", farePerPassenger) +
                " | Maximum income: $" + String.format(Locale.US, "%.2f", maxIncome);
    }
}
