import { LoginValidator } from "../utils/LoginValidator";
import { ScreenManager } from "./ScreenManager";

/**
 * Pantalla de inicio de sesión.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
export class FrmLogin {
    private readonly txtUserName = document.getElementById("txtUserName") as HTMLInputElement;
    private readonly pwdPassword = document.getElementById("pwdPassword") as HTMLInputElement;
    private readonly cmbUserType = document.getElementById("cmbUserType") as HTMLSelectElement;
    private readonly lblLoginMessage = document.getElementById("lblLoginMessage") as HTMLElement;

    constructor(private readonly onLogin: (userName: string, userType: string) => void, onCancel: () => void) {
        document.getElementById("frmLogin")!.addEventListener("submit", (event) => {
            event.preventDefault();
            this.login();
        });
        document.getElementById("btnLoginCancel")!.addEventListener("click", onCancel);
    }

    public show(): void {
        (document.getElementById("frmLogin") as HTMLFormElement).reset();
        this.lblLoginMessage.textContent = "";
        ScreenManager.show("loginScreen", "Login to Contacts");
        this.txtUserName.focus();
    }

    private login(): void {
        const userName = this.txtUserName.value.trim();
        const password = this.pwdPassword.value;
        if (userName === "" || password === "") {
            this.showMessage("Ingrese el usuario y la contraseña.");
            (userName === "" ? this.txtUserName : this.pwdPassword).focus();
            return;
        }
        if (LoginValidator.isValid(userName, password)) {
            this.onLogin(userName, this.cmbUserType.value);
            return;
        }
        this.pwdPassword.value = "";
        this.showMessage("Usuario o contraseña incorrectos.");
        this.txtUserName.select();
    }

    private showMessage(message: string): void {
        this.lblLoginMessage.textContent = message;
    }
}
