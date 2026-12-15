type FurnitureData = {
    id: number;
    name: string;
    description: string;
    unitPrice: number;
    quantity: number;
    totalPrice: number;
};

class FurnitureView {
    private form = document.getElementById("furnitureForm") as HTMLFormElement;
    private priceInput = document.getElementById("unitPrice") as HTMLInputElement;
    private quantityInput = document.getElementById("quantity") as HTMLInputElement;
    private totalInput = document.getElementById("totalPrice") as HTMLInputElement;
    private table = document.getElementById("furnitureTable") as HTMLTableSectionElement;
    private message = document.getElementById("message") as HTMLParagraphElement;

    constructor() {
        document.getElementById("createButton")?.addEventListener("click", () => this.createFurniture());
        document.getElementById("listButton")?.addEventListener("click", () => this.listFurniture());
        document.getElementById("findButton")?.addEventListener("click", () => this.findFurniture());
        document.getElementById("updateButton")?.addEventListener("click", () => this.updateFurniture());
        document.getElementById("deleteButton")?.addEventListener("click", () => this.deleteFurniture());
        document.getElementById("clearButton")?.addEventListener("click", () => this.clearForm());
        this.priceInput.addEventListener("input", () => this.calculateTotal());
        this.quantityInput.addEventListener("input", () => this.calculateTotal());
        this.form.addEventListener("submit", event => event.preventDefault());
    }

    private getText(id: string): string {
        return (document.getElementById(id) as HTMLInputElement).value.trim();
    }

    private showMessage(text: string, error = false): void {
        this.message.textContent = text;
        this.message.className = error ? "error" : "";
    }

    private calculateTotal(): void {
        const unitPrice = Number(this.priceInput.value);
        const quantity = Number(this.quantityInput.value);
        const total = unitPrice * quantity;
        this.totalInput.value = Number.isFinite(total) ? total.toFixed(2) : "0.00";
    }

    private getId(): number | null {
        const value = this.getText("id");
        const id = Number(value);
        if (!value || !Number.isSafeInteger(id) || id <= 0) {
            this.showMessage("Enter a positive whole number for Furniture ID.", true);
            return null;
        }
        return id;
    }

    private getFurniture(): FurnitureData | null {
        const id = this.getId();
        if (id === null) return null;

        const name = this.getText("name");
        const description = this.getText("description");
        const priceText = this.getText("unitPrice");
        const quantityText = this.getText("quantity");
        const unitPrice = Number(priceText);
        const quantity = Number(quantityText);

        if (!name || !description) {
            this.showMessage("Enter the name and description.", true);
            return null;
        }
        if (!priceText || !Number.isFinite(unitPrice) || unitPrice < 0) {
            this.showMessage("Enter a valid unit price.", true);
            return null;
        }
        if (!quantityText || !Number.isSafeInteger(quantity) || quantity <= 0) {
            this.showMessage("Enter a positive whole number for quantity.", true);
            return null;
        }
        const totalPrice = Math.round(unitPrice * quantity * 100) / 100;
        if (!Number.isFinite(totalPrice)) {
            this.showMessage("Total price is too large.", true);
            return null;
        }
        return { id, name, description, unitPrice, quantity, totalPrice };
    }

    private async readResponse(response: Response): Promise<any> {
        const result = await response.json();
        if (!response.ok) throw new Error(result.message || "Request failed.");
        return result;
    }

    async createFurniture(): Promise<void> {
        const furniture = this.getFurniture();
        if (!furniture) return;
        try {
            const response = await fetch("/api/furniture", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(furniture)
            });
            const result = await this.readResponse(response);
            await this.listFurniture();
            this.showMessage(result.message);
        } catch (error) {
            this.showMessage(error instanceof Error ? error.message : "Unable to save furniture.", true);
        }
    }

    async listFurniture(): Promise<void> {
        try {
            const response = await fetch("/api/furniture");
            const furniture = await this.readResponse(response) as FurnitureData[];
            this.table.replaceChildren();
            for (const item of furniture) {
                const row = this.table.insertRow();
                const values = [item.id, item.name, item.description, item.unitPrice.toFixed(2), item.quantity, item.totalPrice.toFixed(2)];
                for (const value of values) {
                    const cell = row.insertCell();
                    cell.textContent = String(value);
                }
            }
            this.showMessage(`${furniture.length} furniture record(s) found.`);
        } catch (error) {
            this.showMessage(error instanceof Error ? error.message : "Unable to list furniture.", true);
        }
    }

    async findFurniture(): Promise<void> {
        const id = this.getId();
        if (id === null) return;
        try {
            const response = await fetch(`/api/furniture/${id}`);
            const furniture = await this.readResponse(response) as FurnitureData;
            for (const key of ["id", "name", "description", "unitPrice", "quantity"] as const) {
                (document.getElementById(key) as HTMLInputElement).value = String(furniture[key]);
            }
            this.calculateTotal();
            this.showMessage("Furniture found.");
        } catch (error) {
            this.showMessage(error instanceof Error ? error.message : "Unable to find furniture.", true);
        }
    }

    async updateFurniture(): Promise<void> {
        const furniture = this.getFurniture();
        if (!furniture) return;
        try {
            const response = await fetch(`/api/furniture/${furniture.id}`, {
                method: "PUT",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(furniture)
            });
            const result = await this.readResponse(response);
            await this.listFurniture();
            this.showMessage(result.message);
        } catch (error) {
            this.showMessage(error instanceof Error ? error.message : "Unable to update furniture.", true);
        }
    }

    async deleteFurniture(): Promise<void> {
        const id = this.getId();
        if (id === null || !confirm("Are you sure you want to delete this furniture?")) return;
        try {
            const response = await fetch(`/api/furniture/${id}`, { method: "DELETE" });
            const result = await this.readResponse(response);
            this.clearForm();
            await this.listFurniture();
            this.showMessage(result.message);
        } catch (error) {
            this.showMessage(error instanceof Error ? error.message : "Unable to delete furniture.", true);
        }
    }

    clearForm(): void {
        this.form.reset();
        this.totalInput.value = "0.00";
        this.showMessage("Form cleared.");
    }
}

new FurnitureView();
