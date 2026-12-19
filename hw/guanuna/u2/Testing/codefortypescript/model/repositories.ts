/**
 * Conexión a MongoDB y repositorios de usuarios y contactos.
 */
import type { Collection, Db, Document, MongoClient } from "mongodb";
import { MongoClient as MongoClientImpl } from "mongodb";
import { Contact } from "./contact.js";
import { User, UserRole, roleFromName } from "./user.js";

export class DataAccessException extends Error {
  constructor(message: string, options?: { cause?: unknown }) {
    super(message, options);
    this.name = "DataAccessException";
  }
}

export class DuplicateContactException extends DataAccessException {
  constructor(message: string) {
    super(message);
    this.name = "DuplicateContactException";
  }
}

export class MongoConnection {
  private readonly client: MongoClient;
  readonly database: Db;

  constructor(uri: string, databaseName: string) {
    this.client = new MongoClientImpl(uri, { serverSelectionTimeoutMS: 10_000 });
    this.database = this.client.db(databaseName);
  }

  async ping(): Promise<void> {
    await this.client.db("admin").command({ ping: 1 });
  }

  async close(): Promise<void> {
    await this.client.close();
  }
}

/** Convierte un contacto al documento que se guarda en MongoDB. */
export function contactToDocument(contact: Contact): Document {
  return {
    id: contact.id,
    fullName: contact.fullName,
    email: contact.email,
    cellPhoneNumber: contact.cellPhoneNumber,
    instagram: contact.instagram,
    facebook: contact.facebook,
    isKnow: contact.isKnown,
    type: contact.type,
    gender: contact.gender,
    hobbies: [...contact.hobbies],
    birthDate: contact.birthDate,
    comments: contact.comments,
  };
}

/** Convierte un documento de MongoDB a un contacto. */
export function contactFromDocument(document: Document | null): Contact | null {
  if (!document) {
    return null;
  }

  const storedBirthDate = document.birthDate;
  let birthDate: Date | null = null;
  if (storedBirthDate instanceof Date) {
    birthDate = storedBirthDate;
  } else if (typeof storedBirthDate === "string") {
    const parsed = new Date(storedBirthDate);
    birthDate = Number.isNaN(parsed.getTime()) ? null : parsed;
  }

  return {
    id: Number(document.id ?? 0),
    fullName: String(document.fullName ?? ""),
    email: String(document.email ?? ""),
    cellPhoneNumber: String(document.cellPhoneNumber ?? ""),
    instagram: String(document.instagram ?? ""),
    facebook: String(document.facebook ?? ""),
    isKnown: document.isKnow === true,
    type: String(document.type ?? ""),
    gender: String(document.gender ?? ""),
    hobbies: Array.isArray(document.hobbies) ? document.hobbies.map(String) : [],
    birthDate,
    comments: String(document.comments ?? ""),
  };
}

/** Convierte un usuario al documento que se guarda en MongoDB. */
export function userToDocument(user: User): Document {
  return {
    username: user.username,
    passwordHash: user.passwordHash,
    role: user.role,
    active: user.active,
    createdAt: user.createdAt,
  };
}

/** Convierte un documento de MongoDB a un usuario. */
export function userFromDocument(document: Document | null): User | null {
  if (!document) {
    return null;
  }

  const role = roleFromName(
    typeof document.role === "string" ? document.role : String(document.role ?? ""),
  );
  if (role === null) {
    throw new DataAccessException(`Rol de usuario desconocido: ${String(document.role)}`);
  }

  const createdAt = document.createdAt instanceof Date ? document.createdAt : new Date();

  return {
    username: String(document.username ?? ""),
    passwordHash: String(document.passwordHash ?? ""),
    role,
    active: document.active !== false,
    createdAt,
  };
}

export class UserRepository {
  private readonly collection: Collection<Document>;

  constructor(database: Db, collectionName: string) {
    this.collection = database.collection(collectionName);
  }

  async count(): Promise<number> {
    try {
      return await this.collection.countDocuments({});
    } catch (error) {
      throw new DataAccessException("No se pudieron contar los usuarios.", { cause: error });
    }
  }

  async existsByUsername(username: string): Promise<boolean> {
    try {
      return (await this.collection.countDocuments({ username }, { limit: 1 })) > 0;
    } catch (error) {
      throw new DataAccessException("No se pudo consultar el usuario.", { cause: error });
    }
  }

  async findByUsername(username: string): Promise<User | null> {
    try {
      return userFromDocument(await this.collection.findOne({ username }));
    } catch (error) {
      if (error instanceof DataAccessException) {
        throw error;
      }
      throw new DataAccessException("No se pudo consultar el usuario.", { cause: error });
    }
  }

  async save(user: User): Promise<void> {
    try {
      await this.collection.insertOne(userToDocument(user));
    } catch (error) {
      throw new DataAccessException("No se pudo guardar el usuario.", { cause: error });
    }
  }
}

export class ContactRepository {
  private readonly collection: Collection<Document>;

  constructor(database: Db, collectionName: string) {
    this.collection = database.collection(collectionName);
  }

  async existsById(contactId: number): Promise<boolean> {
    try {
      return (await this.collection.countDocuments({ id: contactId }, { limit: 1 })) > 0;
    } catch (error) {
      throw new DataAccessException("No se pudo consultar el contacto.", { cause: error });
    }
  }

  async save(contact: Contact): Promise<void> {
    try {
      await this.collection.insertOne(contactToDocument(contact));
    } catch (error) {
      if (this.isDuplicateKeyError(error)) {
        throw new DuplicateContactException(`Ya existe un contacto con el ID ${contact.id}.`);
      }
      throw new DataAccessException("No se pudo guardar el contacto.", { cause: error });
    }
  }

  async findAll(): Promise<Contact[]> {
    try {
      const contacts: Contact[] = [];
      const cursor = this.collection.find().sort({ id: 1 });
      for await (const document of cursor) {
        const contact = contactFromDocument(document);
        if (contact !== null) {
          contacts.push(contact);
        }
      }
      return contacts;
    } catch (error) {
      throw new DataAccessException("No se pudieron leer los contactos.", { cause: error });
    }
  }

  private isDuplicateKeyError(error: unknown): boolean {
    return (
      typeof error === "object" &&
      error !== null &&
      "code" in error &&
      (error as { code?: unknown }).code === 11000
    );
  }
}

export { UserRole };
