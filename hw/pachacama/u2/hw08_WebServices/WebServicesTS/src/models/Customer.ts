import { Schema, model } from "mongoose";

/**
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
export interface ICustomer {
    id: number;
    name: string;
    age: number;
    moneySpent: number;
}

const customerSchema = new Schema<ICustomer>(
    {
        id: { type: Number, required: true, unique: true },
        name: { type: String, required: true },
        age: { type: Number, required: true },
        moneySpent: { type: Number, default: 0 }
    },
    { collection: "Customer", versionKey: false }
);

export const Customer = model<ICustomer>("Customer", customerSchema);
