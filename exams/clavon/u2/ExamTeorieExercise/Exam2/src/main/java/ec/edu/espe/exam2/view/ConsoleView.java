/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.exam2.view;

import ec.edu.espe.exam2.controller.DiagramController;

public class ConsoleView {

    public static void main(String[] args) {
        ConsoleView consoleView = new ConsoleView();
        DiagramController diagramController = new DiagramController(consoleView);
        diagramController.run();
    }

    public void showInstances(Object[] instances) {
        for (Object instance : instances) {
            System.out.println(instance.toString());
        }
    }
}
