/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.exam2.controller;

import ec.edu.espe.exam2.model.Computer;
import ec.edu.espe.exam2.model.ComputerStore;
import java.util.List;

public class DiagramController {

    private final ComputerStore store;

    public DiagramController(ComputerStore store) {
        this.store = store;
    }

    public Computer createComputer(String id, String name, double price, int quantity) {
        Computer computer = new Computer(id, name, price, quantity);
        store.addComputer(computer);
        return computer;
    }

    public List<Computer> listAllComputers() {
        return store.getAllComputers();
    }
}
