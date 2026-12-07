import mongoose from "mongoose";

/**
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
export async function connectDatabase(): Promise<void> {
    const uri = process.env.MONGODB_URI;
    if (!uri) {
        throw new Error("MONGODB_URI is missing. Create a .env file (see .env.example)");
    }
    await mongoose.connect(uri, { dbName: "oop" });
    console.log("System connected to MongoDB Database");
}
