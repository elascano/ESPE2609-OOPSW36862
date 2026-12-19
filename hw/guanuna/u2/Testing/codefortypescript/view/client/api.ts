/**
 * Cliente HTTP de la interfaz: habla con la API del controlador.
 */
import { ValidationResult } from "../../model/validation.js";

export interface AuthenticatedUser {
  username: string;
  role: string;
  roleDisplayName: string;
}

interface RawLoginResponse {
  success?: boolean;
  message?: unknown;
  authenticationFailure?: unknown;
  validation?: unknown;
  user?: AuthenticatedUser | null;
}

export interface LoginResponse {
  success: boolean;
  message: string;
  authenticationFailure: boolean;
  validation: ValidationResult;
  user: AuthenticatedUser | null;
}

export async function login(
  username: string,
  password: string,
  role: string,
): Promise<LoginResponse> {
  const raw = await postJson<RawLoginResponse>("/api/login", {
    username,
    password,
    role,
  });

  return {
    success: raw.success === true,
    message: typeof raw.message === "string" ? raw.message : "No se pudo iniciar sesión.",
    authenticationFailure: raw.authenticationFailure === true,
    validation: ValidationResult.fromJSON(raw.validation),
    user: raw.user ?? null,
  };
}

export interface ContactPayload {
  idText: string;
  birthDateText: string;
  fullName: string;
  email: string;
  cellPhoneNumber: string;
  instagram: string;
  facebook: string;
  isKnown: boolean;
  type: string;
  gender: string;
  hobbies: string[];
  comments: string;
}

interface RawContactResponse {
  success?: boolean;
  message?: unknown;
  validation?: unknown;
}

export interface ContactResponse {
  success: boolean;
  message: string;
  validation: ValidationResult;
}

export async function saveContact(payload: ContactPayload): Promise<ContactResponse> {
  const raw = await postJson<RawContactResponse>("/api/contacts", payload);
  return {
    success: raw.success === true,
    message:
      typeof raw.message === "string"
        ? raw.message
        : "No se pudo guardar el contacto.",
    validation: ValidationResult.fromJSON(raw.validation),
  };
}

async function postJson<T>(url: string, body: unknown): Promise<T> {
  let response: Response;
  try {
    response = await fetch(url, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(body),
    });
  } catch {
    throw new Error("No se pudo conectar con el servidor local.");
  }

  const text = await response.text();
  let data: unknown = {};
  if (text) {
    try {
      data = JSON.parse(text);
    } catch {
      throw new Error("El servidor devolvió una respuesta inválida.");
    }
  }

  if (!response.ok) {
    const message =
      data !== null && typeof data === "object" && "message" in data
        ? String((data as { message: unknown }).message)
        : `Error HTTP ${response.status}`;
    throw new Error(message);
  }

  return data as T;
}
