import { ScreenManager } from "./ScreenManager";

/**
 * Pantalla de bienvenida: nombre de la aplicación, equipo, copyright y versión.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
export class ContactsBookSplashScreen {
    public static readonly APP_NAME = "Andres's Contact Book";
    public static readonly TEAM = "ByteWorks Developers";
    public static readonly COPYRIGHT = "(C) 2026";
    public static readonly VERSION = "0.9.0";

    constructor(onContinue: () => void) {
        document.getElementById("lblAppName")!.textContent = ContactsBookSplashScreen.APP_NAME;
        document.getElementById("lblTeam")!.textContent = ContactsBookSplashScreen.TEAM;
        document.getElementById("lblCopyright")!.textContent = ContactsBookSplashScreen.COPYRIGHT;
        document.getElementById("lblVersion")!.textContent = "Version " + ContactsBookSplashScreen.VERSION;
        document.getElementById("btnContinue")!.addEventListener("click", onContinue);
    }

    public show(): void {
        ScreenManager.show("splashScreen", "Contacts Book");
        document.getElementById("btnContinue")!.focus();
    }
}
