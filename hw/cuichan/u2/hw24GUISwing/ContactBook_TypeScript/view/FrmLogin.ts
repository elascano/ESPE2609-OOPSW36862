class FrmLogin {
  private static readonly VALID_USER = "Leslye";
  private static readonly VALID_PASSWORD = "Cuichan";
  private static readonly USER_TYPES = ["Manager", "Friend"];

  constructor(private container: HTMLElement) {
    this.buildUI();
  }

  private buildUI(): void {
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
      if (e.key === "Enter") this.login();
    });
    document.getElementById("btnCancel")?.addEventListener("click", () => window.close());
  }

  private login(): void {
    const user = (document.getElementById("txtUserName") as HTMLInputElement).value.trim();
    const password = (document.getElementById("pwPassword") as HTMLInputElement).value;
    if (user === FrmLogin.VALID_USER && password === FrmLogin.VALID_PASSWORD) {
      new FrmContactsBook(this.container);
    } else {
      alert("User or password are wrong");
    }
  }
}