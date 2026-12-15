/**
 * Entidades de usuario y roles del sistema.
 */
export enum UserRole {
  MANAGER = "MANAGER",
  FRIEND = "FRIEND",
}

/** Convierte el rol interno al texto que se muestra en la interfaz. */
export function roleToDisplayName(role: UserRole): string {
  return role === UserRole.MANAGER ? "Manager" : "Friends";
}

/** Convierte el texto del combo de login al rol interno. */
export function roleFromDisplayName(displayName: string | null | undefined): UserRole | null {
  if (displayName === null || displayName === undefined) {
    return null;
  }

  const normalized = displayName.trim().toLowerCase();
  if (normalized === "manager") {
    return UserRole.MANAGER;
  }
  if (normalized === "friends" || normalized === "friend") {
    return UserRole.FRIEND;
  }
  return null;
}

/** Convierte el nombre guardado en MongoDB (MANAGER/FRIEND) al rol interno. */
export function roleFromName(name: string | null | undefined): UserRole | null {
  if (name === "MANAGER") {
    return UserRole.MANAGER;
  }
  if (name === "FRIEND") {
    return UserRole.FRIEND;
  }
  return null;
}

/**
 * Usuario almacenado en MongoDB.
 *
 * `passwordHash` siempre contiene el valor PBKDF2, nunca la contraseña en
 * texto plano.
 */
export interface User {
  username: string;
  passwordHash: string;
  role: UserRole;
  active: boolean;
  createdAt: Date;
}
