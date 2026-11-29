"use strict";
class FrmLogin {
    container;
    static VALID_USER = "Leslye";
    static VALID_PASSWORD = "Cuichan";
    static USER_TYPES = ["Manager", "Friend"];
    constructor(container) {
        this.container = container;
        this.buildUI();
    }
    buildUI() {
        const options = FrmLogin.USER_TYPES.map((t) => `<option value="${t}">${t}</option>`).join("");
        this.container.innerHTML = `
      <div class="window login-window">
        <h2>LOGIN TO CONTACTS</h2>
        <div class="login-grid">
          <label for="txtUserName">User Name:</label>
          <input id="txtUserName" type="text" />

          <label for="pwPassword">Password:</label>
          <input id="pwPassword" type="password" />

          <label for="cmbUserType">Type:</label>
          <select id="cmbUserType">${options}</select>
        </div>
        <div class="pnl-buttons">
          <button id="btnLogin" type="button">Login</button>
          <button id="btnCancel" type="button">Cancel</button>
        </div>
      </div>`;
        document.getElementById("btnLogin")?.addEventListener("click", () => this.login());
        document.getElementById("pwPassword")?.addEventListener("keydown", (e) => {
            if (e.key === "Enter")
                this.login();
        });
        document.getElementById("btnCancel")?.addEventListener("click", () => window.close());
    }
    login() {
        const user = document.getElementById("txtUserName").value.trim();
        const password = document.getElementById("pwPassword").value;
        if (user === FrmLogin.VALID_USER && password === FrmLogin.VALID_PASSWORD) {
            new FrmContactsBook(this.container);
        }
        else {
            alert("User or password are wrong");
        }
    }
}
