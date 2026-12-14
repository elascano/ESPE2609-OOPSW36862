import { FrmContactsBook } from './frm_contacts_book.js';

export class FrmLogin {
    constructor() {
        const btnLogin = document.getElementById("btn-login") as HTMLButtonElement;
        const btnCancel = document.getElementById("btn-cancel-login") as HTMLButtonElement;

        btnLogin.addEventListener("click", () => this.validarLogin());
        btnCancel.addEventListener("click", () => alert("Cerrando aplicación..."));
    }

    private validarLogin() {
        const user = (document.getElementById("login-user") as HTMLInputElement).value;
        const pass = (document.getElementById("login-pass") as HTMLInputElement).value;

        if (user === "admin" && pass === "1234") {
            document.getElementById("screen-login")?.classList.remove("active");
            document.getElementById("screen-menu")?.classList.add("active");
            new FrmContactsBook();
        } else {
            alert("Usuario o contraseña incorrectos");
            (document.getElementById("login-pass") as HTMLInputElement).value = "";
            (document.getElementById("login-user") as HTMLInputElement).focus();
        }
    }
}