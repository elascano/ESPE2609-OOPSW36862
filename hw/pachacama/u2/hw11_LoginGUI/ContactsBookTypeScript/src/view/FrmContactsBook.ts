import { ContactsBookSplashScreen } from "./ContactsBookSplashScreen";
import { FrmContacts } from "./FrmContacts";
import { ScreenManager } from "./ScreenManager";

/**
 * Pantalla principal de la aplicación con la barra de menús.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
export class FrmContactsBook {
    private readonly pnlWelcome = document.getElementById("pnlWelcome") as HTMLElement;
    private readonly pnlContacts = document.getElementById("pnlContacts") as HTMLElement;

    constructor(private readonly frmContacts: FrmContacts, private readonly onLogout: () => void) {
        this.configureMenus();
        this.onClick("itmAbout", () => this.about());
        this.onClick("itmLogout", () => this.logout());
        this.onClick("itmExit", () => this.exit());
        this.onClick("itmAdd", () => this.addContact());
        this.onClick("btnCloseContacts", () => this.closeContactsForm());
    }

    public show(userName: string, userType: string): void {
        document.getElementById("lblWelcome")!.textContent = `Bienvenido, ${userName} (${userType})`;
        this.closeContactsForm();
        ScreenManager.show("bookScreen", `Contacts Book - ${userName} (${userType})`);
    }

    /** Abre o cierra cada menú al hacer clic; un clic fuera los cierra todos. */
    private configureMenus(): void {
        const menus = document.querySelectorAll<HTMLElement>(".menu");
        menus.forEach((menu) => {
            menu.querySelector(".menu-title")!.addEventListener("click", (event) => {
                event.stopPropagation();
                const wasOpen = menu.classList.contains("open");
                menus.forEach((other) => other.classList.remove("open"));
                menu.classList.toggle("open", !wasOpen);
            });
        });
        document.addEventListener("click", () => menus.forEach((menu) => menu.classList.remove("open")));
    }

    private onClick(id: string, action: () => void): void {
        document.getElementById(id)!.addEventListener("click", action);
    }

    private about(): void {
        window.alert(`${ContactsBookSplashScreen.APP_NAME}\n${ContactsBookSplashScreen.TEAM}\n`
            + `${ContactsBookSplashScreen.COPYRIGHT}\nVersion ${ContactsBookSplashScreen.VERSION}`);
    }

    private addContact(): void {
        this.pnlWelcome.hidden = true;
        this.pnlContacts.hidden = false;
        (document.getElementById("txtId") as HTMLInputElement).focus();
    }

    private closeContactsForm(): void {
        this.pnlContacts.hidden = true;
        this.pnlWelcome.hidden = false;
    }

    private logout(): void {
        if (window.confirm("¿Desea cerrar la sesión?")) {
            this.frmContacts.clearForm();
            this.onLogout();
        }
    }

    private exit(): void {
        if (window.confirm("¿Desea salir de la aplicación?")) {
            ScreenManager.show("exitScreen", "Contacts Book");
            window.close();
        }
    }
}
