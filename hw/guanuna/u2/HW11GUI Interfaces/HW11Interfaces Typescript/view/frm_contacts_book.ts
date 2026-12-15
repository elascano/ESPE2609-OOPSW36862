import { FrmContacts } from './frmContact'; 

export class FrmContactsBook {
    constructor() {
        const menuAbout = document.getElementById("menu-about");
        const menuExit = document.getElementById("menu-exit");
        const menuAdd = document.getElementById("menu-add");

        if (menuAbout) menuAbout.addEventListener("click", () => alert("Cristopher's Contact Book\nVersión 0.9.0"));
        if (menuExit) menuExit.addEventListener("click", () => alert("Saliendo..."));

        if (menuAdd) {
            menuAdd.addEventListener("click", () => {
                document.getElementById("screen-menu")?.classList.remove("active");
                document.getElementById("screen-form")?.classList.add("active");
                new FrmContacts(); // Aquí se abre el formulario
            });
        }
    }
}