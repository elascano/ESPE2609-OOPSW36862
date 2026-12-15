export class Furniture {
    public totalPrice: number;

    constructor(
        public id: number,
        public name: string,
        public description: string,
        public unitPrice: number,
        public quantity: number
    ) {
        this.totalPrice = this.calculateTotal();
    }

    calculateTotal(): number {
        return Math.round(this.unitPrice * this.quantity * 100) / 100;
    }
}
