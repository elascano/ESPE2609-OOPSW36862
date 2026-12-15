/**
 * Formulario de contactos (vista web) con validación en vivo.
 */
import { saveContact } from "./api.js";
import { Contact, contactToDisplayText } from "../../model/contact.js";
import { ContactValidator } from "../../model/validation.js";
import { parseBirthDate } from "../../utils/dateUtils.js";
import { FieldHighlighter, FieldValidationGroup } from "./fieldHighlighter.js";

export class ContactsView {
  private readonly validator = new ContactValidator();
  private readonly highlighter = new FieldHighlighter();
  private readonly group = new FieldValidationGroup(this.highlighter);

  private readonly form: HTMLFormElement;
  private readonly id: HTMLInputElement;
  private readonly fullName: HTMLInputElement;
  private readonly email: HTMLInputElement;
  private readonly cellPhone: HTMLInputElement;
  private readonly instagram: HTMLInputElement;
  private readonly facebook: HTMLInputElement;
  private readonly isKnown: HTMLInputElement;
  private readonly type: HTMLSelectElement;
  private readonly gender: HTMLSelectElement;
  private readonly birthDate: HTMLInputElement;
  private readonly hobbies: HTMLSelectElement;
  private readonly comments: HTMLTextAreaElement;
  private readonly saveButton: HTMLButtonElement;
  private readonly clearButton: HTMLButtonElement;
  private readonly logoutButton: HTMLButtonElement;
  private readonly status: HTMLElement;
  private readonly result: HTMLElement;
  private readonly session: HTMLElement;

  constructor(root: HTMLElement, onLogout: () => void) {
    this.form = this.find<HTMLFormElement>(root, "contact-form");
    this.id = this.find<HTMLInputElement>(root, "contact-id");
    this.fullName = this.find<HTMLInputElement>(root, "contact-full-name");
    this.email = this.find<HTMLInputElement>(root, "contact-email");
    this.cellPhone = this.find<HTMLInputElement>(root, "contact-phone");
    this.instagram = this.find<HTMLInputElement>(root, "contact-instagram");
    this.facebook = this.find<HTMLInputElement>(root, "contact-facebook");
    this.isKnown = this.find<HTMLInputElement>(root, "contact-is-known");
    this.type = this.find<HTMLSelectElement>(root, "contact-type");
    this.gender = this.find<HTMLSelectElement>(root, "contact-gender");
    this.birthDate = this.find<HTMLInputElement>(root, "contact-birth-date");
    this.hobbies = this.find<HTMLSelectElement>(root, "contact-hobbies");
    this.comments = this.find<HTMLTextAreaElement>(root, "contact-comments");
    this.saveButton = this.find<HTMLButtonElement>(root, "contact-save");
    this.clearButton = this.find<HTMLButtonElement>(root, "contact-clear");
    this.logoutButton = this.find<HTMLButtonElement>(root, "contact-logout");
    this.status = this.find<HTMLElement>(root, "contact-status");
    this.result = this.find<HTMLElement>(root, "contact-result");
    this.session = this.find<HTMLElement>(root, "session-user");

    this.form.addEventListener("submit", (event) => {
      event.preventDefault();
      void this.submit();
    });
    this.clearButton.addEventListener("click", () => this.resetForm(true));
    this.logoutButton.addEventListener("click", onLogout);

    this.configureValidation();
  }

  showUser(username: string, roleDisplayName: string): void {
    this.session.textContent = `Usuario: ${username} (${roleDisplayName})`;
    this.resetForm(true);
    this.id.focus();
  }

