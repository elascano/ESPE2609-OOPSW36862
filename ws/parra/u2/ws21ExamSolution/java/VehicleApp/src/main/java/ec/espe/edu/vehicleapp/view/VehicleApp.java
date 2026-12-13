/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.vehicleapp.view;

import ec.espe.edu.vehicleapp.controller.JsonFileManager;
import ec.espe.edu.vehicleapp.controller.VehicleController;
import ec.espe.edu.vehicleapp.model.Vehicle;
import java.util.Scanner;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class VehicleApp {

    private static final String FILE = "data/vehicles.json";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        JsonFileManager fileManager = new JsonFileManager(FILE);
        VehicleController controller = new VehicleController();
        controller.setAll(fileManager.load());
        System.out.println("Hello this is Carlos's Vehicle App - Exam solution");
        System.out.println("===========================================================");

        int option;
        do {
            System.out.println("\n--- VEHICLE MENU ---");
            System.out.println("1. Add vehicle");
            System.out.println("2. Show vehicles");
            System.out.println("3. Search vehicle by ID");
            System.out.println("4. Update vehicle");
            System.out.println("5. Delete vehicle");
            System.out.println("6. Save to JSON file");
            System.out.println("7. Read from JSON file");
            System.out.println("0. Exit");
            option = readInt("Option: ", 0);

            switch (option) {
                case 1 -> {
                    int id = readInt("ID (integer): ", 1);
                    Vehicle vehicle = new Vehicle(id, readText("Brand: "), readText("Model: "), readInt("Year: ", 1886));
                    System.out.println(controller.add(vehicle) ? "  Vehicle added to the array." : "  That ID already exists or the array is full.");
                }
                case 2 -> printList("Vehicles in memory", controller.getAll());
                case 3 -> {
                    Vehicle vehicle = controller.findById(readInt("ID: ", 1));
                    System.out.println(vehicle != null ? "  " + vehicle : "  Vehicle not found.");
                }
                case 4 -> {
                    int id = readInt("ID of the vehicle to update: ", 1);
                    if (controller.findById(id) == null) {
                        System.out.println("  Vehicle not found.");
                    } else {
                        controller.update(id, readText("New brand: "), readText("New model: "), readInt("New year: ", 1886));
                        System.out.println("  Vehicle updated.");
                    }
                }
                case 5 -> System.out.println(controller.delete(readInt("ID: ", 1)) ? "  Vehicle deleted." : "  Vehicle not found.");
                case 6 -> {
                    fileManager.save(controller.getAll());
                    System.out.println("  " + controller.getAll().length + " vehicle(s) saved to " + FILE);
                }
                case 7 -> printList("Vehicles read from JSON file", fileManager.load());
                case 0 -> System.out.println("Bye!");
                default -> System.out.println("  Invalid option.");
            }
        } while (option != 0);
    }

    private static int readInt(String label, int min) {
        while (true) {
            System.out.print(label);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // invalid number, ask again
            }
            System.out.println("  Invalid value. Enter an integer >= " + min + ".");
        }
    }

    private static String readText(String label) {
        while (true) {
            System.out.print(label);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("  This field cannot be empty.");
        }
    }

    private static void printList(String title, Vehicle[] vehicles) {
        System.out.println("\n=== " + title + " (" + vehicles.length + ") ===");
        if (vehicles.length == 0) {
            System.out.println("  (no vehicles)");
        }
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println((i + 1) + ". " + vehicles[i]);
        }
    }
}
