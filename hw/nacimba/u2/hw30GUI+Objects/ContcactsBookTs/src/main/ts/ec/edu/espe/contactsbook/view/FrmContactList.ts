/** Shows the saved contacts in a table.   Author: Nacimba Mateo, Group5, @ESPE */
import { ContactController } from "../controller/ContactController";
import { formatDate } from "../model/Contact";
import { el } from "../utils/dom";

const COLUMNS = ["Id", "Full Name", "Email", "Cell Phone", "Instagram", "Facebook", "Known", "Type", "Gender", "Birth Date", "Hobbies", "Comments", ""];

export class FrmContactList {
  private readonly tbody = el("tbody");

  constructor(
    private readonly controller: ContactController,
    private readonly navigate: (route: "home" | "add" | "list" | "about") => void,
    private readonly onChange: () => void,
  ) {}

  render(): HTMLElement {
    const head = el("tr", {}, ...COLUMNS.map((c) => el("th", {}, c)));
    const table = el("table", { class: "table" }, el("thead", {}, head), this.tbody);
    const back = el("button", { type: "button", class: "btn", id: "btnBack" }, "Back to menu");
    back.addEventListener("click", () => this.navigate("home"));
    this.reload();
    return el(
      "section",
      { class: "card wide" },
      el("h2", {}, "CONTACT LIST"),
      el("div", { class: "table-wrap" }, table),
      el("div", { class: "actions" }, back),
    );
  }

  private reload(): void {
    this.tbody.replaceChildren();
    const contacts = this.controller.getAll();
    if (contacts.length === 0) {
      this.tbody.append(el("tr", {}, el("td", { colspan: COLUMNS.length, class: "empty" }, "No contacts saved yet.")));
      return;
    }
    for (const c of contacts) {
      const del = el("button", { type: "button", class: "btn btn-danger btn-small" }, "Delete");
      del.addEventListener("click", () => {
        if (window.confirm(`Delete contact ${c.id}?`)) {
          this.controller.removeById(c.id);
          this.reload();
          this.onChange();
        }
      });
      this.tbody.append(
        el(
          "tr",
          { "data-id": c.id },
          ...[c.id, c.fullName, c.email, c.cellPhoneNumber, c.instagram, c.facebook, c.isKnown ? "Yes" : "No", c.type, c.gender, formatDate(c.birthDate), c.hobbies.join(", "), c.comments].map(
            (value) => el("td", {}, String(value)),
          ),
          el("td", {}, del),
        ),
      );
    }
  }
}
