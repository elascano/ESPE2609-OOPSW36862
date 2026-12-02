// Equivalente a routes/CustomerRoutes.java
import { Express, Request, Response } from "express";
import { EJSON } from "bson";
import { customers } from "../models/customer";

export function register(app: Express): void {
  app.get("/computerstore/customers", async (_req: Request, res: Response) => {
    try {
      const docs = await customers.find().toArray();
      res.type("application/json").send(EJSON.stringify(docs, { relaxed: true }));
    } catch (err) {
      console.error(err);
      res.status(500).json({ message: "Internal server error" });
    }
  });

  // Buscar cliente por ID
  app.get("/computerstore/customer/:id", async (req: Request, res: Response) => {
    try {
      const id = parseInt(req.params.id, 10);
      if (Number.isNaN(id)) {
        res.status(400).json({ message: "Invalid customer id" });
        return;
      }

      const customer = await customers.findOne({ id });

      if (customer === null) {
        res.status(404).type("application/json").send('{"message":"Customer not found"}');
        return;
      }

      res.type("application/json").send(EJSON.stringify(customer, { relaxed: true }));
    } catch (err) {
      console.error(err);
      res.status(500).json({ message: "Internal server error" });
    }
  });
}
