/** Search screen: filters, results in a table, view / edit / delete. */

function buildSearchView(app: App): HTMLElement {
    const controller = app.contacts;
    const txtSearch = h("input", { type: "text", maxLength: 60, title: "Letters, numbers and . _ @ % + - (max. 60)" });
    restrictInput(txtSearch, /[\p{L}0-9 ._@%+\-]/u, 60);
    const cmbField = h("select", {}, ...["All fields", "ID", "Full Name", "Email", "Cell Phone"].map((f) => h("option", {}, f)));
    const cmbType = h("select", {}, h("option", { value: "" }, "All types"),
        ...CONTACT_TYPES.map((t) => h("option", { value: t }, t)));
    const cmbGender = h("select", {}, h("option", { value: "" }, "All genders"),
        h("option", { value: "M" }, "Male"), h("option", { value: "F" }, "Female"));
    const lblMessage = h("div", { class: "error-text" }, "\u00A0");
    const lblCount = h("div", {}, "\u00A0");

    const btnView = h("button", { type: "button", onclick: () => viewSelected() }, "View details");
    const btnEdit = h("button", { type: "button", onclick: () => editSelected() }, "Edit");
    const btnDelete = h("button", { type: "button", onclick: () => deleteSelected() }, "Delete");
    const updateButtons = (): void => {
        const enabled = table.selectedRow() !== null;
        btnView.disabled = btnEdit.disabled = btnDelete.disabled = !enabled;
    };
    const table = makeTable(["ID", "Full Name", "Email", "Cell Phone", "Instagram", "Facebook", "Known", "Type",
        "Gender", "Birth Date", "Hobbies"], updateButtons, () => viewSelected());

    const selected = (): Contact | undefined => {
        const row = table.selectedRow();
        if (!row) {
            showWarning("Select a contact in the table first.");
            return undefined;
        }
        return controller.findById(Number(row[0]));
    };
    const viewSelected = (): void => {
        const c = selected();
        if (!c) { return; }
        showInfo(`ID: ${c.id}\nFull Name: ${c.fullName}\nEmail: ${c.email}\nCell Phone: ${c.cellPhoneNumber}\n`
            + `Instagram: ${c.instagram}\nFacebook: ${c.facebook}\nKnown: ${c.isKnown ? "Yes" : "No"}\n`
            + `Type: ${c.type}\nGender: ${genderName(c)}\n`
            + `Birth Date: ${c.birthDate} (${ageOf(parseDate(c.birthDate) as Date)} years)\n`
            + `Hobbies: ${c.hobbies.join(", ")}\nComments: ${c.comments}`);
    };
    const editSelected = (): void => {
        const c = selected();
        if (c) { app.showEdit(c); }
    };
    const deleteSelected = (): void => {
        const c = selected();
        if (c && confirmAction(`Delete ${c.fullName}?`)) {
            controller.delete(c.id);
            search();
        }
    };

    const search = (): void => {
        const text = txtSearch.value.trim();
        const field = cmbField.value;
        let error: string | null = null;
        if (!isValidSearchText(text)) {
            error = "Search text has invalid characters.";
        } else if (field === "ID" && text !== "" && !/^[0-9]{1,9}$/.test(text)) {
            error = "To search by ID type only numbers.";
        } else if (field === "Cell Phone" && text !== "" && !/^[0-9]{1,10}$/.test(text)) {
            error = "To search by Cell Phone type only numbers.";
        }
        markInvalid(txtSearch, error !== null);
        lblMessage.textContent = error ?? "\u00A0";
        if (error) {
            txtSearch.focus();
            return;
        }
        const found = controller.search(field, text, cmbType.value, cmbGender.value);
        table.setRows(found.map((c): Cell[] => [c.id, c.fullName, c.email, c.cellPhoneNumber, c.instagram, c.facebook,
            c.isKnown ? "Yes" : "No", c.type, genderName(c), c.birthDate, c.hobbies.join(", ")]));
        lblCount.textContent = `${found.length} contact(s) found`;
    };
    const clear = (): void => {
        txtSearch.value = "";
        cmbField.selectedIndex = 0;
        cmbType.selectedIndex = 0;
        cmbGender.selectedIndex = 0;
        markInvalid(txtSearch, false);
        search();
    };

    const filters = h("form", { class: "filters", onsubmit: (e: Event) => { e.preventDefault(); search(); } },
        h("label", { class: "inline" }, "Search:", txtSearch), h("label", { class: "inline" }, "in", cmbField),
        cmbType, cmbGender,
        h("button", { type: "submit" }, "Search"),
        h("button", { type: "button", onclick: clear }, "Clear"));
    const buttons = h("div", { class: "buttons" }, btnView,
        app.isManager ? btnEdit : null, app.isManager ? btnDelete : null,
        h("button", { type: "button", onclick: () => app.showMenu() }, "Menu"));
    const view = h("div", { class: "card wide" }, titleBar("SEARCH CONTACTS"), filters,
        h("div", { class: "info-row" }, lblMessage, lblCount), table.el, buttons);
    search();
    return view;
}
