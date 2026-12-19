/**
 * Preparación inicial de la base de datos.
 *
 * Crea los índices y los usuarios iniciales la primera vez que se usa la
 * aplicación. Las contraseñas se guardan con PBKDF2, nunca en texto plano.
 */
import type { Db } from "mongodb";
import {
  DataAccessException,
  MongoConnection,
  UserRepository,
} from "../model/repositories.js";
import { User, UserRole } from "../model/user.js";
import { AppConfig } from "../utils/config.js";
import { Pbkdf2PasswordEncryptor } from "../utils/security.js";

export class DatabaseBootstrap {
  private readyPromise: Promise<void> | null = null;

  constructor(
    private readonly connection: MongoConnection,
    private readonly userRepository: UserRepository,
    private readonly passwordEncryptor: Pbkdf2PasswordEncryptor,
    private readonly config: AppConfig,
  ) {}

  /** Prepara índices y usuarios solo una vez; los llamados simultáneos esperan. */
  ensureReady(): Promise<void> {
    if (this.readyPromise === null) {
      this.readyPromise = this.prepare().catch((error: unknown) => {
        this.readyPromise = null;
        throw error;
      });
    }
    return this.readyPromise;
  }

  private async prepare(): Promise<void> {
    await this.createIndexes();
    await this.seedInitialUsers();
  }

  private get database(): Db {
    return this.connection.database;
  }

  private async createIndexes(): Promise<void> {
    try {
      await this.database
        .collection(this.config.usersCollection)
        .createIndex({ username: 1 }, { unique: true, name: "ux_users_username" });
      await this.database
        .collection(this.config.contactsCollection)
        .createIndex({ id: 1 }, { unique: true, name: "ux_contacts_id" });
    } catch (error) {
      console.warn("No se pudieron crear todos los índices de MongoDB:", error);
    }
  }

  private async seedInitialUsers(): Promise<void> {
    if (!this.config.seedEnabled) {
      return;
    }

    try {
      if ((await this.userRepository.count()) > 0) {
        return;
      }

      await this.seedUser(
        this.config.seedManagerUsername,
        this.config.seedManagerPassword,
        UserRole.MANAGER,
      );
      await this.seedUser(
        this.config.seedFriendUsername,
        this.config.seedFriendPassword,
        UserRole.FRIEND,
      );
      console.log("Usuarios iniciales creados en MongoDB.");
    } catch (error) {
      if (error instanceof DataAccessException) {
        throw new DataAccessException("No se pudieron preparar los usuarios iniciales.", {
          cause: error,
        });
      }
      throw error;
    }
  }

  private async seedUser(
    username: string,
    plainPassword: string,
    role: UserRole,
  ): Promise<void> {
    const normalizedUsername = username.trim().toLowerCase();
    if (await this.userRepository.existsByUsername(normalizedUsername)) {
      return;
    }

    const user: User = {
      username: normalizedUsername,
      passwordHash: this.passwordEncryptor.encrypt(plainPassword),
      role,
      active: true,
      createdAt: new Date(),
    };
    await this.userRepository.save(user);
    console.log(`Usuario inicial creado: ${normalizedUsername}`);
  }
}
