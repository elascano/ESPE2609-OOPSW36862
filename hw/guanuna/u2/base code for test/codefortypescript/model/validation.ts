/**
 * Reglas de validación de contactos y usuarios.
 *
 * Cada método `validateXxx` devuelve `null` cuando el valor es correcto o un
 * mensaje de error cuando no lo es. Así la vista (navegador) y el servidor
 * reutilizan exactamente las mismas reglas para validar.
 */
import { Contact } from "./contact.js";
import { UserRole, roleFromDisplayName } from "./user.js";
import { formatDate, parseBirthDate } from "../utils/dateUtils.js";

export class ValidationResult {
  /** Errores de validación asociados al nombre de cada campo. */
  readonly errors: Record<string, string> = {};

  addError(field: string, message: string): void {
    this.errors[field] = message;
  }

  getMessage(field: string): string | null {
    return this.errors[field] ?? null;
  }

  hasError(field: string): boolean {
    return field in this.errors;
  }

  isValid(): boolean {
    return Object.keys(this.errors).length === 0;
  }

  getErrors(): Record<string, string> {
    return { ...this.errors };
  }

  getSummary(): string {
    return Object.values(this.errors)
      .map((message) => `- ${message}`)
      .join("\n");
  }

  /** Reconstruye el resultado que llegó serializado en una respuesta JSON. */
  static fromJSON(value: unknown): ValidationResult {
    const result = new ValidationResult();
    if (value && typeof value === "object") {
      const errors = (value as { errors?: unknown }).errors;
      if (errors && typeof errors === "object") {
        for (const [field, message] of Object.entries(errors as Record<string, unknown>)) {
          result.addError(field, String(message));
        }
      }
    }
    return result;
  }
}

export class ContactValidator {
  static readonly ID = "id";
  static readonly FULL_NAME = "fullName";
  static readonly EMAIL = "email";
  static readonly CELL_PHONE = "cellPhoneNumber";
  static readonly INSTAGRAM = "instagram";
  static readonly FACEBOOK = "facebook";
  static readonly TYPE = "type";
  static readonly GENDER = "gender";
  static readonly HOBBIES = "hobbies";
  static readonly BIRTH_DATE = "birthDate";
  static readonly COMMENTS = "comments";

  static readonly CONTACT_TYPES = new Set([
    "Friend",
    "Family",
    "Job Mate",
    "Gym Mate",
    "Highschool",
  ]);
  static readonly MAX_ID = 9_999_999;
  static readonly MAX_NAME_LENGTH = 80;
  static readonly MAX_COMMENTS_LENGTH = 500;
  static readonly MAX_AGE = 120;

  private static readonly EMAIL_PATTERN =
    /^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/;
  private static readonly PHONE_PATTERN = /^\+?\d{7,15}$/;
  private static readonly INSTAGRAM_PATTERN = /^[A-Za-z0-9._]{1,30}$/;
  private static readonly FACEBOOK_HANDLE_PATTERN = /^[A-Za-z0-9._-]{2,50}$/;
  private static readonly FACEBOOK_URL_PATTERN =
    /^(https?:\/\/)?(www\.)?(facebook|fb)\.com\/[A-Za-z0-9._\-/?=]+$/i;

  validate(
    contact: Contact | null,
    birthDateText?: string | null,
    idText?: string | null,
  ): ValidationResult {
    const result = new ValidationResult();

    if (contact === null) {
      result.addError("contact", "El contacto no puede estar vacío.");
      return result;
    }

    if (idText !== undefined && idText !== null) {
      this.add(result, ContactValidator.ID, this.validateIdText(idText));
    } else {
      this.add(result, ContactValidator.ID, this.validateId(contact.id));
    }

    this.add(result, ContactValidator.FULL_NAME, this.validateFullName(contact.fullName));
    this.add(result, ContactValidator.EMAIL, this.validateEmail(contact.email));
    this.add(result, ContactValidator.CELL_PHONE, this.validateCellPhone(contact.cellPhoneNumber));
    this.add(result, ContactValidator.INSTAGRAM, this.validateInstagram(contact.instagram));
    this.add(result, ContactValidator.FACEBOOK, this.validateFacebook(contact.facebook));
    this.add(result, ContactValidator.TYPE, this.validateType(contact.type));
    this.add(result, ContactValidator.GENDER, this.validateGender(contact.gender));
    this.add(result, ContactValidator.HOBBIES, this.validateHobbies(contact.hobbies));

    const dateText =
      birthDateText !== undefined && birthDateText !== null
        ? birthDateText
        : formatDate(contact.birthDate);
    this.add(result, ContactValidator.BIRTH_DATE, this.validateBirthDate(dateText));

    this.add(result, ContactValidator.COMMENTS, this.validateComments(contact.comments));
    return result;
  }

