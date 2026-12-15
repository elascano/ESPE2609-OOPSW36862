/** Add / edit contact. Every field is restricted while typing and validated on blur and on Save. */

interface Rule {
    element: HTMLElement;
    check: () => string | null;
}

function buildContactForm(app: App, editing: Contact | null): HTMLElement {
    const controller = app.contacts;
    const ignoreId = editing ? editing.id : -1;

    const txtId = h("input", { type: "text", inputMode: "numeric", maxLength: 9, title: "Numbers only, greater than 0" });
    const txtFullName = h("input", { type: "text", maxLength: 60, title: "Name and last name. Ex: Matias Paucar" });
    const txtEmail = h("input", { type: "text", maxLength: 100, title: "Ex: user@espe.edu.ec" });
    const txtPhone = h("input", { type: "text", inputMode: "numeric", maxLength: 10, title: "10 digits starting with 09" });
    const txtInstagram = h("input", { type: "text", maxLength: 30, title: "Optional. Letters, numbers, '.' and '_'" });
    const txtFacebook = h("input", { type: "text", maxLength: 50, title: "Optional. At least 5 letters, numbers or '.'" });
    const chkKnown = h("input", { type: "checkbox" });
    const cmbType = h("select", {}, h("option", { value: "" }, "-- Select --"),
        ...CONTACT_TYPES.map((t) => h("option", { value: t }, t)));
    const rdoMale = h("input", { type: "radio", name: "gender", value: "M" });
    const rdoFemale = h("input", { type: "radio", name: "gender", value: "F" });
    const pnlGender = h("div", { class: "options" },
        h("label", { class: "inline" }, rdoMale, "Male"), h("label", { class: "inline" }, rdoFemale, "Female"));
    const txtBirth = h("input", { type: "text", maxLength: 10, placeholder: "dd/MM/yyyy", title: "Format dd/MM/yyyy. Ex: 25/03/2007" });
    const hobbyBoxes = HOBBIES.map((hobby) => h("input", { type: "checkbox", value: hobby }));
    const pnlHobbies = h("div", { class: "options hobbies" },
        ...hobbyBoxes.map((box) => h("label", { class: "inline" }, box, box.value)));
    const txaComments = h("textarea", { rows: 4, maxLength: MAX_COMMENTS });
    const lblCount = h("div", { class: "counter" }, `0/${MAX_COMMENTS}`);
    const lblStatus = h("div", { class: "error-text" }, "\u00A0");

    restrictInput(txtId, /[0-9]/, 9);
    restrictInput(txtFullName, /[\p{L} ]/u, 60);
    restrictInput(txtEmail, /[A-Za-z0-9._%+@-]/, 100);
    restrictInput(txtPhone, /[0-9]/, 10);
    restrictInput(txtInstagram, /[A-Za-z0-9._]/, 30);
    restrictInput(txtFacebook, /[A-Za-z0-9.]/, 50);
    restrictInput(txtBirth, /[0-9/]/, 10);
    restrictInput(txaComments, /[\s\S]/, MAX_COMMENTS);
    txaComments.addEventListener("input", () => {
        lblCount.textContent = `${txaComments.value.length}/${MAX_COMMENTS}`;
    });

    const err = (ok: boolean, message: string): string | null => (ok ? null : message);
    const selectedHobbies = (): string[] => hobbyBoxes.filter((b) => b.checked).map((b) => b.value);
    const rules: Rule[] = [
        { element: txtId, check: () => {
            if (!isValidId(txtId.value)) { return "- id: only numbers greater than 0 (max 9 digits)"; }
            if (!editing && controller.existsId(Number(txtId.value))) { return "- id: this id already exists"; }
            return null;
        } },
        { element: txtFullName, check: () => err(isValidFullName(txtFullName.value),
            "- Full Name: name and last name, only letters (min. 2 each)") },
        { element: txtEmail, check: () => {
            if (!isValidEmail(txtEmail.value)) { return "- Email: invalid format (ex: user@espe.edu.ec)"; }
            return controller.existsEmail(txtEmail.value, ignoreId) ? "- Email: already used by another contact" : null;
        } },
        { element: txtPhone, check: () => {
            if (!isValidCellPhone(txtPhone.value)) { return "- Cell Phone Number: 10 digits starting with 09"; }
            return controller.existsCellPhone(txtPhone.value, ignoreId)
                ? "- Cell Phone Number: already used by another contact" : null;
        } },
        { element: txtInstagram, check: () => err(isValidInstagram(txtInstagram.value),
            "- Instagram: only letters, numbers, '.' and '_'") },
        { element: txtFacebook, check: () => err(isValidFacebook(txtFacebook.value),
            "- Facebook: at least 5 characters (letters, numbers and '.')") },
        { element: cmbType, check: () => err(cmbType.value !== "", "- Type: choose a type of contact") },
        { element: pnlGender, check: () => err(rdoMale.checked || rdoFemale.checked, "- Gender: choose male or female") },
        { element: txtBirth, check: () => err(isValidBirthDate(txtBirth.value),
            "- Birth Date: real date in format dd/MM/yyyy, not in the future") },
        { element: pnlHobbies, check: () => err(selectedHobbies().length > 0, "- Hobbies: choose at least one") },
        { element: txaComments, check: () => err(isValidComments(txaComments.value),
            `- Comments: maximum ${MAX_COMMENTS} characters`) },
    ];
    for (const rule of rules) {
        const live = rule.element.tagName === "INPUT" || rule.element.tagName === "TEXTAREA"
            || rule.element.tagName === "SELECT";
        if (live) {
            rule.element.addEventListener("blur", () => markInvalid(rule.element, rule.check() !== null));
        }
    }

    const validateFields = (): string[] => {
        const errors: string[] = [];
        let first: HTMLElement | null = null;
        for (const rule of rules) {
            const error = rule.check();
            markInvalid(rule.element, error !== null);
            if (error) {
                errors.push(error);
                first = first ?? rule.element;
            }
        }
        (first as HTMLElement | null)?.scrollIntoView({ block: "center" });
        return errors;
    };

    const clearForm = (): void => {
        [txtId, txtFullName, txtEmail, txtPhone, txtInstagram, txtFacebook, txtBirth].forEach((i) => { i.value = ""; });
        chkKnown.checked = false;
        cmbType.value = "";
        rdoMale.checked = false;
        rdoFemale.checked = false;
        hobbyBoxes.forEach((b) => { b.checked = false; });
        txaComments.value = "";
        lblCount.textContent = `0/${MAX_COMMENTS}`;
        rules.forEach((r) => markInvalid(r.element, false));
        lblStatus.textContent = "\u00A0";
        txtId.focus();
    };

    const save = (): void => {
        const errors = validateFields();
        if (errors.length > 0) {
            lblStatus.textContent = "Please correct the red fields.";
            showWarning("Please correct the following fields:\n" + errors.join("\n"));
            return;
        }
        const contact: Contact = {
            id: Number(txtId.value),
            fullName: normalizeSpaces(txtFullName.value),
            email: txtEmail.value,
            cellPhoneNumber: txtPhone.value,
            instagram: txtInstagram.value,
            facebook: txtFacebook.value,
            isKnown: chkKnown.checked,
            type: cmbType.value,
            gender: rdoMale.checked ? "M" : "F",
            hobbies: selectedHobbies(),
            birthDate: txtBirth.value,
            comments: txaComments.value.trim(),
        };
        if (editing) {
            controller.update(contact);
            showInfo("Contact updated:\n" + contactToString(contact));
            app.showSearch();
        } else {
            controller.add(contact);
            showInfo("Contact saved:\n" + contactToString(contact));
            clearForm();
        }
    };

    if (editing) {
        txtId.value = String(editing.id);
        txtId.disabled = true;
        txtFullName.value = editing.fullName;
        txtEmail.value = editing.email;
        txtPhone.value = editing.cellPhoneNumber;
        txtInstagram.value = editing.instagram;
        txtFacebook.value = editing.facebook;
        chkKnown.checked = editing.isKnown;
        cmbType.value = editing.type;
        (editing.gender === "M" ? rdoMale : rdoFemale).checked = true;
        txtBirth.value = editing.birthDate;
        txaComments.value = editing.comments;
        lblCount.textContent = `${editing.comments.length}/${MAX_COMMENTS}`;
        hobbyBoxes.forEach((b) => { b.checked = editing.hobbies.includes(b.value); });
    }

    const pickBirthDate = async (): Promise<void> => {
        const today = startOfToday();
        const initial = parseDate(txtBirth.value) ?? new Date(today.getFullYear() - 18, today.getMonth(), Math.min(today.getDate(), 28));
        const chosen = await pickDate(initial, today);
        if (chosen) {
            txtBirth.value = formatDate(chosen);
            markInvalid(txtBirth, false);
        }
    };

    const row = (label: string, field: HTMLElement): HTMLElement =>
        h("div", { class: "form-row" }, h("label", {}, label), h("div", { class: "field" }, field));
    const form = h("form", { class: "contact-form", novalidate: true, onsubmit: (e: Event) => { e.preventDefault(); save(); } },
        row("id:", txtId), row("Full Name:", txtFullName), row("Email:", txtEmail),
        row("Cell Phone Number:", txtPhone), row("Instagram:", txtInstagram), row("Facebook:", txtFacebook),
        row("Known:", h("label", { class: "inline" }, chkKnown, "yes")),
        row("Type:", cmbType), row("Gender:", pnlGender),
        row("Birth Date:", h("div", { class: "date-field" }, txtBirth,
            h("button", { type: "button", onclick: () => { void pickBirthDate(); } }, "Calendar..."))),
        row("Hobbies:", pnlHobbies),
        row("Comments:", h("div", {}, txaComments, lblCount)),
        lblStatus,
        h("div", { class: "buttons" },
            h("button", { type: "submit" }, "Save"),
            editing ? null : h("button", { type: "button", onclick: clearForm }, "Clear"),
            h("button", { type: "button", onclick: () => (editing ? app.showSearch() : app.showMenu()) }, "Cancel"),
            h("button", { type: "button", onclick: () => app.showMenu() }, "Menu")));
    return h("div", { class: "card" }, titleBar(editing ? "EDIT CONTACT" : "ADD CONTACT"), form);
}
