/** Main window: navigation bar + routes (#home, #add, #list, #about).
 *  Author: Nacimba Mateo, Group5, @ESPE */
import { ContactController } from "../controller/ContactController";
import { el } from "../utils/dom";
import { FrmContactList } from "./FrmContactList";
import { FrmContacts } from "./FrmContacts";

export type Route = "home" | "add" | "list" | "about";
const ROUTES: Route[] = ["home", "add", "list", "about"];

export class FrmMain {
  private readonly controller = new ContactController();
  private readonly content = el("main", { class: "content", id: "content" });
  private readonly status = el("footer", { class: "status", id: "status" });
  private readonly links = new Map<Route, HTMLAnchorElement>();

  constructor(private readonly root: HTMLElement) {
    const nav = el("nav", { class: "menu" });
    const items: [Route, string][] = [["home", "Home"], ["add", "Add contact"], ["list", "View contacts"], ["about", "About"]];
    for (const [route, text] of items) {
      const link = el("a", { href: `#${route}`, class: "menu-link" }, text);
      this.links.set(route, link);
      nav.append(link);
    }
    root.replaceChildren(el("header", { class: "bar" }, el("span", { class: "brand" }, "Contacts Book"), nav), this.content, this.status);
  }

  start(): void {
    window.addEventListener("hashchange", () => this.route());
    this.route();
  }

  navigate = (route: Route): void => {
    if (window.location.hash === `#${route}`) this.route();
    else window.location.hash = route;
  };

  private currentRoute(): Route {
    const hash = window.location.hash.replace("#", "") as Route;
    return ROUTES.includes(hash) ? hash : "home";
  }

  private route(): void {
    const route = this.currentRoute();
    this.links.forEach((link, r) => link.classList.toggle("active", r === route));
    this.status.textContent = `Saved contacts: ${this.controller.count()}`;

    let view: HTMLElement;
    switch (route) {
      case "add":
        view = new FrmContacts(this.controller, this.navigate).render();
        break;
      case "list":
        view = new FrmContactList(this.controller, this.navigate, () => this.refreshStatus()).render();
        break;
      case "about":
        view = this.buildAbout();
        break;
      default:
        view = this.buildHome();
    }
    this.content.replaceChildren(view);
  }

  /** Only refreshes the counter (used after deleting from the list). */
  private refreshStatus(): void {
    this.status.textContent = `Saved contacts: ${this.controller.count()}`;
  }

  private buildHome(): HTMLElement {
    const go = (text: string, route: Route, primary = false) => {
      const b = el("button", { type: "button", class: primary ? "btn btn-primary big" : "btn big" }, text);
      b.addEventListener("click", () => this.navigate(route));
      return b;
    };
    return el(
      "section",
      { class: "card home" },
      el("h1", {}, "CONTACTS BOOK"),
      el("p", { class: "muted" }, "Choose an option"),
      go("Add contact", "add", true),
      go("View contacts", "list"),
      go("About", "about"),
    );
  }

  private buildAbout(): HTMLElement {
    const back = el("button", { type: "button", class: "btn" }, "Back to menu");
    back.addEventListener("click", () => this.navigate("home"));
    return el(
      "section",
      { class: "card home" },
      el("h2", {}, "About"),
      el("p", {}, "Contacts Book"),
      el("p", {}, "Group 5 - ESPE"),
      el("p", { class: "muted" }, "All fields are validated before saving."),
      back,
    );
  }
}
