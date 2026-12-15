import { Collection } from "mongodb";
import { Furniture } from "../model/Furniture";

export class FurnitureRepository {
    constructor(private collection: Collection<Furniture>) {}

    async insertFurniture(furniture: Furniture): Promise<void> {
        await this.collection.insertOne(furniture);
    }

    async findAll(): Promise<Furniture[]> {
        return await this.collection.find({}, { projection: { _id: 0 } }).sort({ id: 1 }).toArray();
    }

    async findById(id: number): Promise<Furniture | null> {
        return await this.collection.findOne({ id }, { projection: { _id: 0 } });
    }

    async updateFurniture(id: number, furniture: Furniture): Promise<boolean> {
        const result = await this.collection.replaceOne({ id }, furniture);
        return result.matchedCount > 0;
    }

    async deleteFurniture(id: number): Promise<boolean> {
        const result = await this.collection.deleteOne({ id });
        return result.deletedCount > 0;
    }

    async countFurniture(): Promise<number> {
        return await this.collection.countDocuments();
    }
}
