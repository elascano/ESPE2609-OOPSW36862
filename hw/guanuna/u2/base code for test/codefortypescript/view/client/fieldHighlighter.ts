/**
 * Componentes de apoyo para la validación visual en el navegador.
 */
import { ValidationResult } from "../../model/validation.js";

export type FieldElement = HTMLInputElement | HTMLTextAreaElement | HTMLSelectElement;
type Rule = (value: string) => string | null;

interface Binding {
  element: FieldElement;
  fieldKey: string;
  rule: Rule;
  getter: () => string;
}

export class FieldHighlighter {
  private readonly hints = new WeakMap<Element, string>();

  register(element: FieldElement, hint = ""): void {
    this.hints.set(element, hint);
    element.title = hint;
  }

  markInvalid(element: FieldElement, message: string): void {
    element.classList.add("invalid");
    element.classList.remove("valid");
    element.title = message;
    element.setAttribute("aria-invalid", "true");
  }

  markValid(element: FieldElement): void {
    element.classList.remove("invalid");
    element.classList.add("valid");
    element.removeAttribute("aria-invalid");
    element.title = this.hints.get(element) ?? "";
  }
}

export class FieldValidationGroup {
  private readonly bindings: Binding[] = [];

  constructor(private readonly highlighter: FieldHighlighter) {}

  add(
    element: FieldElement,
    fieldKey: string,
    rule: Rule,
    hint = "",
    getter: () => string = () => element.value,
  ): void {
    const binding: Binding = { element, fieldKey, rule, getter };
    this.bindings.push(binding);
    this.highlighter.register(element, hint);

    element.addEventListener("input", () => this.validateBinding(binding));
    element.addEventListener("change", () => this.validateBinding(binding));
    element.addEventListener("blur", () => this.validateBinding(binding));
  }

  apply(result: ValidationResult): void {
    for (const binding of this.bindings) {
      const error = result.getMessage(binding.fieldKey);
      if (error !== null) {
        this.highlighter.markInvalid(binding.element, error);
      } else {
        this.highlighter.markValid(binding.element);
      }
    }
  }

  validateAll(): ValidationResult {
    const result = new ValidationResult();
    for (const binding of this.bindings) {
      const error = binding.rule(binding.getter());
      if (error !== null) {
        result.addError(binding.fieldKey, error);
        this.highlighter.markInvalid(binding.element, error);
      } else {
        this.highlighter.markValid(binding.element);
      }
    }
    return result;
  }

  clearAll(): void {
    for (const binding of this.bindings) {
      this.highlighter.markValid(binding.element);
    }
  }

  private validateBinding(binding: Binding): void {
    const error = binding.rule(binding.getter());
    if (error !== null) {
      this.highlighter.markInvalid(binding.element, error);
    } else {
      this.highlighter.markValid(binding.element);
    }
  }
}
