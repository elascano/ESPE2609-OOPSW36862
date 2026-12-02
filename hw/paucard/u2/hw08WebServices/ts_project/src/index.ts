// Equivalente a routes/Index.java (punto de entrada)
import express from "express";
import { checkConnection } from "./models/customer";
import { register } from "./routes/customerRoutes";

async function main(): Promise<void> {
  await checkConnection();
  console.log("Connected to MongoDB");

  const app = express();

  register(app);

  app.listen(3001, () => {
    console.log("TypeScript Server running on port 3001");
  });
}

main().catch((err) => {
  console.error("Error al iniciar el servidor:", err);
  process.exit(1);
});
