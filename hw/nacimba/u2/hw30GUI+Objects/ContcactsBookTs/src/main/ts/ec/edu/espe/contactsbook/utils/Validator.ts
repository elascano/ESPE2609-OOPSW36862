/** Validation rules (no DOM). Every validate* function returns an error message,
 *  or null when the value is valid.   Author: Nacimba Mateo, Group5, @ESPE */

export const DATE_PATTERN = "dd/MM/yyyy";
export const MAX_AGE_YEARS = 120;

export type Result = string | null;

const ID = /^[1-9]\d{0,8}$/;
const FULL_NAME = /^\p{L}+(?:[ '\-]\p{L}+)+$/u; // letters only, at least 2 words
const EMAIL =
  /^[A-Za-z0-9]+(?:[._%+\-][A-Za-z0-9]+)*@[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*(?:\.[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*)*\.[A-Za-z]{2,}$/;
// Ecuadorian mobile number: 09 + 8 digits (change here if you need other countries)
const CELL_PHONE = /^09\d{8}$/;
const INSTAGRAM = /^@?[A-Za-z0-9._]{1,30}$/;
const FACEBOOK = /^[A-Za-z0-9.]{5,50}$/;
const DATE_SHAPE = /^(\d{2})\/(\d{2})\/(\d{4})$/;

const clean = (value: string | null | undefined): string => (value ?? "").trim();

export function validateId(value: string): Result {
  const v = clean(value);
  if (!v) return "Id: is required.";
  if (!ID.test(v)) return "Id: must be a positive whole number (1 to 9 digits, no leading zeros).";
  return null;
}

export function validateFullName(value: string): Result {
  const v = clean(value);
  if (!v) return "Full Name: is required.";
  if (v.length < 3 || v.length > 60) return "Full Name: must have between 3 and 60 characters.";
  if (!FULL_NAME.test(v))
    return "Full Name: enter at least name and surname, using only letters (single spaces, ' or - between words).";
  return null;
}

export function validateEmail(value: string): Result {
  const v = clean(value);
  if (!v) return "Email: is required.";
  if (v.length > 100) return "Email: must have at most 100 characters.";
  if (!EMAIL.test(v)) return "Email: invalid format (example: name@domain.com).";
  return null;
}

export function validateCellPhone(value: string): Result {
  const v = clean(value);
  if (!v) return "Cell Phone Number: is required.";
  if (!CELL_PHONE.test(v)) return "Cell Phone Number: must have 10 digits and start with 09 (example: 0991234567).";
  return null;
}

/** Optional field. */
export function validateInstagram(value: string): Result {
  const v = clean(value);
  if (!v) return null;
  if (!INSTAGRAM.test(v)) return "Instagram: use 1 to 30 letters, digits, dots or underscores (optional leading @).";
  return null;
}

/** Optional field. */
export function validateFacebook(value: string): Result {
  const v = clean(value);
  if (!v) return null;
  if (!FACEBOOK.test(v)) return "Facebook: use 5 to 50 letters, digits or dots.";
  return null;
}

function buildDate(day: number, month: number, year: number): Date {
  const d = new Date(2000, 0, 1);
  d.setFullYear(year, month - 1, day); // setFullYear keeps years < 100 as they are
  return d;
}

export function validateBirthDate(value: string): Result {
  const v = clean(value);
  if (!v) return `Birth Date: is required (${DATE_PATTERN}).`;
  const m = DATE_SHAPE.exec(v);
  if (!m) return `Birth Date: use the format ${DATE_PATTERN} (example: 25/12/2000).`;
  const day = Number(m[1]);
  const month = Number(m[2]);
  const year = Number(m[3]);
  const d = buildDate(day, month, year);
  if (d.getFullYear() !== year || d.getMonth() !== month - 1 || d.getDate() !== day)
    return "Birth Date: that date does not exist in the calendar.";
  const now = new Date();
  const today = new Date(now.getFullYear(), now.getMonth(), now.getDate());
  if (d > today) return "Birth Date: cannot be in the future.";
  const oldest = new Date(today.getFullYear() - MAX_AGE_YEARS, today.getMonth(), today.getDate());
  if (d < oldest) return `Birth Date: cannot be more than ${MAX_AGE_YEARS} years ago.`;
  return null;
}

/** Optional field. */
export function validateComments(value: string): Result {
  if (value.length > 200) return "Comments: maximum 200 characters.";
  return null;
}

/** Call only after validateBirthDate returned null. */
export function parseBirthDate(value: string): Date {
  const m = DATE_SHAPE.exec(clean(value));
  if (!m) throw new Error("Invalid birth date");
  return buildDate(Number(m[1]), Number(m[2]), Number(m[3]));
}

/** Rules for "text that is allowed while typing" (they accept partial values). */
export const InputRules = {
  id: (s: string) => /^(|[1-9]\d{0,8})$/.test(s),
  fullName: (s: string) => /^(?! )(?!.* {2})[\p{L} '\-]{0,60}$/u.test(s),
  email: (s: string) => /^[A-Za-z0-9._%+\-@]{0,100}$/.test(s),
  cellPhone: (s: string) => /^(|0|09\d{0,8})$/.test(s),
  instagram: (s: string) => /^@?[A-Za-z0-9._]{0,30}$/.test(s),
  facebook: (s: string) => /^[A-Za-z0-9.]{0,50}$/.test(s),
  birthDate: (s: string) => /^[0-9/]{0,10}$/.test(s),
  comments: (s: string) => s.length <= 200,
};
