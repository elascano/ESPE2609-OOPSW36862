/**
 * Controlador de inicio de sesión.
 */
import { DatabaseBootstrap } from "./databaseBootstrap.js";
import {
  LoginResult,
  loginAuthFailed,
  loginError,
  loginInvalid,
  loginOk,
  loginRoleMismatch,
} from "./results.js";
import { DataAccessException, UserRepository } from "../model/repositories.js";
import { roleFromDisplayName } from "../model/user.js";
import { UserValidator } from "../model/validation.js";
import { Pbkdf2PasswordEncryptor } from "../utils/security.js";

export class AuthController {
  constructor(
    private readonly userRepository: UserRepository,
    private readonly passwordEncryptor: Pbkdf2PasswordEncryptor,
    private readonly userValidator: UserValidator,
    private readonly databaseBootstrap: DatabaseBootstrap,
  ) {}

  async login(
    username: string,
    password: string,
    roleDisplayName: string,
  ): Promise<LoginResult> {
    const validation = this.userValidator.validate(username, password, roleDisplayName);
    if (!validation.isValid()) {
      return loginInvalid(validation);
    }

    try {
      await this.databaseBootstrap.ensureReady();

      const normalizedUsername = username.trim().toLowerCase();
      const user = await this.userRepository.findByUsername(normalizedUsername);
      if (user === null || !user.active) {
        return loginAuthFailed();
      }

      if (!this.passwordEncryptor.matches(password, user.passwordHash)) {
        return loginAuthFailed();
      }

      const selectedRole = roleFromDisplayName(roleDisplayName);
      if (selectedRole === null || selectedRole !== user.role) {
        return loginRoleMismatch();
      }

      return loginOk(user);
    } catch (error) {
      if (error instanceof DataAccessException) {
        return loginError(
          "No se pudo conectar con MongoDB. Revisa tu conexión a Internet.",
        );
      }
      throw error;
    }
  }
}
