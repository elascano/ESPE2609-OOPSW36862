import "dotenv/config";
import express from "express";
import path from "path";
import { MongoClient } from "mongodb";
import { Furniture } from "./model/Furniture";
import { FurnitureRepository } from "./persistence/FurnitureRepository";
import { FurnitureController } from "./controller/FurnitureController";

async function main(): Promise<void> {
    const mongoUri = process.env.MONGO_URI;
    if (!mongoUri || mongoUri.includes("YOUR_CLUSTER") || mongoUri.includes("USERNAME")) {
        throw new Error("Set your MongoDB Atlas connection in the .env file.");
    }

    const client = new MongoClient(mongoUri);
    await client.connect();

    const database = client.db(process.env.DATABASE_NAME || "FurnitureDB");
    const collection = database.collection<Furniture>("furniture");
    await collection.createIndex({ id: 1 }, { unique: true });

    const app = express();
    app.use(express.json());
    app.use(express.static(path.join(process.cwd(), "view")));

    const repository = new FurnitureRepository(collection);
    const controller = new FurnitureController(repository);
    controller.registerRoutes(app);

    const port = Number(process.env.PORT || 3000);
    app.listen(port, () => {
        console.log(`Furniture Management is running at http://localhost:${port}`);
    });
}

main().catch((error: unknown) => {
    console.error(error instanceof Error ? error.message : "Server failed to start.");
    process.exit(1);
});
