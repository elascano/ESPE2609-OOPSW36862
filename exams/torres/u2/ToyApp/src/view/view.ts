import { Toy } from '../models/Toy';

export class ToyView {
    public displayToy(toy: Toy): void {
        console.log(`ID: ${toy.id} | Name: ${toy.name} | Base Price: $${toy.basePrice} | Final Price: $${toy.finalPriceWithTax}`);
    }

    public displayToyList(toys: Toy[]): void {
        if (toys.length === 0) {
            console.log('No toys available in inventario.');
            return;
        }
        toys.forEach(toy => this.displayToy(toy));
    }

    public displayMessage(message: string): void {
        console.log(message);
    }

    public displayError(error: unknown): void {
        if (error instanceof Error) {
            console.error(`Error: ${error.message}`);
        } else {
            console.error('An unespected error occurred.');
        }
    }
}