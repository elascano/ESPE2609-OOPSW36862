/** Add-contact form with validation.   Author: Nacimba Mateo, Group5, @ESPE */
import { ContactController } from "../controller/ContactController";
import { Contact } from "../model/Contact";
import { el, showDialog } from "../utils/dom";
import * as v from "../utils/Validator";

const TYPES = ["Friend", "Gym", "High School", "Family", "Work"];
const GENDERS = ["F", "M"];
const HOBBIES = ["Play the Guitar", "Watch movies", "Play soccer", "Reading", "Swimming"];

type FieldKey = "id" | "fullName" | "email" | "cellPhone" | "instagram" | "facebook" | "birthDate";

interface FieldDef {
  key: FieldKey;
  label: string;
  placeholder: string;
  rule: (text: string) => boolean; // allowed while typing
  validate: (text: string) => v.Result; // checked on Save
  inputMode?: string;
  autocomplete?: string;
}

const FIELDS: FieldDef[] = [
  { key: "id", label: "Id", placeholder: "1", rule: v.InputRules.id, validate: v.validateId, inputMode: "numeric" },
  { key: "fullName", label: "Full Name", placeholder: "Mateo Nacimba", rule: v.InputRules.fullName, validate: v.validateFullName, autocomplete: "name" },
  { key: "email", label: "Email", placeholder: "name@domain.com", rule: v.InputRules.email, validate: v.validateEmail, inputMode: "email", autocomplete: "email" },
  { key: "cellPhone", label: "Cell Phone Number", placeholder: "0991234567", rule: v.InputRules.cellPhone, validate: v.validateCellPhone, inputMode: "numeric", autocomplete: "tel" },
  { key: "instagram", label: "Instagram (optional)", placeholder: "@username", rule: v.InputRules.instagram, validate: v.validateInstagram },
  { key: "facebook", label: "Facebook (optional)", placeholder: "username", rule: v.InputRules.facebook, validate: v.validateFacebook },
  { key: "birthDate", label: "Birth Date", placeholder: "dd/MM/yyyy", rule: v.InputRules.birthDate, validate: v.validateBirthDate, inputMode: "numeric" },
];

export class FrmContacts {
  private readonly inputs = new Map<FieldKey, HTMLInputElement>();
  private readonly errors = new Map<FieldKey | "comments", HTMLElement>();
  private readonly chkKnown = el("input", { type: "checkbox", id: "chkIsKnown" });
  private readonly cmbType = el("select", { id: "cmbType" });
  private readonly cmbGender = el("select", { id: "cmbGender" });
  private readonly hobbyBoxes: HTMLInputElement[] = [];
  private readonly txaComments = el("textarea", { id: "txaComments", rows: 4, placeholder: "Optional" });
  private readonly lblCounter = el("small", { class: "counter" }, "0/200");
  private readonly banner = el("div", { class: "banner", role: "alert", hidden: true });

  constructor(
    private readonly controller: ContactController,
    private readonly navigate: (route: "home" | "add" | "list" | "about") => void,
  ) {}

  render(): HTMLElement {
    const left = el("div", { class: "col" });
    for (const def of FIELDS) left.append(this.buildField(def));

    TYPES.forEach((t) => this.cmbType.append(el("option", { value: t }, t)));
    GENDERS.forEach((g) => this.cmbGender.append(el("option", { value: g }, g)));
    const hobbies = el("div", { class: "checks" });
    HOBBIES.forEach((h, i) => {
      const box = el("input", { type: "checkbox", id: `hobby${i}`, value: h });
      this.hobbyBoxes.push(box);
      hobbies.append(el("label", { class: "check", for: `hobby${i}` }, box, h));
    });
    this.limitText(this.txaComments, v.InputRules.comments, "comments");
    this.txaComments.addEventListener("input", () => {
      this.lblCounter.textContent = `${this.txaComments.value.length}/200`;
    });

    const commentsError = el("div", { class: "error", "aria-live": "polite" });
    this.errors.set("comments", commentsError);

    const right = el(
      "div",
      { class: "col" },
      el("div", { class: "group" }, el("label", { for: "chkIsKnown" }, "Known"), el("label", { class: "check" }, this.chkKnown, "Yes")),
      el("div", { class: "group" }, el("label", { for: "cmbType" }, "Type"), this.cmbType),
      el("div", { class: "group" }, el("label", { for: "cmbGender" }, "Gender"), this.cmbGender),
      el("div", { class: "group" }, el("label", {}, "Hobbies"), hobbies),
      el("div", { class: "group" }, el("label", { for: "txaComments" }, "Comments"), this.txaComments, this.lblCounter, commentsError),
    );

    const btnSave = el("button", { type: "submit", class: "btn btn-primary", id: "btnSave" }, "Save");
    const btnCancel = el("button", { type: "button", class: "btn", id: "btnCancel" }, "Cancel");
    btnCancel.addEventListener("click", () => this.navigate("home"));

    const form = el(
      "form",
      { class: "card", novalidate: true },
      el("h2", {}, "ADD CONTACT"),
      this.banner,
      el("div", { class: "cols" }, left, right),
      el("div", { class: "actions" }, btnCancel, btnSave),
    );
    form.addEventListener("submit", (e) => {
      e.preventDefault();
      this.save();
    });
    queueMicrotask(() => this.inputs.get("id")?.focus());
    return form;
  }

