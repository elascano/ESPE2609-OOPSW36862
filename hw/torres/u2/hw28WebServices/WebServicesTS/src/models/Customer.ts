/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
import mongoose from "mongoose";

export interface ICustomer {
  id: number;
  name: string;
  age?: number;
  moneySpent: number;
}

const customerSchema = new mongoose.Schema<ICustomer>(
  {
    id: { type: Number, required: true },
    name: { type: String, required: true },
    age: { type: Number, min: 0 },
    moneySpent: { type: Number, min: 0, default: 0 }
  },
  { versionKey: false }
);

// third argument: name of the collection in MongoDB
export const Customer = mongoose.model<ICustomer>("Customer", customerSchema, "Customer");
