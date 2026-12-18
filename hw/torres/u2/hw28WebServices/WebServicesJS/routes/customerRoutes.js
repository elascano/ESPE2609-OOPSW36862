/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
const express = require("express");
const Customer = require("../models/customer");
const router = express.Router();

router.get("/customers", async (req, res) => {
  try {
    res.json(await Customer.find());
  } catch (err) {
    res.status(500).json({ message: err.message });
  }
});

router.get("/customers/:id", async (req, res) => {
  try {
    const customer = await Customer.findOne({ id: req.params.id });
    if (!customer) {
      return res.status(404).json({ message: "Customer not found" });
    }
    res.json(customer);
  } catch (err) {
    res.status(400).json({ message: err.message });
  }
});

router.post("/customers", async (req, res) => {
  try {
    if (await Customer.findOne({ id: req.body.id })) {
      return res.status(409).json({ message: "There is already a customer with that id" });
    }
    res.status(201).json(await Customer.create(req.body));
  } catch (err) {
    res.status(400).json({ message: err.message });
  }
});

router.put("/customers/:id", async (req, res) => {
  try {
    const { name, age, moneySpent } = req.body; // the id never changes
    const customer = await Customer.findOneAndUpdate(
      { id: req.params.id },
      { name, age, moneySpent },
      { returnDocument: "after", runValidators: true }
    );
    if (!customer) {
      return res.status(404).json({ message: "Customer not found" });
    }
    res.json(customer);
  } catch (err) {
    res.status(400).json({ message: err.message });
  }
});

router.delete("/customers/:id", async (req, res) => {
  try {
    const customer = await Customer.findOneAndDelete({ id: req.params.id });
    if (!customer) {
      return res.status(404).json({ message: "Customer not found" });
    }
    res.json({ message: "Customer deleted" });
  } catch (err) {
    res.status(400).json({ message: err.message });
  }
});

module.exports = router;
