// @author Andrés Pachacama, ByteWorks, @ESPE
import { PencilController } from "../controller/PencilController";
import { Pencil } from "../model/Pencil";

export class FrmPencil {
    private controller: PencilController;
    private txtId: HTMLInputElement;
    private txtDescription: HTMLInputElement;
    private txtQuantity: HTMLInputElement;
    private txtUnitPrice: HTMLInputElement;
    private txtThreshold: HTMLInputElement;
    private lblMessage: HTMLElement;
    private tblPencils: HTMLTableSectionElement;

    constructor() {
        this.controller = new PencilController();
        this.txtId = this.input("txtId");
        this.txtDescription = this.input("txtDescription");
        this.txtQuantity = this.input("txtQuantity");
        this.txtUnitPrice = this.input("txtUnitPrice");
        this.txtThreshold = this.input("txtThreshold");
        this.lblMessage = document.getElementById("lblMessage") as HTMLElement;
        this.tblPencils = document.querySelector("#tblPencils tbody") as HTMLTableSectionElement;
        this.addEvents();
        this.showTable(this.controller.findAll());
    }

    private input(id: string): HTMLInputElement {
        return document.getElementById(id) as HTMLInputElement;
    }

    private addEvents(): void {
        this.button("btnCreate", () => this.btnCreateClick());
        this.button("btnFind", () => this.btnFindClick());
        this.button("btnUpdate", () => this.btnUpdateClick());
        this.button("btnDelete", () => this.btnDeleteClick());
        this.button("btnList", () => this.btnListClick());
        this.button("btnClear", () => this.clearFields());
    }

    private button(id: string, action: () => void): void {
        document.getElementById(id)?.addEventListener("click", action);
    }

    private btnCreateClick(): void {
        this.showMessage(this.controller.create(this.txtId.value, this.txtDescription.value, this.txtQuantity.value, this.txtUnitPrice.value));
        this.showTable(this.controller.findAll());
    }

    private btnFindClick(): void {
        const pencil = this.controller.findById(this.txtId.value);
        if (!pencil) {
            this.showMessage("No se encontró un lápiz con ese id.");
            this.showTable([]);
            return;
        }
        this.txtDescription.value = pencil.getDescription();
        this.txtQuantity.value = String(pencil.getQuantity());
        this.txtUnitPrice.value = String(pencil.getUnitPrice());
        this.showMessage(`Lápiz encontrado. Valor total: $${pencil.getTotalValue().toFixed(2)}`);
        this.showTable([pencil]);
    }

    private btnUpdateClick(): void {
        this.showMessage(this.controller.update(this.txtId.value, this.txtDescription.value, this.txtQuantity.value, this.txtUnitPrice.value));
        this.showTable(this.controller.findAll());
    }

    private btnDeleteClick(): void {
        if (!confirm(`¿Eliminar el lápiz con id ${this.txtId.value}?`)) {
            return;
        }
        this.showMessage(this.controller.delete(this.txtId.value, this.txtThreshold.value));
        this.showTable(this.controller.findAll());
    }

    private btnListClick(): void {
        const pencils = this.controller.findAll();
        const total = pencils.reduce((sum, pencil) => sum + pencil.getTotalValue(), 0);
        this.showMessage(`${pencils.length} lápices. Valor del inventario: $${total.toFixed(2)}`);
        this.showTable(pencils);
    }

    private clearFields(): void {
        this.txtId.value = "";
        this.txtDescription.value = "";
        this.txtQuantity.value = "";
        this.txtUnitPrice.value = "";
        this.txtThreshold.value = "5";
        this.showMessage("");
    }

    private showMessage(message: string): void {
        this.lblMessage.textContent = message;
    }

    private showTable(pencils: Pencil[]): void {
        this.tblPencils.innerHTML = "";
        pencils.forEach(pencil => {
            const row = this.tblPencils.insertRow();
            row.insertCell().textContent = String(pencil.getId());
            row.insertCell().textContent = pencil.getDescription();
            row.insertCell().textContent = String(pencil.getQuantity());
            row.insertCell().textContent = pencil.getUnitPrice().toFixed(2);
            row.insertCell().textContent = pencil.getTotalValue().toFixed(2);
        });
    }
}
