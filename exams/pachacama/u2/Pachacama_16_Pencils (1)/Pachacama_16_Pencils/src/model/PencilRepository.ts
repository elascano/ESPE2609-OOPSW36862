// @author Andrés Pachacama, ByteWorks, @ESPE
import { Pencil } from "./Pencil";

interface PencilData {
    id: number;
    description: string;
    quantity: number;
    unitPrice: number;
}

export class PencilRepository {
    private readonly storageKey: string = "pencils";
    private pencils: Pencil[] = [];

    constructor() {
        this.load();
    }

    public findAll(): Pencil[] {
        return this.pencils;
    }

    public findById(id: number): Pencil | undefined {
        return this.pencils.find(pencil => pencil.getId() === id);
    }

    public save(pencil: Pencil): void {
        this.pencils.push(pencil);
        this.persist();
    }

    public update(): void {
        this.persist();
    }

    public delete(id: number): void {
        this.pencils = this.pencils.filter(pencil => pencil.getId() !== id);
        this.persist();
    }

    private load(): void {
        try {
            const text = localStorage.getItem(this.storageKey);
            const data: PencilData[] = text ? JSON.parse(text) : this.sampleData();
            this.pencils = data.map(item => new Pencil(item.id, item.description, item.quantity, item.unitPrice));
            this.persist();
        } catch {
            this.pencils = [];
        }
    }

    private persist(): void {
        try {
            localStorage.setItem(this.storageKey, JSON.stringify(this.pencils));
        } catch {
            return;
        }
    }

    private sampleData(): PencilData[] {
        return [
            { id: 1, description: "HB Pencil", quantity: 20, unitPrice: 0.35 },
            { id: 2, description: "2B Pencil", quantity: 3, unitPrice: 0.8 },
            { id: 3, description: "Colored Pencil Red", quantity: 2, unitPrice: 0.5 },
            { id: 4, description: "Pencil Mechanical 0.5", quantity: 10, unitPrice: 2.25 }
        ];
    }
}
