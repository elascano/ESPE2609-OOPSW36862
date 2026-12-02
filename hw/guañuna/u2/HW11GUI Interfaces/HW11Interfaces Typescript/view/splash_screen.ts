import { FrmLogin } from './frm_login.js';

export class SplashScreen {
    constructor() {
        const btnContinue = document.getElementById("btn-continue") as HTMLButtonElement;
        btnContinue.addEventListener("click", () => {
            this.ocultarPantalla("screen-splash");
            document.getElementById("screen-login")?.classList.add("active");
            new FrmLogin();
        });
    }

    private ocultarPantalla(id: string) {
        document.getElementById(id)?.classList.remove("active");
    }
}

// Inicializar
new SplashScreen();