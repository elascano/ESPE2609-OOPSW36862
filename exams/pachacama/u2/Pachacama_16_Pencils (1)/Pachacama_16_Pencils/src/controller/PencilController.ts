// @author Andrés Pachacama, ByteWorks, @ESPE
import { Pencil } from "../model/Pencil";
import { PencilRepository } from "../model/PencilRepository";
import { PencilValidator } from "../utils/PencilValidator";

export class PencilController {
    private repository: PencilRepository;

    constructor() {
        this.repository = new PencilRepository();
    }

    public create(id: string, description: string, quantity: string, unitPrice: string): string {
        const error = this.validate(id, description, quantity, unitPrice);
        if (error) {
            return error;
        }
        if (this.repository.findById(Number(id))) {
            return "Ya existe un lápiz con ese id.";
        }
        const pencil = new Pencil(Number(id), description.trim(), Number(quantity), Number(unitPrice));
        this.repository.save(pencil);
        return `Lápiz creado. Valor total calculado: $${pencil.getTotalValue().toFixed(2)}`;
    }

    public findAll(): Pencil[] {
        return this.repository.findAll();
    }

    public findById(id: string): Pencil | undefined {
        if (!PencilValidator.isValidId(id)) {
            return undefined;
        }
        return this.repository.findById(Number(id));
    }

    public update(id: string, description: string, quantity: string, unitPrice: string): string {
        const error = this.validate(id, description, quantity, unitPrice);
        if (error) {
            return error;
        }
        const pencil = this.repository.findById(Number(id));
        if (!pencil) {
            return "No existe un lápiz con ese id.";
        }
        pencil.setDescription(description.trim());
        pencil.setQuantity(Number(quantity));
        pencil.setUnitPrice(Number(unitPrice));
        this.repository.update();
        return `Lápiz actualizado. Valor total: $${pencil.getTotalValue().toFixed(2)}`;
    }

    public delete(id: string, threshold: string): string {
        if (!PencilValidator.isValidId(id)) {
            return "El id debe ser un número entero positivo.";
        }
        if (!PencilValidator.isValidQuantity(threshold) || Number(threshold) < 1) {
            return "El umbral debe ser un número entero mayor a 0.";
        }
        const pencil = this.repository.findById(Number(id));
        if (!pencil) {
            return "No existe un lápiz con ese id.";
        }
        if (!pencil.canBeDeleted(Number(threshold))) {
            return `No se puede eliminar: tiene ${pencil.getQuantity()} unidades y el umbral es ${threshold}.`;
        }
        this.repository.delete(pencil.getId());
        return "Lápiz eliminado.";
    }

    private validate(id: string, description: string, quantity: string, unitPrice: string): string {
        if (!PencilValidator.isValidId(id)) {
            return "El id debe ser un número entero positivo.";
        }
        if (!PencilValidator.isValidDescription(description)) {
            return "La descripción debe tener entre 3 y 40 caracteres.";
        }
        if (!PencilValidator.isValidQuantity(quantity)) {
            return "La cantidad debe ser un número entero de 0 o más.";
        }
        if (!PencilValidator.isValidUnitPrice(unitPrice)) {
            return "El precio debe ser mayor a 0 con máximo 2 decimales.";
        }
        return "";
    }
}
