import { MongoClient } from "mongodb";
import dotenv from "dotenv";

dotenv.config();

const uri = process.env.MONGODB_URI || "";
const client = new MongoClient(uri);

export const db = client.db("oop");
export const customersCollection = db.collection("Costumers");

export async function connectDB() {
  await client.connect();
  console.log("Connected to MongoDB Atlas");
}