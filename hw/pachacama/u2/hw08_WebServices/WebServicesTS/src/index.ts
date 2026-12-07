import "dotenv/config";
import express from "express";
import { connectDatabase } from "./config/database";
import customerRouter from "./routes/customerRoutes";

/**
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
const port = 3016;
const app = express();

app.use(express.json());
app.get("/", (req, res) => {
    res.send("Welcome to Andres Computers Store web service (TypeScript)");
});
app.use("/computerstore", customerRouter);

connectDatabase()
    .then(() => {
        app.listen(port, () => console.log(`Andres Computers Store Server is running on port -> ${port}`));
    })
    .catch((error: Error) => {
        console.error("Could not connect to MongoDB:", error.message);
        process.exit(1);
    });
