/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
export type FieldName =
  | "id" | "fullName" | "email" | "cellPhoneNumber" | "instagram" | "facebook" | "birthDate";

interface FieldRule {
  allowedInput: RegExp; // what the user can type
  maxLength: number;
  isValid: (text: string) => boolean;
  message: string;
}

export const RULES: Record<FieldName, FieldRule> = {
  id: {
    allowedInput: /^[0-9]*$/,
    maxLength: 9,
    isValid: (text) => /^[0-9]{1,9}$/.test(text) && Number(text) > 0,
    message: "- id: only numbers greater than 0"
  },
  fullName: {
    allowedInput: /^[\p{L} ]*$/u,
    maxLength: 60,
    isValid: (text) => /^\p{L}{2,}( \p{L}{2,})+$/u.test(normalizeSpaces(text)),
    message: "- Full Name: name and last name, only letters"
  },
  email: {
    allowedInput: /^[A-Za-z0-9._%+@-]*$/,
    maxLength: 100,
    isValid: (text) =>
      /^[A-Za-z0-9_%+-]+(\.[A-Za-z0-9_%+-]+)*@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}$/.test(text),
    message: "- Email: invalid format (ex: user@espe.edu.ec)"
  },
  cellPhoneNumber: {
    allowedInput: /^[0-9]*$/,
    maxLength: 10,
    isValid: (text) => /^09[0-9]{8}$/.test(text),
    message: "- Cell Phone Number: 10 digits starting with 09"
  },
  instagram: {
    allowedInput: /^[A-Za-z0-9._]*$/,
    maxLength: 30,
    isValid: (text) => /^[A-Za-z0-9._]{0,30}$/.test(text),
    message: "- Instagram: only letters, numbers, '.' and '_'"
  },
  facebook: {
    allowedInput: /^[A-Za-z0-9.]*$/,
    maxLength: 50,
    isValid: (text) => /^([A-Za-z0-9.]{5,50})?$/.test(text),
    message: "- Facebook: at least 5 characters (letters, numbers and '.')"
  },
  birthDate: {
    allowedInput: /^[0-9/]*$/,
    maxLength: 10,
    isValid: isValidBirthDate,
    message: "- Birth Date: real date in format dd/MM/yyyy, not in the future"
  }
};

export function normalizeSpaces(text: string): string {
  return text.trim().replace(/\s+/g, " ");
}

function isValidBirthDate(text: string): boolean {
  const birthDate = parseDate(text);
  const today = new Date();
  return birthDate !== null && birthDate <= today && today.getFullYear() - birthDate.getFullYear() <= 120;
}

/** Returns null when the text is not a real date in format dd/MM/yyyy. */
export function parseDate(text: string): Date | null {
  const match = /^(\d{2})\/(\d{2})\/(\d{4})$/.exec(text);
  if (!match) {
    return null;
  }
  const [day, month, year] = match.slice(1).map(Number);
  const date = new Date(year, month - 1, day);
  // Date changes 31/02 to 03/03, so the parts are compared again
  const isReal = date.getFullYear() === year && date.getMonth() === month - 1 && date.getDate() === day;
  return isReal ? date : null;
}
