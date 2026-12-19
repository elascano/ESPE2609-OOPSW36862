/**
 * Ventana de inicio de sesión (vista web).
 */
import { login } from "./api.js";
import { UserValidator } from "../../model/validation.js";
import { FieldHighlighter, FieldValidationGroup } from "./fieldHighlighter.js";

export interface AuthenticatedUserView {
  username: string;
  roleDisplayName: string;
}

export class LoginView {
  private readonly validator = new UserValidator();
  private readonly highlighter = new FieldHighlighter();
  private readonly group = new FieldValidationGroup(this.highlighter);

  private readonly form: HTMLFormElement;
  private readonly username: HTMLInputElement;
  private readonly password: HTMLInputElement;
  private readonly role: HTMLSelectElement;
  private readonly submitButton: HTMLButtonElement;
  private readonly cancelButton: HTMLButtonElement;
  private readonly status: HTMLElement;

  constructor(
    root: HTMLElement,
    private readonly onAuthenticated: (user: AuthenticatedUserView) => void,
  ) {
    this.form = this.find<HTMLFormElement>(root, "login-form");
    this.username = this.find<HTMLInputElement>(root, "login-username");
    this.password = this.find<HTMLInputElement>(root, "login-password");
    this.role = this.find<HTMLSelectElement>(root, "login-role");
    this.submitButton = this.find<HTMLButtonElement>(root, "login-submit");
    this.cancelButton = this.find<HTMLButtonElement>(root, "login-cancel");
    this.status = this.find<HTMLElement>(root, "login-status");

    this.form.addEventListener("submit", (event) => {
      event.preventDefault();
      void this.submit();
    });
    this.cancelButton.addEventListener("click", () => this.reset());

    this.configureValidation();
  }

  reset(): void {
    this.form.reset();
    this.role.value = "Manager";
    this.group.clearAll();
    this.setStatus("");
    this.username.focus();
  }

  private configureValidation(): void {
    this.group.add(
      this.username,
      UserValidator.USERNAME,
      (value) => this.validator.validateUsername(value),
      "Usuario registrado, por ejemplo admin.",
    );
    this.group.add(
      this.password,
      UserValidator.PASSWORD,
      (value) => this.validator.validateLoginPassword(value),
      "Contraseña del usuario.",
    );
    this.group.add(
      this.role,
      UserValidator.ROLE,
      (value) => this.validator.validateRole(value),
      "Tipo de usuario registrado.",
    );
  }

  private async submit(): Promise<void> {
    this.setStatus("");
    const validation = this.group.validateAll();
    if (!validation.isValid()) {
      this.setStatus(
        "Corrige los campos marcados en rojo.\n" + validation.getSummary(),
      );
      return;
    }

    this.setBusy(true);
    try {
      const response = await login(
        this.username.value,
        this.password.value,
        this.role.value,
      );
      this.group.apply(response.validation);

      if (response.success && response.user !== null) {
        this.onAuthenticated({
          username: response.user.username,
          roleDisplayName: response.user.roleDisplayName,
        });
        return;
      }

      if (response.authenticationFailure) {
        this.password.value = "";
        this.highlighter.markInvalid(this.password, response.message);
        this.username.focus();
      }

      let message = response.message;
      if (!response.validation.isValid()) {
        message += "\n\n" + response.validation.getSummary();
      }
      this.setStatus(message);
    } catch (error) {
      this.setStatus(error instanceof Error ? error.message : "No se pudo iniciar sesión.");
    } finally {
      this.setBusy(false);
    }
  }

  private setBusy(busy: boolean): void {
    this.submitButton.disabled = busy;
    this.submitButton.textContent = busy ? "Ingresando..." : "Login";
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
