import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Menu and data input in the console.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class BusView {
    private final Scanner scanner = new Scanner(System.in).useLocale(Locale.US); // decimals with a point

    public void showMenu() {
        System.out.println("\nBUS MANAGEMENT SYSTEM");
        System.out.println("1. Create bus");
        System.out.println("2. List buses");
        System.out.println("3. Search bus by ID");
        System.out.println("4. Update bus");
        System.out.println("5. Delete bus");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    public void showBuses(List<Bus> buses) {
        if (buses.isEmpty()) {
            System.out.println("No buses registered.");
            return;
        }
        for (Bus bus : buses) {
            System.out.println(bus);
        }
    }

    public void showBus(Bus bus) {
        if (bus == null) {
            System.out.println("Bus not found.");
        } else {
            System.out.println(bus);
        }
    }

    public Bus requestBusData() {
        System.out.print("ID: ");
        int id = readInt();
        System.out.print("Plate: ");
        String plate = scanner.nextLine();
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Capacity: ");
        int capacity = readInt();
        System.out.print("Fare per passenger: ");
        double fare = readDouble();
        return new Bus(id, plate, model, capacity, fare);
    }

    public int requestId() {
        System.out.print("Bus ID: ");
        return readInt();
    }

    public int readOption() {
        return readInt();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Enter a valid integer: ");
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private double readDouble() {
        while (!scanner.hasNextDouble()) {
            scanner.nextLine();
            System.out.print("Enter a valid number: ");
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
