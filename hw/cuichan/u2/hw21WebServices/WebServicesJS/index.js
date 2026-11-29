// Leslye's Computer Store
const port = 3008;
const express = require("express");
const app = express();
const mongoose = require("mongoose");

mongoose.connect(
"mongodb+srv://CamiLess:Camila123@cluster0.sonwsbo.mongodb.net/OOP"
);

const db = mongoose.connection;
db.on("error", (error) => console.error(error));
db.once("open", () =>
  console.log("Leslye's Computer Store connected to MongoDB Database")
);

app.use(express.json());

app.get("/", (req, res) => {
  res.json({ project: "WebServicesJS", owner: "Leslye", port });
});

const customerRouter = require("./routes/customerRoutes");
app.use("/computerstore", customerRouter);

app.listen(port, () =>
  console.log(`Leslye Cuichan's Computer Store running on port ${port}`)
);