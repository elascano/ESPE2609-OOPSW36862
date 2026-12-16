// @author Andrés Pachacama, ByteWorks, @ESPE
export class Pencil {
    private id: number;
    private description: string;
    private quantity: number;
    private unitPrice: number;
    private totalValue: number;

    constructor(id: number, description: string, quantity: number, unitPrice: number) {
        this.id = id;
        this.description = description;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalValue = this.computeTotalValue();
    }

    public computeTotalValue(): number {
        return Math.round(this.quantity * this.unitPrice * 100) / 100;
    }

    public canBeDeleted(threshold: number): boolean {
        return this.quantity < threshold;
    }

    public getId(): number {
        return this.id;
    }

    public getDescription(): string {
        return this.description;
    }

    public getQuantity(): number {
        return this.quantity;
    }

    public getUnitPrice(): number {
        return this.unitPrice;
    }

    public getTotalValue(): number {
        return this.totalValue;
    }

    public setDescription(description: string): void {
        this.description = description;
    }

    public setQuantity(quantity: number): void {
        this.quantity = quantity;
        this.totalValue = this.computeTotalValue();
    }

    public setUnitPrice(unitPrice: number): void {
        this.unitPrice = unitPrice;
        this.totalValue = this.computeTotalValue();
    }
}
