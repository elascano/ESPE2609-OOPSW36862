/**
 * Composición de dependencias de la aplicación.
 */
import { AuthController } from "./authController.js";
import { ContactController } from "./contactController.js";
import { DatabaseBootstrap } from "./databaseBootstrap.js";
import {
  ContactRepository,
  MongoConnection,
  UserRepository,
} from "../model/repositories.js";
import { ContactValidator, UserValidator } from "../model/validation.js";
import { AppConfig } from "../utils/config.js";
import { Pbkdf2PasswordEncryptor } from "../utils/security.js";

export class AppContext {
  private static instance: AppContext | null = null;

  readonly config: AppConfig;
  readonly connection: MongoConnection;
  readonly userRepository: UserRepository;
  readonly contactRepository: ContactRepository;
  readonly passwordEncryptor: Pbkdf2PasswordEncryptor;
  readonly userValidator: UserValidator;
  readonly contactValidator: ContactValidator;
  readonly databaseBootstrap: DatabaseBootstrap;
  readonly authController: AuthController;
  readonly contactController: ContactController;

  static getInstance(): AppContext {
    if (AppContext.instance === null) {
      AppContext.instance = new AppContext();
    }
    return AppContext.instance;
  }

  private constructor() {
    this.config = new AppConfig();
    this.connection = new MongoConnection(
      this.config.mongoUri,
      this.config.databaseName,
    );
    this.userRepository = new UserRepository(
      this.connection.database,
      this.config.usersCollection,
    );
    this.contactRepository = new ContactRepository(
      this.connection.database,
      this.config.contactsCollection,
    );
    this.passwordEncryptor = new Pbkdf2PasswordEncryptor();
    this.userValidator = new UserValidator();
    this.contactValidator = new ContactValidator();

    this.databaseBootstrap = new DatabaseBootstrap(
      this.connection,
      this.userRepository,
      this.passwordEncryptor,
      this.config,
    );
    this.authController = new AuthController(
      this.userRepository,
      this.passwordEncryptor,
      this.userValidator,
      this.databaseBootstrap,
    );
    this.contactController = new ContactController(
      this.contactRepository,
      this.contactValidator,
      this.databaseBootstrap,
    );
  }

  async initializeDatabase(): Promise<void> {
    await this.databaseBootstrap.ensureReady();
  }

  async close(): Promise<void> {
    await this.connection.close();
  }
}
