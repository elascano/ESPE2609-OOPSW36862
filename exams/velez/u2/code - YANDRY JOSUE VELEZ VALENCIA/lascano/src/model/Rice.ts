export class Rice {
  private id: string;
  private brand: string;
  private weightKg: number;
  private totalPrice: number;

  constructor(id: string, brand: string, weightKg: number, totalPrice: number) {
    this.id = id;
    this.brand = brand;
    this.weightKg = weightKg;
    this.totalPrice = totalPrice;
  }

  public getId(): string {
    return this.id;
  }

  public setId(id: string): void {
    this.id = id;
  }

  public getBrand(): string {
    return this.brand;
  }

  public setBrand(brand: string): void {
    this.brand = brand;
  }

  public getWeightKg(): number {
    return this.weightKg;
  }

  public setWeightKg(weightKg: number): void {
    this.weightKg = weightKg;
  }

  public getTotalPrice(): number {
    return this.totalPrice;
  }

  public setTotalPrice(totalPrice: number): void {
    this.totalPrice = totalPrice;
  }
}
