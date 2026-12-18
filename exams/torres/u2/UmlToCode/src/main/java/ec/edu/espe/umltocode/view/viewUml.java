/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.umltocode.view;

import ec.edu.espe.umltocode.controller.ControllerOfDiagram;
import ec.edu.espe.umltocode.model.C;
import ec.edu.espe.umltocode.model.D;
import ec.edu.espe.umltocode.model.E;
import ec.edu.espe.umltocode.model.G;
import java.util.Scanner;

/**
 *
 * @author Ostin Torres, CodeLex, @ESPE
 */
public class viewUml {
    private ControllerOfDiagram controller;
    private Scanner scanner;

    public viewUml(ControllerOfDiagram controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        controller.initializeSampleObjects();
        int option = 0;
        do {
            printMenu();
            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException ex) {
                option = -1;
            }
            handleOption(option);
        } while (option != 5);
    }

   

    private void createBFromConsole() {
        System.out.print("Enter ID for B: ");
        String bId = scanner.nextLine();
        System.out.print("Enter label for associated G (implements H): ");
        String gLabel = scanner.nextLine();
        G g = controller.createG(gLabel);
        controller.createB(bId, g);
        System.out.println("B created successfully.");
    }

    private void createCFromConsole() {
        System.out.print("Enter ID for C: ");
        String cId = scanner.nextLine();
        C c = controller.createC(cId);
        System.out.print("Enter code for E to aggregate (0..3): ");
        String eCode = scanner.nextLine();
        E e = controller.createE(eCode);
        c.addE(e);
        System.out.println("C created successfully.");
    }

    private void createDFromConsole() {
        System.out.print("Enter ID for D: ");
        String dId = scanner.nextLine();
        D d = controller.createD(dId);
        System.out.print("Enter code for E to aggregate (0..4): ");
        String eCode = scanner.nextLine();
        E e = controller.createE(eCode);
        d.addE(e);
        System.out.print("Enter name for composed F part: ");
        String fName = scanner.nextLine();
        d.createAndAddF(fName);
        System.out.println("D created successfully.");
    }

    public static void main(String[] args) {
        ControllerOfDiagram controller = new ControllerOfDiagram();
        viewUml view = new viewUml(controller);
        view.start();
    }

    private void printMenu() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void handleOption(int option) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
