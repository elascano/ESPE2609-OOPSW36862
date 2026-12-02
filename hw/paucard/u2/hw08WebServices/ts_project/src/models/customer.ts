// Equivalente a models/Customer.java: conexión a MongoDB y colección Customer.
import "dotenv/config";
import { MongoClient, Document } from "mongodb";

const uri = process.env.MONGODB_URI;
if (!uri) {
  throw new Error("Falta la variable MONGODB_URI en el archivo .env");
}

export const client = new MongoClient(uri);

export const customers = client.db("oop").collection<Document>("Customer");

export async function checkConnection(): Promise<void> {
  await client.connect();
  await client.db("admin").command({ ping: 1 });
}
