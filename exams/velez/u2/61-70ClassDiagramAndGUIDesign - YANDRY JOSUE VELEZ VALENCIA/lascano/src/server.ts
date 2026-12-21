import "dotenv/config";
import express, { Request, Response } from "express";
import path from "path";
import { fileURLToPath } from "url";
import { MongoClient } from "mongodb";
import { RiceController, StoredRiceDocument } from "./controller/RiceController.js";
import { Rice } from "./model/Rice.js";

interface RiceResponseDto {
  id: string;
  brand: string;
  weightKg: number;
  totalPrice: number;
}

function serializeRice(rice: Rice): RiceResponseDto {
  return {
    id: rice.getId(),
    brand: rice.getBrand(),
    weightKg: rice.getWeightKg(),
    totalPrice: rice.getTotalPrice()
  };
}

function getErrorMessage(error: unknown): string {
  if (error instanceof Error) {
    return error.message;
  }
  return "An unexpected server error occurred.";
}

async function startServer(): Promise<void> {
  const mongoUri = process.env.MONGODB_URI;
  if (!mongoUri) {
    throw new Error("Environment variable MONGODB_URI is not configured.");
  }

  const dbName = process.env.MONGODB_DB_NAME || "acme_rice_db";
  const collectionName = process.env.MONGODB_COLLECTION_NAME || "rice_products";
  const port = Number(process.env.PORT) || 3000;

  const client = new MongoClient(mongoUri);
  await client.connect();

  const database = client.db(dbName);
  const collection = database.collection<StoredRiceDocument>(collectionName);
  const controller = new RiceController(collection);
  await controller.initialize();

  const app = express();
  app.use(express.json());

  const currentFilePath = fileURLToPath(import.meta.url);
  const currentDirectory = path.dirname(currentFilePath);
  const projectRoot = path.resolve(currentDirectory, "..", "..");
  const clientDistPath = path.join(projectRoot, "dist", "client");

  app.use("/client", express.static(clientDistPath));

  app.get("/", (_req: Request, res: Response) => {
    res.sendFile(path.join(projectRoot, "index.html"));
  });

  app.get("/api/health", (_req: Request, res: Response) => {
    res.json({ status: "connected", database: dbName, collection: collectionName });
  });

  app.get("/api/rice", async (_req: Request, res: Response) => {
    try {
      const items = await controller.listAll();
      res.json(items.map(serializeRice));
    } catch (error) {
      res.status(500).json({ error: getErrorMessage(error) });
    }
  });

  app.get("/api/rice/:id", async (req: Request, res: Response) => {
    try {
      const item = await controller.findById(req.params.id);
      if (!item) {
        res.status(404).json({ error: `Rice product with ID "${req.params.id}" was not found.` });
        return;
      }
      res.json(serializeRice(item));
    } catch (error) {
      res.status(400).json({ error: getErrorMessage(error) });
    }
  });

  app.post("/api/rice", async (req: Request, res: Response) => {
    try {
      const id = typeof req.body?.id === "string" ? req.body.id : "";
      const brand = typeof req.body?.brand === "string" ? req.body.brand : "";
      const weightKg = Number(req.body?.weightKg);

      const created = await controller.create(id, brand, weightKg);
      res.status(201).json(serializeRice(created));
    } catch (error) {
      const message = getErrorMessage(error);
      const status = message.includes("already exists") ? 409 : 400;
      res.status(status).json({ error: message });
    }
  });

  app.put("/api/rice/:id", async (req: Request, res: Response) => {
    try {
      const brand = typeof req.body?.brand === "string" ? req.body.brand : "";
      const weightKg = Number(req.body?.weightKg);

      const updated = await controller.update(req.params.id, brand, weightKg);
      res.json(serializeRice(updated));
    } catch (error) {
      const message = getErrorMessage(error);
      const status = message.includes("was not found") ? 404 : 400;
      res.status(status).json({ error: message });
    }
  });

  app.delete("/api/rice/:id", async (req: Request, res: Response) => {
    try {
      const thresholdParam = req.query.threshold;
      const threshold =
        thresholdParam !== undefined && thresholdParam !== ""
          ? Number(thresholdParam)
          : 5;

      await controller.delete(req.params.id, threshold);
      res.json({ message: `Rice product with ID "${req.params.id}" was deleted successfully.` });
    } catch (error) {
      const message = getErrorMessage(error);
      const status = message.includes("was not found") ? 404 : 400;
      res.status(status).json({ error: message });
    }
  });

  const server = app.listen(port, () => {
    console.log(`ACME Company Rice Management server listening on port ${port}`);
  });

  const shutdown = async (): Promise<void> => {
    server.close();
    await client.close();
    process.exit(0);
  };

  process.on("SIGINT", shutdown);
  process.on("SIGTERM", shutdown);
}

startServer().catch((error: unknown) => {
  console.error("Failed to start server:", getErrorMessage(error));
  process.exit(1);
});
