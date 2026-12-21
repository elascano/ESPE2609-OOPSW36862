import { Collection } from "mongodb";
import { Rice } from "../model/Rice.js";

export interface StoredRiceDocument {
  id: string;
  brand: string;
  weightKg: number;
}

export class RiceController {
  private readonly collection: Collection<StoredRiceDocument>;

  constructor(collection: Collection<StoredRiceDocument>) {
    this.collection = collection;
  }

  public async initialize(): Promise<void> {
    await this.collection.createIndex({ id: 1 }, { unique: true });
  }

  public computeTotalPrice(weightKg: number): number {
    return weightKg * 1.25;
  }

  public async create(id: string, brand: string, weightKg: number): Promise<Rice> {
    const normalizedId = id.trim();
    const normalizedBrand = brand.trim();

    if (!normalizedId) {
      throw new Error("Product ID is required.");
    }

    if (!normalizedBrand) {
      throw new Error("Product brand is required.");
    }

    if (!Number.isFinite(weightKg) || weightKg <= 0) {
      throw new Error("Weight (Kg) must be a valid number greater than zero.");
    }

    const existing = await this.collection.findOne(
      { id: normalizedId },
      { projection: { _id: 0, id: 1 } }
    );

    if (existing) {
      throw new Error(`A Rice product with ID "${normalizedId}" already exists.`);
    }

    const totalPrice = this.computeTotalPrice(weightKg);

    const documentToStore: StoredRiceDocument = {
      id: normalizedId,
      brand: normalizedBrand,
      weightKg
    };

    await this.collection.insertOne(documentToStore);

    return new Rice(normalizedId, normalizedBrand, weightKg, totalPrice);
  }

  public async listAll(): Promise<Rice[]> {
    const storedDocuments = await this.collection
      .find({}, { projection: { _id: 0, id: 1, brand: 1, weightKg: 1 } })
      .sort({ id: 1 })
      .toArray();

    return storedDocuments.map((doc) => {
      const totalPrice = this.computeTotalPrice(doc.weightKg);
      return new Rice(doc.id, doc.brand, doc.weightKg, totalPrice);
    });
  }

  public async findById(id: string): Promise<Rice | undefined> {
    const normalizedId = id.trim();

    if (!normalizedId) {
      throw new Error("Product ID is required to search.");
    }

    const storedDocument = await this.collection.findOne(
      { id: normalizedId },
      { projection: { _id: 0, id: 1, brand: 1, weightKg: 1 } }
    );

    if (!storedDocument) {
      return undefined;
    }

    const totalPrice = this.computeTotalPrice(storedDocument.weightKg);
    return new Rice(
      storedDocument.id,
      storedDocument.brand,
      storedDocument.weightKg,
      totalPrice
    );
  }

  public async update(id: string, brand: string, weightKg: number): Promise<Rice> {
    const normalizedId = id.trim();
    const normalizedBrand = brand.trim();

    if (!normalizedId) {
      throw new Error("Product ID is required to update.");
    }

    if (!normalizedBrand) {
      throw new Error("Product brand is required.");
    }

    if (!Number.isFinite(weightKg) || weightKg <= 0) {
      throw new Error("Weight (Kg) must be a valid number greater than zero.");
    }

    const totalPrice = this.computeTotalPrice(weightKg);

    const result = await this.collection.updateOne(
      { id: normalizedId },
      {
        $set: {
          brand: normalizedBrand,
          weightKg
        }
      }
    );

    if (result.matchedCount === 0) {
      throw new Error(`Rice product with ID "${normalizedId}" was not found.`);
    }

    return new Rice(normalizedId, normalizedBrand, weightKg, totalPrice);
  }

  public async delete(id: string, threshold: number = 5): Promise<void> {
    const normalizedId = id.trim();

    if (!normalizedId) {
      throw new Error("Product ID is required to delete.");
    }

    if (!Number.isFinite(threshold) || threshold < 0) {
      throw new Error("Threshold must be a valid non-negative number.");
    }

    const currentCount = await this.collection.countDocuments();

    if (currentCount >= threshold) {
      throw new Error(
        `Deletion prevented: current inventory count (${currentCount}) is greater than or equal to the threshold (${threshold}).`
      );
    }

    const result = await this.collection.deleteOne({ id: normalizedId });

    if (result.deletedCount === 0) {
      throw new Error(`Rice product with ID "${normalizedId}" was not found.`);
    }
  }
}
