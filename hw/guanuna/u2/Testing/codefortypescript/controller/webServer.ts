/**
 * Servidor web local: sirve la interfaz y expone la API del controlador.
 */
import express, { Express, NextFunction, Request, Response } from "express";
import type { Server } from "node:http";
import path from "node:path";
import { AppContext } from "./appContext.js";
import { Contact } from "../model/contact.js";
import { parseBirthDate } from "../utils/dateUtils.js";

const MAX_BODY = "100kb";

function asString(value: unknown): string {
  if (typeof value === "string") {
    return value;
  }
  if (value === null || value === undefined) {
    return "";
  }
  return String(value);
}

function internalError(res: Response, error: unknown): void {
  console.error("Error interno:", error);
  res.status(500).json({
    success: false,
    message: "Error interno del servidor.",
    validation: { errors: {} },
    authenticationFailure: false,
  });
}

export class WebServer {
  constructor(private readonly context: AppContext) {}

  createApp(): Express {
    const app = express();
    app.disable("x-powered-by");
    app.use(express.json({ limit: MAX_BODY }));

    const publicDir = path.join(__dirname, "..", "..", "view", "public");
    app.use(express.static(publicDir));

    app.get("/api/health", (_req: Request, res: Response) => {
      res.json({ status: "ok" });
    });

    app.post("/api/login", async (req: Request, res: Response) => {
      try {
        const body = (req.body ?? {}) as Record<string, unknown>;
        const result = await this.context.authController.login(
          asString(body.username),
          asString(body.password),
          asString(body.role),
        );
        res.json(result);
      } catch (error) {
        internalError(res, error);
      }
    });

    app.post("/api/contacts", async (req: Request, res: Response) => {
      try {
        const body = (req.body ?? {}) as Record<string, unknown>;
        const idText = asString(body.idText ?? body.id).trim();
        const birthDateText = asString(body.birthDateText).trim();

        const contact: Contact = {
          id: /^\d+$/.test(idText) ? Number(idText) : 0,
          fullName: asString(body.fullName).trim(),
          email: asString(body.email).trim(),
          cellPhoneNumber: asString(body.cellPhoneNumber).trim(),
          instagram: asString(body.instagram).trim(),
          facebook: asString(body.facebook).trim(),
          isKnown: body.isKnown === true || body.isKnown === "true",
          type: asString(body.type),
          gender: asString(body.gender),
          hobbies: Array.isArray(body.hobbies) ? body.hobbies.map(asString) : [],
          birthDate: parseBirthDate(birthDateText),
          comments: asString(body.comments),
        };

        const result = await this.context.contactController.save(
          contact,
          birthDateText,
          idText,
        );
        res.json(result);
      } catch (error) {
        internalError(res, error);
      }
    });

    app.use("/api", (_req: Request, res: Response) => {
      res.status(404).json({ message: "Recurso no encontrado." });
    });

    app.use((error: unknown, _req: Request, res: Response, _next: NextFunction) => {
      if (error instanceof SyntaxError) {
        res.status(400).json({ message: "El cuerpo de la solicitud no es JSON válido." });
        return;
      }
      internalError(res, error);
    });

    return app;
  }

  start(port: number): Server {
    const app = this.createApp();
    return app.listen(port);
  }
}
