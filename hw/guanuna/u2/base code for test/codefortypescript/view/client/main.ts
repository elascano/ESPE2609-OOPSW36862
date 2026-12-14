/**
 * Punto de entrada de la interfaz: conecta el login con el formulario.
 */
import { ContactsView } from "./contactsView.js";
import { LoginView } from "./loginView.js";

function byId<T extends HTMLElement>(id: string): T {
  const element = document.getElementById(id);
  if (element === null) {
    throw new Error(`No se encontró el elemento ${id}.`);
  }
  return element as T;
}

const loginScreen = byId<HTMLElement>("login-screen");
const contactsScreen = byId<HTMLElement>("contacts-screen");

let contactsView: ContactsView | null = null;

const loginView = new LoginView(loginScreen, (user) => {
  contactsView?.showUser(user.username, user.roleDisplayName);
  loginScreen.classList.add("hidden");
  contactsScreen.classList.remove("hidden");
});

contactsView = new ContactsView(contactsScreen, () => {
  contactsScreen.classList.add("hidden");
  loginScreen.classList.remove("hidden");
  loginView.reset();
});
