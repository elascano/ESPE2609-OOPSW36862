/**
 * Conversión y formato de fechas.
 *
 * Formatos aceptados para la fecha de nacimiento:
 * `dd/MM/yyyy`, `d/M/yyyy` y `yyyy-MM-dd`.
 */
const DISPLAY_REGEX = /^(\d{1,2})\/(\d{1,2})\/(\d{4})$/;
const ISO_REGEX = /^(\d{4})-(\d{1,2})-(\d{1,2})$/;

/** Devuelve la fecha o `null` si el texto no es una fecha válida. */
export function parseBirthDate(text: string | null | undefined): Date | null {
  if (text === null || text === undefined) {
    return null;
  }

  const value = text.trim();
  if (!value) {
    return null;
  }

  let day: number;
  let month: number;
  let year: number;

  const displayMatch = DISPLAY_REGEX.exec(value);
  if (displayMatch) {
    day = Number(displayMatch[1]);
    month = Number(displayMatch[2]);
    year = Number(displayMatch[3]);
  } else {
    const isoMatch = ISO_REGEX.exec(value);
    if (!isoMatch) {
      return null;
    }
    year = Number(isoMatch[1]);
    month = Number(isoMatch[2]);
    day = Number(isoMatch[3]);
  }

  const parsed = new Date(Date.UTC(year, month - 1, day));
  if (
    parsed.getUTCFullYear() !== year ||
    parsed.getUTCMonth() !== month - 1 ||
    parsed.getUTCDate() !== day
  ) {
    return null;
  }
  return parsed;
}

/** Formatea una fecha como `dd/MM/yyyy` para mostrarla en la interfaz. */
export function formatDate(value: Date | null | undefined): string {
  if (value === null || value === undefined || Number.isNaN(value.getTime())) {
    return "";
  }

  const day = String(value.getUTCDate()).padStart(2, "0");
  const month = String(value.getUTCMonth() + 1).padStart(2, "0");
  const year = String(value.getUTCFullYear());
  return `${day}/${month}/${year}`;
}
