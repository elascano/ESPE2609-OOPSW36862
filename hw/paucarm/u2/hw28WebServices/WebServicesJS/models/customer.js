/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
const mongoose = require("mongoose");

const customerSchema = new mongoose.Schema(
  {
    id: { type: Number, required: true },
    name: { type: String, required: true },
    age: { type: Number, min: 0 },
    moneySpent: { type: Number, min: 0, default: 0 }
  },
  { versionKey: false }
);

// third argument: name of the collection in MongoDB
module.exports = mongoose.model("Customer", customerSchema, "Customer");