  validateIdText(text: string | null | undefined): string | null {
    if (text === null || text === undefined || !text.trim()) {
      return "El ID es obligatorio.";
    }

    const value = text.trim();
    if (!/^\d+$/.test(value)) {
      return "El ID debe contener solo números.";
    }

    const number = Number(value);
    if (!Number.isSafeInteger(number) || number > 2_147_483_647) {
      return "El ID está fuera del rango permitido.";
    }
    return this.validateId(number);
  }

  validateId(contactId: number): string | null {
    if (!Number.isInteger(contactId) || contactId <= 0) {
      return "El ID debe ser mayor que cero.";
    }
    if (contactId > ContactValidator.MAX_ID) {
      return `El ID no puede superar ${ContactValidator.MAX_ID}.`;
    }
    return null;
  }

  validateFullName(fullName: string | null | undefined): string | null {
    if (fullName === null || fullName === undefined || !fullName.trim()) {
      return "El nombre completo es obligatorio.";
    }

    const value = fullName.trim();
    if (value.length < 3) {
      return "El nombre completo debe tener al menos 3 caracteres.";
    }
    if (value.length > ContactValidator.MAX_NAME_LENGTH) {
      return `El nombre completo no puede superar ${ContactValidator.MAX_NAME_LENGTH} caracteres.`;
    }

    const characters = [...value];
    if (!this.isLetter(characters[0])) {
      return "El nombre solo puede contener letras, espacios, puntos, apóstrofes y guiones.";
    }

    const allowedPunctuation = new Set([" ", ".", "'", "-"]);
    for (const character of characters) {
      if (!this.isLetter(character) && !allowedPunctuation.has(character)) {
        return "El nombre solo puede contener letras, espacios, puntos, apóstrofes y guiones.";
      }
    }
    return null;
  }

  validateEmail(email: string | null | undefined): string | null {
    if (email === null || email === undefined || !email.trim()) {
      return "El correo electrónico es obligatorio.";
    }

    const value = email.trim();
    if (value.length > 100) {
      return "El correo no puede superar 100 caracteres.";
    }
    if (value.includes("..") || !ContactValidator.EMAIL_PATTERN.test(value)) {
      return "Ingresa un correo válido, por ejemplo nombre@dominio.com.";
    }
    return null;
  }

  validateCellPhone(cellPhone: string | null | undefined): string | null {
    if (cellPhone === null || cellPhone === undefined || !cellPhone.trim()) {
      return "El número de celular es obligatorio.";
    }

    if (!ContactValidator.PHONE_PATTERN.test(cellPhone.trim())) {
      return "El celular debe tener entre 7 y 15 dígitos (puede iniciar con +).";
    }
    return null;
  }

  validateInstagram(instagram: string | null | undefined): string | null {
    if (instagram === null || instagram === undefined || !instagram.trim()) {
      return null;
    }

    let value = instagram.trim();
    if (value.startsWith("@")) {
      value = value.slice(1);
    }
    if (!ContactValidator.INSTAGRAM_PATTERN.test(value)) {
      return "El usuario de Instagram debe tener entre 1 y 30 caracteres válidos.";
    }
    return null;
  }

  validateFacebook(facebook: string | null | undefined): string | null {
    if (facebook === null || facebook === undefined || !facebook.trim()) {
      return null;
    }

    const value = facebook.trim();
    if (
      ContactValidator.FACEBOOK_URL_PATTERN.test(value) ||
      ContactValidator.FACEBOOK_HANDLE_PATTERN.test(value)
    ) {
      return null;
    }
    return "Ingresa un usuario o una URL válida de Facebook.";
  }

  validateType(contactType: string | null | undefined): string | null {
    if (contactType === null || contactType === undefined || !contactType.trim()) {
      return "Selecciona un tipo de contacto.";
    }
    if (!ContactValidator.CONTACT_TYPES.has(contactType.trim())) {
      return "El tipo de contacto seleccionado no es válido.";
    }
    return null;
  }

  validateGender(gender: string | null | undefined): string | null {
    if (gender !== "M" && gender !== "F") {
      return "Selecciona un género válido.";
    }
    return null;
  }

  validateHobbies(hobbies: string[] | null | undefined): string | null {
    if (hobbies === null || hobbies === undefined || !Array.isArray(hobbies)) {
      return "La lista de pasatiempos no es válida.";
    }
    if (hobbies.length > 20) {
      return "No puedes seleccionar más de 20 pasatiempos.";
    }
    return null;
  }

