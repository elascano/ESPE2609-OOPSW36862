/**
 * Configuración de la aplicación.
 *
 * Los valores se pueden cambiar con variables de entorno sin tocar el código.
 * La base de datos es distinta a la del proyecto Java y a la de Python:
 * `contactsbook_typescript`.
 */
export class AppConfig {
  readonly mongoUri: string;
  readonly databaseName: string;
  readonly usersCollection: string;
  readonly contactsCollection: string;
  readonly seedEnabled: boolean;
  readonly seedManagerUsername: string;
  readonly seedManagerPassword: string;
  readonly seedFriendUsername: string;
  readonly seedFriendPassword: string;
  readonly port: number;

  constructor(env: NodeJS.ProcessEnv = process.env) {
    this.mongoUri =
      env.MONGODB_URI ??
      "mongodb+srv://cjguanuna_db_user:YKE0slhtagPBw2YD@cluster0.ncpcmb6.mongodb.net/" +
        "?retryWrites=true&w=majority&appName=codefortypescript";
    this.databaseName = env.MONGODB_DB ?? "contactsbook_typescript";
    this.usersCollection = env.MONGODB_USERS_COLLECTION ?? "users";
    this.contactsCollection = env.MONGODB_CONTACTS_COLLECTION ?? "contacts";

    this.seedEnabled = !["0", "false", "no", "off"].includes(
      (env.APP_SEED_ENABLED ?? "true").trim().toLowerCase(),
    );
    this.seedManagerUsername = env.APP_SEED_MANAGER_USERNAME ?? "admin";
    this.seedManagerPassword = env.APP_SEED_MANAGER_PASSWORD ?? "1234";
    this.seedFriendUsername = env.APP_SEED_FRIEND_USERNAME ?? "friend";
    this.seedFriendPassword = env.APP_SEED_FRIEND_PASSWORD ?? "1234";

    const port = Number(env.PORT ?? "3000");
    this.port = Number.isInteger(port) && port > 0 && port < 65536 ? port : 3000;
  }
}
