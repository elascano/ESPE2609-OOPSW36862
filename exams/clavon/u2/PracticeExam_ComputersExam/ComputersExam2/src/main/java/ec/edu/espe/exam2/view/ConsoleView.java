/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.exam2.view;

import ec.edu.espe.exam2.controller.DiagramController;
import ec.edu.espe.exam2.model.Computer;
import ec.edu.espe.exam2.model.ComputerStore;

public class ConsoleView {

    public static void main(String[] args) {
        ComputerStore store = new ComputerStore();
        DiagramController controller = new DiagramController(store);

        Computer computer = controller.createComputer("C06", "Laptop Dell Inspiron", 850.0, 3);
        System.out.println(computer.getId() + " - " + computer.getName() + " - " + computer.calculateTotalValue());
    }
}
