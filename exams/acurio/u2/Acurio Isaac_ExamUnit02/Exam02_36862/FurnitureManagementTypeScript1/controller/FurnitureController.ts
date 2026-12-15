import { Express, Request, Response } from "express";
import { Furniture } from "../model/Furniture";
import { FurnitureRepository } from "../persistence/FurnitureRepository";

export class FurnitureController {
    constructor(private repository: FurnitureRepository) {}

    private createFurnitureData(data: any): Furniture {
        if (!data || !Number.isSafeInteger(data.id) || data.id <= 0) {
            throw new Error("ID must be a positive whole number.");
        }
        if (typeof data.name !== "string" || data.name.trim() === "") {
            throw new Error("Enter a valid furniture name.");
        }
        if (typeof data.description !== "string" || data.description.trim() === "") {
            throw new Error("Enter a valid description.");
        }
        if (typeof data.unitPrice !== "number" || !Number.isFinite(data.unitPrice) || data.unitPrice < 0) {
            throw new Error("Unit price must be zero or greater.");
        }
        if (!Number.isSafeInteger(data.quantity) || data.quantity <= 0) {
            throw new Error("Quantity must be a positive whole number.");
        }
        const furniture = new Furniture(data.id, data.name.trim(), data.description.trim(), data.unitPrice, data.quantity);
        if (!Number.isFinite(furniture.totalPrice)) {
            throw new Error("Total price is too large.");
        }
        return furniture;
    }

    private readId(value: string): number {
        const id = Number(value);
        if (!Number.isSafeInteger(id) || id <= 0) {
            throw new Error("Enter a valid furniture ID.");
        }
        return id;
    }

    private sendError(response: Response, error: unknown): void {
        const message = error instanceof Error ? error.message : "Database operation failed.";
        if (typeof error === "object" && error !== null && "code" in error && error.code === 11000) {
            response.status(409).json({ message: "This furniture ID already exists." });
            return;
        }
        response.status(message === "Database operation failed." ? 500 : 400).json({ message });
    }

    registerRoutes(app: Express): void {
        app.post("/api/furniture", async (request: Request, response: Response) => {
            try {
                const furniture = this.createFurnitureData(request.body);
                await this.repository.insertFurniture(furniture);
                response.status(201).json({ message: "Furniture saved successfully.", furniture });
            } catch (error) {
                this.sendError(response, error);
            }
        });

        app.get("/api/furniture", async (_request: Request, response: Response) => {
            try {
                const furniture = await this.repository.findAll();
                response.json(furniture);
            } catch (error) {
                this.sendError(response, error);
            }
        });

        app.get("/api/furniture/:id", async (request: Request, response: Response) => {
            try {
                const id = this.readId(String(request.params.id));
                const furniture = await this.repository.findById(id);
                if (!furniture) {
                    response.status(404).json({ message: "Furniture not found." });
                    return;
                }
                response.json(furniture);
            } catch (error) {
                this.sendError(response, error);
            }
        });

        app.put("/api/furniture/:id", async (request: Request, response: Response) => {
            try {
                const id = this.readId(String(request.params.id));
                const furniture = this.createFurnitureData({ ...request.body, id });
                const updated = await this.repository.updateFurniture(id, furniture);
                if (!updated) {
                    response.status(404).json({ message: "Furniture not found." });
                    return;
                }
                response.json({ message: "Furniture updated successfully.", furniture });
            } catch (error) {
                this.sendError(response, error);
            }
        });

        app.delete("/api/furniture/:id", async (request: Request, response: Response) => {
            try {
                const id = this.readId(String(request.params.id));
                const total = await this.repository.countFurniture();
                if (total >= 5) {
                    response.status(400).json({ message: "Deletion is not allowed when there are five or more furniture records." });
                    return;
                }
                const deleted = await this.repository.deleteFurniture(id);
                if (!deleted) {
                    response.status(404).json({ message: "Furniture not found." });
                    return;
                }
                response.json({ message: "Furniture deleted successfully." });
            } catch (error) {
                this.sendError(response, error);
            }
        });
    }
}
