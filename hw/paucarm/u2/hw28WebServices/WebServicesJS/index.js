/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
require("dotenv").config();
const express = require("express");
const mongoose = require("mongoose");
const customerRouter = require("./routes/customerRoutes");

const port = 3018;
const app = express();

mongoose.connect(process.env.MONGODB_URI).catch((error) => console.error(error.message));
mongoose.connection.once("open", () => console.log("System connected to MongoDB Database"));

app.use(express.json());
app.use("/computerstore", customerRouter);
app.listen(port, () => console.log("Matias's computer store server is running on port -> " + port));
