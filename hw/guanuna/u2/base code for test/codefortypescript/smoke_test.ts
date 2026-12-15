/**
 * Prueba rápida del backend sin abrir el navegador.
 *
 * Ejecutar desde la carpeta `codefortypescript`:
 *
 *     npm run smoke
 *
 * Crea y elimina un contacto temporal en la base `contactsbook_typescript`.
 */
import assert from "node:assert/strict";
import { AppContext } from "./controller/appContext.js";
import { Contact } from "./model/contact.js";
import { ContactValidator } from "./model/validation.js";
import { parseBirthDate } from "./utils/dateUtils.js";
import { Pbkdf2PasswordEncryptor } from "./utils/security.js";

const TEST_ID = 9_000_001;

async function main(): Promise<void> {
  const encryptor = new Pbkdf2PasswordEncryptor();
  const passwordHash = encryptor.encrypt("1234");
  assert.ok(encryptor.matches("1234", passwordHash));
  assert.ok(!encryptor.matches("otra", passwordHash));
  assert.ok(passwordHash.startsWith("pbkdf2_sha256$"));
  console.log("Hash PBKDF2: OK");

  const validator = new ContactValidator();
  assert.notEqual(validator.validateEmail("correo-sin-arroba"), null);
  assert.equal(validator.validateEmail("nombre@dominio.com"), null);
  assert.notEqual(validator.validateBirthDate("31/02/2020"), null);
  assert.equal(validator.validateBirthDate("15/05/2004"), null);
  console.log("Validaciones: OK");

  const context = AppContext.getInstance();

  try {
    await context.initializeDatabase();

    const login = await context.authController.login("admin", "1234", "Manager");
    assert.ok(login.success, login.message);
    console.log(`Login admin: OK (${login.message})`);

    const badLogin = await context.authController.login("admin", "incorrecta", "Manager");
    assert.ok(!badLogin.success && badLogin.authenticationFailure);
    console.log("Login incorrecto rechazado: OK");

    const contacts = context.connection.database.collection(
      context.config.contactsCollection,
    );
    await contacts.deleteOne({ id: TEST_ID });

    const birthDate = parseBirthDate("15/05/2004");
    assert.notEqual(birthDate, null);

    const contact: Contact = {
      id: TEST_ID,
      fullName: "Prueba TypeScript",
      email: "typescript@example.com",
      cellPhoneNumber: "0987654321",
      instagram: "@typescript",
      facebook: "typescript.test",
      isKnown: true,
      type: "Friend",
      gender: "M",
      hobbies: ["Reading"],
      birthDate,
      comments: "Prueba automatica",
    };

    const saved = await context.contactController.save(
      contact,
      "15/05/2004",
      String(TEST_ID),
    );
    assert.ok(saved.success, saved.message);
    console.log(`Guardado en MongoDB: OK (${saved.message})`);

    const duplicated = await context.contactController.save(
      contact,
      "15/05/2004",
      String(TEST_ID),
    );
    assert.ok(!duplicated.success);
    assert.ok(duplicated.validation.hasError(ContactValidator.ID));
    console.log("ID duplicado rechazado: OK");

    const document = await contacts.findOne({ id: TEST_ID });
    assert.notEqual(document, null);
    assert.equal(document?.fullName, "Prueba TypeScript");
    assert.equal(document?.email, "typescript@example.com");
    assert.ok(document?.birthDate instanceof Date);
    console.log("Documento verificado en MongoDB: OK");

    const users = context.connection.database.collection(context.config.usersCollection);
    const userDocument = await users.findOne({ username: "admin" });
    assert.notEqual(userDocument, null);
    assert.notEqual(userDocument?.passwordHash, "1234");
    assert.ok(String(userDocument?.passwordHash).startsWith("pbkdf2_sha256$"));
    console.log("Usuario admin con contrasena hasheada: OK");

    await contacts.deleteOne({ id: TEST_ID });
    console.log("Contacto temporal eliminado: OK");
  } finally {
    await context.close();
  }
}

main().catch((error: unknown) => {
  console.error(error);
  process.exitCode = 1;
});
