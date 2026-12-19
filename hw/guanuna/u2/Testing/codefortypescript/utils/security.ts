/**
 * Protección de contraseñas con PBKDF2-HMAC-SHA256.
 *
 * El formato guardado en MongoDB es el mismo que usan los proyectos Java y
 * Python:
 *
 *     pbkdf2_sha256$iteraciones$salBase64$hashBase64
 *
 * La contraseña nunca se guarda en texto plano y no se puede desencriptar:
 * solo se compara el hash calculado con el hash almacenado.
 */
import { pbkdf2Sync, randomBytes, timingSafeEqual } from "node:crypto";

const PREFIX = "pbkdf2_sha256";
const ITERATIONS = 210_000;
const KEY_LENGTH = 32;
const SALT_LENGTH = 16;

export class Pbkdf2PasswordEncryptor {
  /** Genera el hash PBKDF2 con una sal aleatoria nueva. */
  encrypt(plainPassword: string): string {
    if (!plainPassword) {
      throw new Error("La contraseña no puede estar vacía.");
    }

    const salt = randomBytes(SALT_LENGTH);
    const derived = pbkdf2Sync(plainPassword, salt, ITERATIONS, KEY_LENGTH, "sha256");
    return [
      PREFIX,
      String(ITERATIONS),
      salt.toString("base64"),
      derived.toString("base64"),
    ].join("$");
  }

  /** Compara una contraseña con el hash guardado en MongoDB. */
  matches(plainPassword: string, encryptedPassword: string): boolean {
    if (!plainPassword || !encryptedPassword) {
      return false;
    }

    const parts = encryptedPassword.split("$");
    if (parts.length !== 4 || parts[0] !== PREFIX) {
      return false;
    }

    const iterations = Number(parts[1]);
    if (!Number.isInteger(iterations) || iterations <= 0) {
      return false;
    }

    let salt: Buffer;
    let expectedHash: Buffer;
    try {
      salt = Buffer.from(parts[2], "base64");
      expectedHash = Buffer.from(parts[3], "base64");
    } catch {
      return false;
    }

    if (salt.length === 0 || expectedHash.length === 0) {
      return false;
    }

    const actualHash = pbkdf2Sync(
      plainPassword,
      salt,
      iterations,
      expectedHash.length,
      "sha256",
    );
    return actualHash.length === expectedHash.length && timingSafeEqual(expectedHash, actualHash);
  }
}
