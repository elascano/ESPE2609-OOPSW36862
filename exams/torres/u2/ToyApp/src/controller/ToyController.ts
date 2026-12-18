import { Toy } from '../models/Toy';
import { ToyRepository } from '../models/ToyRepository';

export class ToyController {
    private readonly TAX_RATE = 0.15;
    private readonly MINIMUM_INVENTORY_THRESHOLD = 5;

    constructor(private readonly repository: ToyRepository) {}

    public createToy(id: string, name: string, basePrice: number): Toy {
        if (!id.trim() || !name.trim() || basePrice <= 0) {
            throw new Error('Invalid toy input data');
        }

        const finalPriceWithTax = this.calculateFinalPrice(basePrice);
        const newToy: Toy = {
            id,
            name,
            basePrice,
            finalPriceWithTax
        };

        this.repository.save(newToy);
        return newToy;
    }

    public getAllToys(): Toy[] {
        return this.repository.findAll().map(toy => ({
            ...toy,
            finalPriceWithTax: this.calculateFinalPrice(toy.basePrice)
        }));
    }

    public getToyById(id: string): Toy {
        const toy = this.repository.findById(id);
        if (!toy) {
            throw new Error(`Toy with ID ${id} not found`);
        }

        return {
            ...toy,
            finalPriceWithTax: this.calculateFinalPrice(toy.basePrice)
        };
    }

    public deleteToy(id: string): void {
        if (this.repository.count() >= this.MINIMUM_INVENTORY_THRESHOLD) {
            throw new Error(`Cannot delete toy when inventory has at least ${this.MINIMUM_INVENTORY_THRESHOLD} items`);
        }

        const isDeleted = this.repository.delete(id);
        if (!isDeleted) {
            throw new Error(`Toy with ID ${id} not found`);
        }
    }

    private calculateFinalPrice(basePrice: number): number {
        return Number((basePrice * (1 + this.TAX_RATE)).toFixed(2));
    }
}