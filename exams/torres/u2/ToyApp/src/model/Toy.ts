
export class ToyRepository {
    private toys: Map<string, Toy> = new Map();

    public save(toy: Toy): void {
        this.toys.set(toy.id, toy);
    }

    public findAll(): Toy[] {
        return Array.from(this.toys.values());
    }

    public findById(id: string): Toy | undefined {
        return this.toys.get(id);
    }

    public delete(id: string): boolean {
        return this.toys.delete(id);
    }

    public count(): number {
        return this.toys.size;
    }
}