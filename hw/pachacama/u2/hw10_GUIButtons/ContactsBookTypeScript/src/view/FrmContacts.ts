import { Contact } from "../model/Contact";
import { ContactValidator } from "../utils/ContactValidator";
import { InputFilter } from "../utils/InputFilter";

/**
 * Formulario ADD CONTACT: controla el HTML de index.html
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
export class FrmContacts {
    private readonly txtId = this.input("txtId");
    private readonly txtFullName = this.input("txtFullName");
    private readonly txtEmail = this.input("txtEmail");
    private readonly txtCellPhoneNumber = this.input("txtCellPhoneNumber");
    private readonly txtInstagram = this.input("txtInstagram");
    private readonly txtFacebook = this.input("txtFacebook");
    private readonly chkIsKnow = this.input("chkIsKnow");
    private readonly cmbTypeOfContact = this.element<HTMLSelectElement>("cmbTypeOfContact");
    private readonly cmbGender = this.element<HTMLSelectElement>("cmbGender");
    private readonly lstHobbies = this.element<HTMLSelectElement>("lstHobbies");
    private readonly txtDate = this.input("txtDate");
    private readonly txtaComments = this.element<HTMLTextAreaElement>("txtaComments");
    private readonly dlgMessage = this.element<HTMLDialogElement>("dlgMessage");

    constructor() {
        this.configureValidations();
        this.element<HTMLButtonElement>("btnSave").addEventListener("click", () => this.save());
        this.element<HTMLButtonElement>("btnCancel").addEventListener("click", () => this.cancel());
        this.element<HTMLButtonElement>("btnCloseDialog").addEventListener("click", () => this.dlgMessage.close());
    }

    // ------------------------------------------------------------------
    // Configuración de los campos (se ejecuta una sola vez)
    // ------------------------------------------------------------------

    private configureValidations(): void {
        InputFilter.digitsOnly(ContactValidator.ID_MAX_LENGTH).applyTo(this.txtId);
        InputFilter.lettersAndSpaces(ContactValidator.NAME_MAX_LENGTH).applyTo(this.txtFullName);
        InputFilter.digitsOnly(ContactValidator.PHONE_LENGTH).applyTo(this.txtCellPhoneNumber);
        this.installDateMask();
        this.validateOnBlur(this.txtEmail, () => this.validateEmail());
        this.validateOnBlur(this.txtDate, () => this.validateBirthDate());
    }

    /** Solo deja escribir dígitos y pone las barras automáticamente: 01012000 -> 01/01/2000 */
    private installDateMask(): void {
        this.txtDate.addEventListener("input", () => {
            const digits = this.txtDate.value.replace(/\D/g, "").slice(0, 8);
            let masked = digits.slice(0, 2);
            if (digits.length > 2) masked += "/" + digits.slice(2, 4);
            if (digits.length > 4) masked += "/" + digits.slice(4);
            this.txtDate.value = masked;
        });
    }

    /** Al salir del campo solo se pinta el borde; el mensaje completo sale al presionar SAVE. */
    private validateOnBlur(field: HTMLInputElement, validation: () => string | null): void {
        field.addEventListener("blur", () => {
            if (/[\p{L}\d]/u.test(field.value)) {
                validation();
            }
        });
    }

    // ------------------------------------------------------------------
    // Validaciones: cada método pinta el borde y devuelve el error, si hay
    // ------------------------------------------------------------------

    private validateForm(): string[] {
        return [
            this.validateId(),
            this.validateFullName(),
            this.validateEmail(),
            this.validateCellPhone(),
            this.validateBirthDate()
        ].filter((error): error is string => error !== null);
    }

    private validateId(): string | null {
        const id = this.txtId.value.trim();
        if (id === "") return this.markInvalid(this.txtId, "El campo id es obligatorio.");
        if (!ContactValidator.isValidId(id)) return this.markInvalid(this.txtId, "El id debe ser un número mayor que 0.");
        return this.markValid(this.txtId);
    }

    private validateFullName(): string | null {
        const fullName = this.txtFullName.value.trim();
        if (fullName === "") return this.markInvalid(this.txtFullName, "El campo Full Name es obligatorio.");
        if (!ContactValidator.isValidName(fullName)) {
            return this.markInvalid(this.txtFullName, "Full Name solo admite letras y un único espacio entre palabras.");
        }
        return this.markValid(this.txtFullName);
    }

    private validateEmail(): string | null {
        const email = this.txtEmail.value.trim();
        if (email === "") return this.markInvalid(this.txtEmail, "El campo Email es obligatorio.");
        if (!ContactValidator.isValidEmail(email)) {
            return this.markInvalid(this.txtEmail,
                `El Email "${email}" no tiene un formato válido (ejemplo: usuario@espe.edu.ec).`);
        }
        return this.markValid(this.txtEmail);
    }

    private validateCellPhone(): string | null {
        const phone = this.txtCellPhoneNumber.value.trim();
        if (phone === "") return this.markInvalid(this.txtCellPhoneNumber, "El campo Cell Phone Number es obligatorio.");
        if (!ContactValidator.isValidPhone(phone)) {
            return this.markInvalid(this.txtCellPhoneNumber,
                `El celular debe tener ${ContactValidator.PHONE_LENGTH} dígitos y empezar con 09 (tiene ${phone.length}).`);
        }
        return this.markValid(this.txtCellPhoneNumber);
    }

    private validateBirthDate(): string | null {
        try {
            const birthDate = ContactValidator.parseBirthDate(this.txtDate.value);
            const result = this.markValid(this.txtDate);
            this.txtDate.title = `Edad: ${ContactValidator.calculateAge(birthDate)} años`;
            return result;
        } catch (error) {
            return this.markInvalid(this.txtDate, (error as Error).message);
        }
    }

    // ------------------------------------------------------------------
    // Retroalimentación visual
    // ------------------------------------------------------------------

    private markInvalid(field: HTMLElement, message: string): string {
        field.classList.remove("valid");
        field.classList.add("invalid");
        field.title = message;
        return message;
    }

    private markValid(field: HTMLElement): null {
        field.classList.remove("invalid");
        field.classList.add("valid");
        field.title = "";
        return null;
    }

    private restoreDefaultBorders(): void {
        for (const field of this.validatedFieldsInOrder()) {
            field.classList.remove("valid", "invalid");
        }
    }

    private showDialog(title: string, message: string, isError: boolean): void {
        this.element("dlgTitle").textContent = title;
        this.element("dlgText").textContent = message;
        this.dlgMessage.classList.toggle("error", isError);
        this.dlgMessage.showModal();
    }

    private showValidationErrors(errors: string[]): void {
        this.showDialog("Datos inválidos",
            "No se puede guardar el contacto. Corrija lo siguiente:\n\n• " + errors.join("\n• "), true);
        this.dlgMessage.addEventListener("close", () => {
            this.validatedFieldsInOrder().find((field) => field.classList.contains("invalid"))?.focus();
        }, { once: true });
    }

    private validatedFieldsInOrder(): HTMLInputElement[] {
        return [this.txtId, this.txtFullName, this.txtEmail, this.txtCellPhoneNumber, this.txtDate];
    }

    // ------------------------------------------------------------------
    // Construcción del modelo (solo se llama con datos ya validados)
    // ------------------------------------------------------------------

    private buildContact(): Contact {
        const hobbies = Array.from(this.lstHobbies.selectedOptions).map((option) => option.value);
        return new Contact(
            Number(this.txtId.value.trim()),
            this.txtFullName.value.trim(),
            this.txtEmail.value.trim(),
            this.txtCellPhoneNumber.value.trim(),
            this.txtInstagram.value.trim(),
            this.txtFacebook.value.trim(),
            this.chkIsKnow.checked,
            this.cmbTypeOfContact.value,
            this.cmbGender.value,
            hobbies,
            ContactValidator.parseBirthDate(this.txtDate.value),
            this.txtaComments.value.trim()
        );
    }

    // ------------------------------------------------------------------
    // Eventos de los botones
    // ------------------------------------------------------------------

    private save(): void {
        const errors = this.validateForm();
        if (errors.length > 0) {
            this.showValidationErrors(errors);
            return;
        }
        const contact = this.buildContact();
        this.showDialog("Contacto guardado", contact.toString(), false);
        this.clearForm();
    }

    private cancel(): void {
        if (!this.hasAnyInput()) {
            this.clearForm();
            return;
        }
        if (window.confirm("¿Desea descartar los datos ingresados?")) {
            this.clearForm();
        }
    }

    // ------------------------------------------------------------------
    // Limpieza del formulario (botón CANCEL y después de guardar)
    // ------------------------------------------------------------------

    private hasAnyInput(): boolean {
        const textFields = [this.txtId, this.txtFullName, this.txtEmail, this.txtCellPhoneNumber,
            this.txtInstagram, this.txtFacebook, this.txtDate];
        return textFields.some((field) => field.value.trim() !== "")
            || this.txtaComments.value.trim() !== ""
            || this.chkIsKnow.checked
            || this.lstHobbies.selectedOptions.length > 0;
    }

    private clearForm(): void {
        this.element<HTMLFormElement>("frmContact").reset();
        this.restoreDefaultBorders();
        this.txtDate.title = "Formato dd/MM/aaaa";
        this.txtId.focus();
    }

    private input(id: string): HTMLInputElement {
        return this.element<HTMLInputElement>(id);
    }

    private element<T extends HTMLElement>(id: string): T {
        const found = document.getElementById(id);
        if (!found) {
            throw new Error(`No existe el elemento #${id} en index.html`);
        }
        return found as T;
    }
}
