/**
 * Punto de entrada de la aplicación Contacts Book en TypeScript.
 *
 * Para ejecutarla desde Visual Studio Code:
 * 1. Abrir la carpeta `codefortypescript`.
 * 2. Ejecutar `npm install` la primera vez.
 * 3. Presionar F5 o ejecutar `npm start`.
 *
 * El servidor abre automáticamente http://localhost:3000 en el navegador.
 */
import { exec } from "node:child_process";
import { AppContext } from "./controller/appContext.js";
import { WebServer } from "./controller/webServer.js";

function openBrowser(url: string): void {
  if ((process.env.APP_OPEN_BROWSER ?? "true").trim().toLowerCase() === "false") {
    return;
  }

  let command: string;
  if (process.platform === "win32") {
    command = `start "" "${url}"`;
  } else if (process.platform === "darwin") {
    command = `open "${url}"`;
  } else {
    command = `xdg-open "${url}"`;
  }
  exec(command, () => {
    // Si el navegador no se puede abrir, la URL sigue disponible en consola.
  });
}

async function main(): Promise<void> {
  const context = AppContext.getInstance();
  const webServer = new WebServer(context);
  const port = context.config.port;
  const url = `http://localhost:${port}`;

  const httpServer = webServer.start(port);

  httpServer.once("listening", () => {
    console.log("Contacts Book (TypeScript)");
    console.log(`Base de datos: ${context.config.databaseName}`);
    console.log(`Abre ${url} en el navegador.`);
    setTimeout(() => openBrowser(url), 400);
  });

  httpServer.on("error", (error: NodeJS.ErrnoException) => {
    if (error.code === "EADDRINUSE") {
      console.error(
        `El puerto ${port} ya está en uso. Cierra la otra aplicación o define otra variable PORT.`,
      );
    } else {
      console.error("No se pudo iniciar el servidor:", error.message);
    }
    process.exitCode = 1;
  });

  // La preparación también se reintenta al iniciar sesión si falla aquí.
  void context.initializeDatabase().catch((error: unknown) => {
    console.warn(
      "No se pudo preparar MongoDB al inicio; se reintentará al iniciar sesión.",
    );
    console.warn(error instanceof Error ? error.message : error);
  });

  let shuttingDown = false;
  const shutdown = async (): Promise<void> => {
    if (shuttingDown) {
      return;
    }
    shuttingDown = true;
    console.log("\nCerrando servidor...");
    httpServer.close();
    await context.close();
    process.exit(0);
  };

  process.on("SIGINT", () => {
    void shutdown();
  });
  process.on("SIGTERM", () => {
    void shutdown();
  });
}

void main();
