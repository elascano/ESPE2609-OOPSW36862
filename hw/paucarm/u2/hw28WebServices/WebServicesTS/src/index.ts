/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
import "dotenv/config";
import express from "express";
import mongoose from "mongoose";
import customerRouter from "./routes/customerRoutes.js";

const port = 3019;
const app = express();

mongoose.connect(process.env.MONGODB_URI ?? "").catch((error: Error) => console.error(error.message));
mongoose.connection.once("open", () => console.log("System connected to MongoDB Database"));

app.use(express.json());
app.use("/computerstore", customerRouter);
app.listen(port, () => console.log("Matias's computer store server is running on port -> " + port));