  validateBirthDate(text: string | null | undefined): string | null {
    if (text === null || text === undefined || !text.trim()) {
      return "La fecha de nacimiento es obligatoria (dd/MM/yyyy).";
    }

    const parsed = parseBirthDate(text);
    if (parsed === null) {
      return "La fecha debe tener el formato dd/MM/yyyy y ser real.";
    }

    const today = new Date();
    const todayYear = today.getFullYear();
    const todayMonth = today.getMonth();
    const todayDay = today.getDate();

    const candidate = Date.UTC(
      parsed.getUTCFullYear(),
      parsed.getUTCMonth(),
      parsed.getUTCDate(),
    );
    if (candidate > Date.UTC(todayYear, todayMonth, todayDay)) {
      return "La fecha de nacimiento no puede estar en el futuro.";
    }
    if (parsed.getUTCFullYear() < 1900) {
      return "La fecha de nacimiento no puede ser anterior a 1900.";
    }

    let age = todayYear - parsed.getUTCFullYear();
    if (
      todayMonth < parsed.getUTCMonth() ||
      (todayMonth === parsed.getUTCMonth() && todayDay < parsed.getUTCDate())
    ) {
      age -= 1;
    }
    if (age > ContactValidator.MAX_AGE) {
      return `La fecha de nacimiento no puede superar los ${ContactValidator.MAX_AGE} años.`;
    }
    return null;
  }

  validateComments(comments: string | null | undefined): string | null {
    if (comments === null || comments === undefined) {
      return null;
    }
    if (comments.length > ContactValidator.MAX_COMMENTS_LENGTH) {
      return `Los comentarios no pueden superar ${ContactValidator.MAX_COMMENTS_LENGTH} caracteres.`;
    }
    return null;
  }

  private isLetter(character: string | undefined): boolean {
    return character !== undefined && /\p{L}/u.test(character);
  }

  private add(result: ValidationResult, field: string, error: string | null): void {
    if (error !== null) {
      result.addError(field, error);
    }
  }
}

export class UserValidator {
  static readonly USERNAME = "username";
  static readonly PASSWORD = "password";
  static readonly ROLE = "role";

  private static readonly USERNAME_PATTERN = /^[A-Za-z0-9._-]{3,30}$/;
  private static readonly PASSWORD_PATTERN = /^(?=.*[A-Za-z])(?=.*\d).{8,128}$/;

  validate(
    username: string | null | undefined,
    password: string | null | undefined,
    roleDisplayName: string | null | undefined,
  ): ValidationResult {
    const result = new ValidationResult();
    this.add(result, UserValidator.USERNAME, this.validateUsername(username));
    this.add(result, UserValidator.PASSWORD, this.validateLoginPassword(password));
    this.add(result, UserValidator.ROLE, this.validateRole(roleDisplayName));
    return result;
  }

  validateUsername(username: string | null | undefined): string | null {
    if (username === null || username === undefined || !username.trim()) {
      return "El usuario es obligatorio.";
    }
    if (!UserValidator.USERNAME_PATTERN.test(username.trim())) {
      return "El usuario debe tener de 3 a 30 caracteres: letras, números, punto, guion o guion bajo.";
    }
    return null;
  }

  validateLoginPassword(password: string | null | undefined): string | null {
    if (password === null || password === undefined || password === "") {
      return "La contraseña es obligatoria.";
    }
    if (password.length > 128) {
      return "La contraseña no puede superar 128 caracteres.";
    }
    return null;
  }

  validateNewPassword(password: string | null | undefined): string | null {
    if (password === null || password === undefined || password === "") {
      return "La contraseña es obligatoria.";
    }
    if (!UserValidator.PASSWORD_PATTERN.test(password)) {
      return "La contraseña debe tener al menos 8 caracteres, una letra y un número.";
    }
    return null;
  }

  validateRole(roleDisplayName: string | null | undefined): string | null {
    if (roleFromDisplayName(roleDisplayName) === null) {
      return "Selecciona un tipo de usuario válido.";
    }
    return null;
  }

  private add(result: ValidationResult, field: string, error: string | null): void {
    if (error !== null) {
      result.addError(field, error);
    }
  }
}

/** Roles que la interfaz muestra en el combo de login. */
export const LOGIN_ROLES: ReadonlyArray<{ value: UserRole; label: string }> = [
  { value: UserRole.MANAGER, label: "Manager" },
  { value: UserRole.FRIEND, label: "Friends" },
];
