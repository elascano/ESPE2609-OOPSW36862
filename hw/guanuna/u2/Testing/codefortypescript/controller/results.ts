/**
 * Resultados que devuelven los controladores a la vista.
 */
import { Contact } from "../model/contact.js";
import { User, UserRole, roleToDisplayName } from "../model/user.js";
import { ValidationResult } from "../model/validation.js";

export interface AuthenticatedUser {
  username: string;
  role: UserRole;
  roleDisplayName: string;
}

export interface LoginResult {
  success: boolean;
  user: AuthenticatedUser | null;
  message: string;
  validation: ValidationResult;
  authenticationFailure: boolean;
}

export function loginOk(user: User): LoginResult {
  return {
    success: true,
    user: {
      username: user.username,
      role: user.role,
      roleDisplayName: roleToDisplayName(user.role),
    },
    message: `Bienvenido, ${user.username}.`,
    validation: new ValidationResult(),
    authenticationFailure: false,
  };
}

export function loginInvalid(validation: ValidationResult): LoginResult {
  return {
    success: false,
    user: null,
    message: "Corrige los campos marcados en rojo.",
    validation,
    authenticationFailure: false,
  };
}

export function loginAuthFailed(): LoginResult {
  return {
    success: false,
    user: null,
    message: "Usuario o contraseña incorrectos.",
    validation: new ValidationResult(),
    authenticationFailure: true,
  };
}

export function loginRoleMismatch(): LoginResult {
  return {
    success: false,
    user: null,
    message: "El usuario no corresponde al tipo de usuario seleccionado.",
    validation: new ValidationResult(),
    authenticationFailure: true,
  };
}

export function loginError(message: string): LoginResult {
  return {
    success: false,
    user: null,
    message,
    validation: new ValidationResult(),
    authenticationFailure: false,
  };
}

export interface ContactSaveResult {
  success: boolean;
  message: string;
  validation: ValidationResult;
  contact: Contact | null;
}

export function contactSaveOk(contact: Contact): ContactSaveResult {
  return {
    success: true,
    message: "Contacto guardado correctamente en MongoDB.",
    validation: new ValidationResult(),
    contact,
  };
}

export function contactSaveInvalid(validation: ValidationResult): ContactSaveResult {
  return {
    success: false,
    message: "Corrige los campos marcados en rojo.",
    validation,
    contact: null,
  };
}

export function contactSaveError(message: string): ContactSaveResult {
  return {
    success: false,
    message,
    validation: new ValidationResult(),
    contact: null,
  };
}
