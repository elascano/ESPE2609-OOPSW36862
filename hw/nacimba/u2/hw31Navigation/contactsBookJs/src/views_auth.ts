/** Splash screen and login screen. */

const MAX_ATTEMPTS = 3;

/** Loads the data with a progress bar and then enables CONTINUE. */
function showSplashScreen(app: App): void {
    const status = h("div", { class: "splash-status" }, "Starting...");
    const bar = h("div", { class: "progress-bar" });
    const percent = h("div", { class: "progress-text" }, "0%");
    const btnContinue = h("button", { disabled: true, onclick: () => app.showLogin() }, "CONTINUE");
    const splash = h("div", { class: "splash" },
        h("h1", {}, "Mateo's Contact Book"),
        h("div", { class: "subtitle" }, "OOP TypeScript Developers for fun"),
        status,
        h("div", { class: "progress" }, bar, percent),
        h("div", { class: "buttons" }, btnContinue,
            h("button", { onclick: () => app.exit() }, "EXIT")),
        h("div", { class: "splash-footer" }, h("span", {}, "(C) 2026"), h("span", {}, "0.9.0")));
    app.show("Welcome", h("div", { class: "splash-page" }, splash));

    let value = 0;
    const timer = window.setInterval(() => {
        value += 2;
        bar.style.width = `${value}%`;
        percent.textContent = `${value}%`;
        if (value === 20) {
            status.textContent = "Loading users...";
        } else if (value === 60) {
            status.textContent = "Loading contacts...";
        } else if (value >= 100) {
            window.clearInterval(timer);
            status.textContent = "Ready";
            btnContinue.disabled = false;
            btnContinue.focus();
        }
    }, 30);
    app.onLeave(() => window.clearInterval(timer));
}

function buildLoginView(app: App): HTMLElement {
    let attempts = 0;
    const txtUser = h("input", { type: "text", maxLength: 20, autocomplete: "off", title: "3 to 20 letters, numbers or _" });
    const txtPassword = h("input", { type: "password", maxLength: 20, title: "4 to 20 characters, no spaces" });
    const chkShow = h("input", { type: "checkbox", onchange: () => {
        txtPassword.type = chkShow.checked ? "text" : "password";
    } });
    const cmbType = h("select", {}, h("option", {}, MANAGER), h("option", {}, FRIEND));
    const lblMessage = h("div", { class: "error-text" }, "\u00A0");
    restrictInput(txtUser, /[A-Za-z0-9_]/, 20);
    restrictInput(txtPassword, /\S/, 20);

    const btnLogin = h("button", { type: "submit" }, "Login");
    const form = h("form", { class: "login-form", onsubmit: (e: Event) => {
        e.preventDefault();
        const userOk = isValidUserName(txtUser.value);
        const passwordOk = isValidPassword(txtPassword.value);
        markInvalid(txtUser, !userOk);
        markInvalid(txtPassword, !passwordOk);
        if (!userOk) {
            lblMessage.textContent = "User name: 3 to 20 letters, numbers or _";
            txtUser.focus();
            return;
        }
        if (!passwordOk) {
            lblMessage.textContent = "Password: 4 to 20 characters, no spaces";
            txtPassword.focus();
            return;
        }
        const logged = app.users.authenticate(txtUser.value, txtPassword.value, cmbType.value);
        if (logged) {
            app.loggedIn(logged);
            return;
        }
        attempts++;
        txtPassword.value = "";
        if (attempts >= MAX_ATTEMPTS) {
            lblMessage.textContent = "Too many wrong attempts. Login is blocked: reload the page to try again.";
            [txtUser, txtPassword, cmbType, btnLogin].forEach((el) => { (el as HTMLInputElement).disabled = true; });
            return;
        }
        lblMessage.textContent = `User, password or type are wrong (attempt ${attempts} of ${MAX_ATTEMPTS})`;
        txtPassword.focus();
    } },
        h("label", {}, "User Name:", txtUser),
        h("label", {}, "Password:", txtPassword),
        h("label", { class: "inline" }, chkShow, "Show password"),
        h("label", {}, "Type:", cmbType),
        lblMessage,
        h("div", { class: "buttons" }, btnLogin,
            h("button", { type: "button", onclick: () => app.exit() }, "Cancel")));
    window.setTimeout(() => txtUser.focus(), 0);
    return h("div", { class: "card narrow" }, titleBar("LOGIN TO CONTACTS"), form);
}
