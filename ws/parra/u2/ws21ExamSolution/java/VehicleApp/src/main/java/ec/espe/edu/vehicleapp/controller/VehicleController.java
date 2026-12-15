/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.vehicleapp.controller;

import ec.espe.edu.vehicleapp.model.Vehicle;
import java.util.Arrays;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class VehicleController {
    private static final int MAX_VEHICLES = 100;
    private Vehicle[] vehicles = new Vehicle[MAX_VEHICLES];
    private int count = 0;

    public boolean add(Vehicle vehicle) {
        if (count >= MAX_VEHICLES || findById(vehicle.getId()) != null) {
            return false;
        }
        vehicles[count] = vehicle;
        count++;
        return true;
    }

    public Vehicle findById(int id) {
        for (int i = 0; i < count; i++) {
            if (vehicles[i].getId() == id) {
                return vehicles[i];
            }
        }
        return null;
    }

    public boolean update(int id, String brand, String model, int year) {
        Vehicle vehicle = findById(id);
        if (vehicle == null) {
            return false;
        }
        vehicle.setBrand(brand);
        vehicle.setModel(model);
        vehicle.setYear(year);
        return true;
    }

    public boolean delete(int id) {
        for (int i = 0; i < count; i++) {
            if (vehicles[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    vehicles[j] = vehicles[j + 1];
                }
                vehicles[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public Vehicle[] getAll() {
        return Arrays.copyOf(vehicles, count);
    }

    public void setAll(Vehicle[] loaded) {
        vehicles = new Vehicle[MAX_VEHICLES];
        count = 0;
        for (Vehicle vehicle : loaded) {
            add(vehicle);
        }
    }
}
