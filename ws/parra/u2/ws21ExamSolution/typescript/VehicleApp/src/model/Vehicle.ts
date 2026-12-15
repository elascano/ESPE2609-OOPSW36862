// @author Carlos Parra, ByteWorks, @ESPE
export interface VehicleData {
  id: number;
  brand: string;
  model: string;
  year: number;
}

export class Vehicle {
  private id: number;
  private brand: string;
  private model: string;
  private year: number;

  constructor(id: number, brand: string, model: string, year: number) {
    this.id = id;
    this.brand = brand;
    this.model = model;
    this.year = year;
  }

  getId(): number { return this.id; }
  getBrand(): string { return this.brand; }
  getModel(): string { return this.model; }
  getYear(): number { return this.year; }

  setBrand(brand: string): void { this.brand = brand; }
  setModel(model: string): void { this.model = model; }
  setYear(year: number): void { this.year = year; }

  toJSON(): VehicleData {
    return { id: this.id, brand: this.brand, model: this.model, year: this.year };
  }

  static fromJSON(data: VehicleData): Vehicle {
    return new Vehicle(data.id, data.brand, data.model, data.year);
  }

  toString(): string {
    return `ID: ${this.id} | Brand: ${this.brand} | Model: ${this.model} | Year: ${this.year}`;
  }
}
