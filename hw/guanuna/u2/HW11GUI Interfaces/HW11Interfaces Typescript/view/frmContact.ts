import { Contact } from '../model/contact.js';

export class FrmContacts {
    constructor() {
        const btnSave = document.getElementById("btnSave") as HTMLButtonElement;
        const btnCancel = document.getElementById("btnCancel") as HTMLButtonElement;

        btnSave.addEventListener("click", () => this.saveContact());
        btnCancel.addEventListener("click", () => {
            document.getElementById("screen-form")?.classList.remove("active");
            document.getElementById("screen-menu")?.classList.add("active");
        });
    }

    private saveContact() {
        const txtId = document.getElementById("txtId") as HTMLInputElement;
        const txtFullName = document.getElementById("txtFullName") as HTMLInputElement;
        const txtEmail = document.getElementById("txtEmail") as HTMLInputElement;
        const txtCellphone = document.getElementById("txtCellphone") as HTMLInputElement;
        const txtBirthDate = document.getElementById("txtBirthDate") as HTMLInputElement;

        // 1. Validar ID
        if (txtId.value.trim() === "" || isNaN(parseInt(txtId.value.trim()))) {
            alert("Error: El ID debe ser un número entero.");
            return;
        }

        // 2. Validar Nombre
        if (!/^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$/.test(txtFullName.value.trim())) {
            alert("Error: El nombre solo debe contener letras y espacios.");
            return;
        }

        // 3. Validar Email
        if (!/^[\w\-\.]+@([\w\-]+\.)+[\w\-]{2,4}$/.test(txtEmail.value.trim())) {
            alert("Error: Ingrese un correo electrónico válido.");
            return;
        }

        // 4. Validar Celular
        if (!/^\d{10}$/.test(txtCellphone.value.trim())) {
            alert("Error: El celular debe tener 10 dígitos numéricos.");
            return;
        }

        // 5. Validar Fecha
        if (!txtBirthDate.value) {
            alert("Error: Debe seleccionar una fecha de nacimiento.");
            return;
        }

        // Recolectar Hobbies
        const hobbiesSelect = document.getElementById("lstHobbies") as HTMLSelectElement;
        const hobbies: string[] = Array.from(hobbiesSelect.selectedOptions).map(opt => opt.value);

        // Crear el objeto
        const contact = new Contact(
            parseInt(txtId.value),
            txtFullName.value,
            txtEmail.value,
            txtCellphone.value,
            (document.getElementById("txtInstagram") as HTMLInputElement).value,
            (document.getElementById("txtFacebook") as HTMLInputElement).value,
            (document.getElementById("chkIsKnown") as HTMLInputElement).checked,
            (document.getElementById("cmbType") as HTMLSelectElement).value,
            (document.getElementById("cmbGender") as HTMLSelectElement).value,
            hobbies,
            new Date(txtBirthDate.value),
            (document.getElementById("txaComments") as HTMLTextAreaElement).value
        );

        alert("✅ Contacto guardado:\n\n" + contact.toString());

        // Volver al menú
        document.getElementById("screen-form")?.classList.remove("active");
        document.getElementById("screen-menu")?.classList.add("active");
    }
}