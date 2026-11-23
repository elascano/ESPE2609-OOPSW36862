const port = 3004;
const express = require("express");
const app = express();
const mongoose = require("mongoose");

mongoose.connect('mongodb+srv://alejandrobonilla2172006_db_user:k0qINzUHB6Csekfa@cluster0.kfddoo2.mongodb.net/oop?authSource=admin');

const db = mongoose.connection;

db.on("error", (error) => console.error(error));
db.once("open", () => console.log("System connected to MongoDb Database"));

app.use(express.json());

const customerRouter = require("./routes/customerRoutes");
app.use("/computerstore", customerRouter);

app.listen(port, () => console.log(`Angel Computers Store Server is ${port}`));