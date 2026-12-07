import { Router, Request, Response } from "express";
import { Customer } from "../models/Customer";

/**
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
const router = Router();

// Get all customers
router.get("/customers", async (req: Request, res: Response) => {
    try {
        const customers = await Customer.find();
        res.json(customers);
    } catch (error) {
        res.status(500).json({ message: (error as Error).message });
    }
});

// Get one customer by id
router.get("/customers/:id", async (req: Request, res: Response) => {
    try {
        const customer = await Customer.findOne({ id: Number(req.params.id) });
        if (!customer) {
            res.status(404).json({ message: "Customer not found" });
            return;
        }
        res.json(customer);
    } catch (error) {
        res.status(500).json({ message: (error as Error).message });
    }
});

// Add a new customer
router.post("/customers", async (req: Request, res: Response) => {
    try {
        const customer = new Customer({
            id: req.body.id,
            name: req.body.name,
            age: req.body.age,
            moneySpent: req.body.moneySpent
        });
        const savedCustomer = await customer.save();
        res.status(201).json(savedCustomer);
    } catch (error) {
        res.status(400).json({ message: (error as Error).message });
    }
});

export default router;
