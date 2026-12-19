/**
 * Entidad de dominio que representa un contacto.
 *
 * No conoce Express ni MongoDB. La conversión a documento se hace en el
 * repositorio.
 */
import { formatDate } from "../utils/dateUtils.js";

export interface Contact {
  id: number;
  fullName: string;
  email: string;
  cellPhoneNumber: string;
  instagram: string;
  facebook: string;
  isKnown: boolean;
  type: string;
  gender: string;
  hobbies: string[];
  birthDate: Date | null;
  comments: string;
}

/** Texto legible para mostrar después de guardar. */
export function contactToDisplayText(contact: Contact): string {
  return [
    "Detalle del contacto:",
    ` - ID: ${contact.id}`,
    ` - Nombre completo: ${contact.fullName}`,
    ` - Correo: ${contact.email}`,
    ` - Celular: ${contact.cellPhoneNumber}`,
    ` - Instagram: ${contact.instagram}`,
    ` - Facebook: ${contact.facebook}`,
    ` - Conocido: ${contact.isKnown ? "Si" : "No"}`,
    ` - Tipo: ${contact.type}`,
    ` - Genero: ${contact.gender}`,
    ` - Pasatiempos: ${contact.hobbies.join(", ")}`,
    ` - Fecha de nacimiento: ${formatDate(contact.birthDate)}`,
    ` - Comentarios: ${contact.comments}`,
  ].join("\n");
}
