/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.Exam2.view;

import ec.edu.espe.Exam2.controller.DiagramController;
import java.util.Scanner;

/**
 *
 * @author Leslye Cuichan
 */
public class ConsoleView {
    public static void main(String[] args) {
        DiagramController controller = new DiagramController();
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("     DIAGRAM DEMONSTRATION SYSTEM    ");
            System.out.println("1. Instantiate and Display Diagram Objects");
            System.out.println("2. Exit");
            System.out.print("Select an option: ");
            
            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();
            }
            option = scanner.nextInt();

            if (option == 1) {
                System.out.println("\n--- GENERATING AND INSTANTIATING OBJECTS ---");
                controller.runDemonstration();
            }
        } while (option != 2);

        System.out.println("Program finished successfully.");
        scanner.close();
    }
}