  // ------------------------------------------------------------------ UI
  private buildField(def: FieldDef): HTMLElement {
    const input = el("input", {
      type: "text",
      id: `txt_${def.key}`,
      placeholder: def.placeholder,
      inputmode: def.inputMode,
      autocomplete: def.autocomplete ?? "off",
    });
    this.limitText(input, def.rule, def.key, def.key === "birthDate");
    const error = el("div", { class: "error", "aria-live": "polite" });
    this.inputs.set(def.key, input);
    this.errors.set(def.key, error);
    return el("div", { class: "group" }, el("label", { for: input.id }, def.label), input, error);
  }

  /** Blocks wrong characters while typing: if the new text breaks the rule, the previous text is restored. */
  private limitText(
    field: HTMLInputElement | HTMLTextAreaElement,
    rule: (text: string) => boolean,
    key: FieldKey | "comments",
    autoSlash = false,
  ): void {
    let lastValid = "";
    let lastCaret = 0;
    field.addEventListener("beforeinput", () => {
      lastCaret = field.selectionStart ?? lastValid.length;
    });
    field.addEventListener("input", (event) => {
      if (!rule(field.value)) {
        field.value = lastValid;
        const caret = Math.min(lastCaret, lastValid.length);
        field.setSelectionRange(caret, caret);
        return;
      }
      lastValid = field.value;
      // birth date: add "/" automatically after day and month
      const typed = (event as InputEvent).inputType === "insertText";
      if (autoSlash && typed && field.selectionStart === field.value.length && [2, 5].includes(field.value.length)) {
        const withSlash = field.value + "/";
        if (rule(withSlash)) {
          field.value = withSlash;
          lastValid = withSlash;
        }
      }
      this.mark(key, null); // the field is being fixed: remove the red mark
    });
  }

  private mark(key: FieldKey | "comments", error: v.Result): void {
    const input = key === "comments" ? this.txaComments : this.inputs.get(key);
    input?.classList.toggle("invalid", error !== null);
    input?.setAttribute("aria-invalid", String(error !== null));
    const label = this.errors.get(key);
    if (label) label.textContent = error ?? "";
  }

  private reset(): void {
    this.inputs.forEach((input, key) => {
      input.value = "";
      input.dispatchEvent(new Event("input")); // resets the "last valid" text of the filter
      this.mark(key, null);
    });
    this.txaComments.value = "";
    this.txaComments.dispatchEvent(new Event("input"));
    this.mark("comments", null);
    this.chkKnown.checked = false;
    this.cmbType.selectedIndex = 0;
    this.cmbGender.selectedIndex = 0;
    this.hobbyBoxes.forEach((b) => (b.checked = false));
    this.banner.hidden = true;
    this.inputs.get("id")?.focus();
  }

  // ---------------------------------------------------------------- save
  private save(): void {
    const results: [FieldKey | "comments", v.Result][] = FIELDS.map((def) => [def.key, def.validate(this.inputs.get(def.key)!.value)]);
    results.push(["comments", v.validateComments(this.txaComments.value)]);

    const messages: string[] = [];
    let firstInvalid: HTMLElement | undefined;
    for (const [key, error] of results) {
      this.mark(key, error);
      if (error) {
        messages.push(error);
        firstInvalid ??= key === "comments" ? this.txaComments : this.inputs.get(key);
      }
    }
    if (messages.length > 0) {
      this.banner.hidden = false;
      this.banner.textContent = `Please fix ${messages.length} field${messages.length > 1 ? "s" : ""} before saving.`;
      firstInvalid?.focus();
      return;
    }
    this.banner.hidden = true;

    const id = Number(this.inputs.get("id")!.value.trim());
    if (this.controller.existsId(id)) {
      this.mark("id", `Id: a contact with id ${id} already exists.`);
      this.banner.hidden = false;
      this.banner.textContent = "Please fix 1 field before saving.";
      this.inputs.get("id")!.focus();
      return;
    }

    const value = (key: FieldKey) => this.inputs.get(key)!.value.trim();
    const contact = new Contact(
      id,
      value("fullName"),
      value("email").toLowerCase(),
      value("cellPhone"),
      value("instagram"),
      value("facebook"),
      this.chkKnown.checked,
      this.cmbType.value,
      this.cmbGender.value.charAt(0),
      this.hobbyBoxes.filter((b) => b.checked).map((b) => b.value),
      v.parseBirthDate(value("birthDate")), // the date typed by the user
      this.txaComments.value.trim(),
    );
    this.controller.add(contact);
    showDialog("Contact saved", contact.toString());
    this.reset();
  }
}
