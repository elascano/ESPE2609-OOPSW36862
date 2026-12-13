// @author Carlos Parra, ByteWorks, @ESPE
import { Vehicle } from "../model/Vehicle.ts";

export class VehicleController {
  private vehicles: Vehicle[] = [];

  add(vehicle: Vehicle): boolean {
    if (this.findById(vehicle.getId()) !== undefined) return false;
    this.vehicles.push(vehicle);
    return true;
  }

  findById(id: number): Vehicle | undefined {
    return this.vehicles.find((vehicle) => vehicle.getId() === id);
  }

  update(id: number, brand: string, model: string, year: number): boolean {
    const vehicle = this.findById(id);
    if (vehicle === undefined) return false;
    vehicle.setBrand(brand);
    vehicle.setModel(model);
    vehicle.setYear(year);
    return true;
  }

  delete(id: number): boolean {
    const index = this.vehicles.findIndex((vehicle) => vehicle.getId() === id);
    if (index < 0) return false;
    this.vehicles.splice(index, 1);
    return true;
  }

  getAll(): Vehicle[] {
    return [...this.vehicles];
  }

  setAll(vehicles: Vehicle[]): void {
    this.vehicles = [];
    vehicles.forEach((vehicle) => this.add(vehicle));
  }
}
