import express, { Request, Response } from "express";
import { connectDB, customersCollection } from "./database";

const app = express();
const PORT = 3003;

app.use(express.json());

// Obtener todos los clientes
app.get("/computerstore/customers", async (_req: Request, res: Response) => {
  const customers = await customersCollection.find({}).toArray();
  res.json(customers);
});

// Buscar cliente por ID
app.get("/computerstore/customer/:id", async (req: Request, res: Response) => {
  const id = parseInt(req.params.id, 10);
  const customer = await customersCollection.findOne({ id });

  if (!customer) {
    res.status(404).json({ message: "Customer not found" });
    return;
  }

  res.json(customer);
});

connectDB().then(() => {
  app.listen(PORT, () => {
    console.log(`Server running on http://localhost:${PORT}`);
  });
});