  private configureValidation(): void {
    this.group.add(
      this.id,
      ContactValidator.ID,
      (value) => this.validator.validateIdText(value),
      "ID numérico mayor que cero y no repetido.",
    );
    this.group.add(
      this.fullName,
      ContactValidator.FULL_NAME,
      (value) => this.validator.validateFullName(value),
      "Nombre completo, por ejemplo Cristopher Guañuna.",
    );
    this.group.add(
      this.email,
      ContactValidator.EMAIL,
      (value) => this.validator.validateEmail(value),
      "Correo válido, por ejemplo nombre@dominio.com.",
    );
    this.group.add(
      this.cellPhone,
      ContactValidator.CELL_PHONE,
      (value) => this.validator.validateCellPhone(value),
      "Entre 7 y 15 dígitos. Puede iniciar con +.",
    );
    this.group.add(
      this.instagram,
      ContactValidator.INSTAGRAM,
      (value) => this.validator.validateInstagram(value),
      "Usuario de Instagram; puede llevar @.",
    );
    this.group.add(
      this.facebook,
      ContactValidator.FACEBOOK,
      (value) => this.validator.validateFacebook(value),
      "Usuario o URL de Facebook.",
    );
    this.group.add(
      this.birthDate,
      ContactValidator.BIRTH_DATE,
      (value) => this.validator.validateBirthDate(value),
      "Formato dd/MM/yyyy. Ejemplo: 15/05/2004.",
    );
    this.group.add(
      this.comments,
      ContactValidator.COMMENTS,
      (value) => this.validator.validateComments(value),
      "Máximo 500 caracteres.",
    );
    this.group.add(
      this.type,
      ContactValidator.TYPE,
      (value) => this.validator.validateType(value),
      "Tipo de contacto.",
    );
    this.group.add(
      this.gender,
      ContactValidator.GENDER,
      (value) => this.validator.validateGender(value),
      "Género del contacto.",
    );
  }

  private async submit(): Promise<void> {
    this.setStatus("");
    const validation = this.group.validateAll();
    if (!validation.isValid()) {
      this.setStatus(
        "Corrige los campos marcados en rojo:\n" + validation.getSummary(),
      );
      return;
    }

    const idText = this.id.value.trim();
    const birthDateText = this.birthDate.value.trim();
    const contact = this.buildContact(idText, birthDateText);

    this.setBusy(true);
    try {
      const response = await saveContact({
        idText,
        birthDateText,
        fullName: contact.fullName,
        email: contact.email,
        cellPhoneNumber: contact.cellPhoneNumber,
        instagram: contact.instagram,
        facebook: contact.facebook,
        isKnown: contact.isKnown,
        type: contact.type,
        gender: contact.gender,
        hobbies: contact.hobbies,
        comments: contact.comments,
      });
      this.group.apply(response.validation);

      if (response.success) {
        this.result.textContent = contactToDisplayText(contact);
        this.result.classList.remove("hidden");
        this.resetForm(false);
        this.setStatus("Contacto guardado correctamente en MongoDB.", "success");
        return;
      }

      let message = response.message;
      if (!response.validation.isValid()) {
        message += "\n\n" + response.validation.getSummary();
      }
      this.setStatus(message);
    } catch (error) {
      this.setStatus(
        error instanceof Error ? error.message : "No se pudo guardar el contacto.",
      );
    } finally {
      this.setBusy(false);
    }
  }

  private buildContact(idText: string, birthDateText: string): Contact {
    return {
      id: /^\d+$/.test(idText) ? Number(idText) : 0,
      fullName: this.fullName.value.trim(),
      email: this.email.value.trim(),
      cellPhoneNumber: this.cellPhone.value.trim(),
      instagram: this.instagram.value.trim(),
      facebook: this.facebook.value.trim(),
      isKnown: this.isKnown.checked,
      type: this.type.value,
      gender: this.gender.value,
      hobbies: Array.from(this.hobbies.selectedOptions).map((option) => option.value),
      birthDate: parseBirthDate(birthDateText),
      comments: this.comments.value.trim(),
    };
  }

  private resetForm(clearResult: boolean): void {
    this.form.reset();
    this.type.value = "Friend";
    this.gender.value = "M";
    this.group.clearAll();
    this.setStatus("");

    if (clearResult) {
      this.result.textContent = "";
      this.result.classList.add("hidden");
    }
    this.id.focus();
  }

  private setBusy(busy: boolean): void {
    this.saveButton.disabled = busy;
    this.saveButton.textContent = busy ? "Guardando..." : "Save";
  }

  private setStatus(message: string, kind: "error" | "success" = "error"): void {
    this.status.textContent = message;
    this.status.className = `status full ${kind === "success" ? "success" : ""}`.trim();
  }

  private find<T extends HTMLElement>(root: HTMLElement, id: string): T {
    const element = root.querySelector<T>(`#${id}`);
    if (element === null) {
      throw new Error(`No se encontró el elemento ${id}.`);
    }
    return element;
  }
}
