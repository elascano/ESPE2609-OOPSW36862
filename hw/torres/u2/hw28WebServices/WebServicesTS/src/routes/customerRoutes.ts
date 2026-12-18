/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
import { Router, type Request, type Response } from "express";
import { Customer } from "../models/Customer.js";

const router = Router();

function errorMessage(err: unknown): string {
  return err instanceof Error ? err.message : String(err);
}

router.get("/customers", async (req: Request, res: Response) => {
  try {
    res.json(await Customer.find());
  } catch (err) {
    res.status(500).json({ message: errorMessage(err) });
  }
});

router.get("/customers/:id", async (req: Request, res: Response) => {
  try {
    const customer = await Customer.findOne({ id: Number(req.params.id) });
    if (!customer) {
      return res.status(404).json({ message: "Customer not found" });
    }
    res.json(customer);
  } catch (err) {
    res.status(400).json({ message: errorMessage(err) });
  }
});

router.post("/customers", async (req: Request, res: Response) => {
  try {
    if (await Customer.findOne({ id: req.body.id })) {
      return res.status(409).json({ message: "There is already a customer with that id" });
    }
    res.status(201).json(await Customer.create(req.body));
  } catch (err) {
    res.status(400).json({ message: errorMessage(err) });
  }
});

router.put("/customers/:id", async (req: Request, res: Response) => {
  try {
    const { name, age, moneySpent } = req.body; // the id never changes
    const customer = await Customer.findOneAndUpdate(
      { id: Number(req.params.id) },
      { name, age, moneySpent },
      { returnDocument: "after", runValidators: true }
    );
    if (!customer) {
      return res.status(404).json({ message: "Customer not found" });
    }
    res.json(customer);
  } catch (err) {
    res.status(400).json({ message: errorMessage(err) });
  }
});

router.delete("/customers/:id", async (req: Request, res: Response) => {
  try {
    const customer = await Customer.findOneAndDelete({ id: Number(req.params.id) });
    if (!customer) {
      return res.status(404).json({ message: "Customer not found" });
    }
    res.json({ message: "Customer deleted" });
  } catch (err) {
    res.status(400).json({ message: errorMessage(err) });
  }
});

export default router;
