import { Rice } from "../model/Rice.js";

interface RicePayload {
  id: string;
  brand: string;
  weightKg: number;
  totalPrice: number;
}

interface ApiErrorResponse {
  error?: string;
}

export class RiceView {
  private readonly unitPricePerKg = 1.25;
  private readonly alertMessage: HTMLParagraphElement;

  private readonly createForm: HTMLFormElement;
  private readonly createIdInput: HTMLInputElement;
  private readonly createBrandInput: HTMLInputElement;
  private readonly createWeightInput: HTMLInputElement;
  private readonly createTotalPriceInput: HTMLInputElement;

  private readonly findForm: HTMLFormElement;
  private readonly findIdInput: HTMLInputElement;
  private readonly findResultContainer: HTMLDivElement;

  private readonly deleteForm: HTMLFormElement;
  private readonly deleteIdInput: HTMLInputElement;
  private readonly deleteThresholdInput: HTMLInputElement;

  private readonly inventoryTableBody: HTMLTableSectionElement;

  constructor() {
    this.alertMessage = this.requireElement<HTMLParagraphElement>("alertMessage");

    this.createForm = this.requireElement<HTMLFormElement>("createRiceForm");
    this.createIdInput = this.requireElement<HTMLInputElement>("createId");
    this.createBrandInput = this.requireElement<HTMLInputElement>("createBrand");
    this.createWeightInput = this.requireElement<HTMLInputElement>("createWeight");
    this.createTotalPriceInput = this.requireElement<HTMLInputElement>("createTotalPrice");

    this.findForm = this.requireElement<HTMLFormElement>("findRiceForm");
    this.findIdInput = this.requireElement<HTMLInputElement>("findId");
    this.findResultContainer = this.requireElement<HTMLDivElement>("findResult");

    this.deleteForm = this.requireElement<HTMLFormElement>("deleteRiceForm");
    this.deleteIdInput = this.requireElement<HTMLInputElement>("deleteId");
    this.deleteThresholdInput = this.requireElement<HTMLInputElement>("deleteThreshold");

    this.inventoryTableBody = this.requireElement<HTMLTableSectionElement>("inventoryTableBody");

    this.bindEvents();
  }

  public async initialize(): Promise<void> {
    this.updateLiveTotalPrice();
    await this.loadInventory();
  }

  private requireElement<T extends HTMLElement>(elementId: string): T {
    const element = document.getElementById(elementId);
    if (!element) {
      throw new Error(`Required element with ID "${elementId}" was not found.`);
    }
    return element as T;
  }

  private bindEvents(): void {
    this.createWeightInput.addEventListener("input", () => {
      this.updateLiveTotalPrice();
    });

    this.createForm.addEventListener("submit", async (event: SubmitEvent) => {
      event.preventDefault();
      await this.handleCreateSubmit();
    });

    this.findForm.addEventListener("submit", async (event: SubmitEvent) => {
      event.preventDefault();
      await this.handleFindSubmit();
    });

    this.deleteForm.addEventListener("submit", async (event: SubmitEvent) => {
      event.preventDefault();
      await this.handleDeleteSubmit();
    });
  }

  private updateLiveTotalPrice(): void {
    const weight = Number(this.createWeightInput.value);
    if (this.createWeightInput.value.trim() !== "" && Number.isFinite(weight) && weight > 0) {
      this.createTotalPriceInput.value = (weight * this.unitPricePerKg).toFixed(2);
    } else {
      this.createTotalPriceInput.value = "0.00";
    }
  }

  private toRiceModel(payload: RicePayload): Rice {
    return new Rice(payload.id, payload.brand, payload.weightKg, payload.totalPrice);
  }

  private async extractError(response: Response, fallbackMessage: string): Promise<string> {
    try {
      const data = (await response.json()) as ApiErrorResponse;
      if (data && typeof data.error === "string" && data.error.trim().length > 0) {
        return data.error;
      }
    } catch {
      return fallbackMessage;
    }
    return fallbackMessage;
  }

  private showMessage(message: string): void {
    this.alertMessage.textContent = message;
  }

  private async handleCreateSubmit(): Promise<void> {
    const id = this.createIdInput.value.trim();
    const brand = this.createBrandInput.value.trim();
    const weightKg = Number(this.createWeightInput.value);

    if (!id) {
      this.showMessage("Please enter a valid Rice ID.");
      return;
    }

    if (!brand) {
      this.showMessage("Please enter a valid Rice brand.");
      return;
    }

    if (!Number.isFinite(weightKg) || weightKg <= 0) {
      this.showMessage("Weight (Kg) must be a positive number.");
      return;
    }

    try {
      const response = await fetch("/api/rice", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ id, brand, weightKg })
      });

      if (!response.ok) {
        const errorMessage = await this.extractError(response, "Unable to create Rice product.");
        this.showMessage(errorMessage);
        return;
      }

      const payload = (await response.json()) as RicePayload;
      const createdRice = this.toRiceModel(payload);

      this.createForm.reset();
      this.createTotalPriceInput.value = "0.00";

      this.showMessage(
        `Rice product "${createdRice.getId()}" created. Total Price: $${createdRice.getTotalPrice().toFixed(2)}.`
      );
      await this.loadInventory();
    } catch {
      this.showMessage("Network error: unable to connect to the server.");
    }
  }

  private async handleFindSubmit(): Promise<void> {
    const id = this.findIdInput.value.trim();
    if (!id) {
      this.showMessage("Please enter a Rice ID to search.");
      return;
    }

    try {
      const response = await fetch(`/api/rice/${encodeURIComponent(id)}`);

      if (response.status === 404) {
        this.findResultContainer.textContent = `No Rice product found with ID "${id}".`;
        this.showMessage(`No Rice product found with ID "${id}".`);
        return;
      }

      if (!response.ok) {
        const errorMessage = await this.extractError(response, "Unable to search for Rice product.");
        this.showMessage(errorMessage);
        return;
      }

      const payload = (await response.json()) as RicePayload;
      const rice = this.toRiceModel(payload);
      this.findResultContainer.textContent = `ID: ${rice.getId()} | Brand: ${rice.getBrand()} | Weight (Kg): ${rice.getWeightKg().toFixed(2)} | Computed Total Price ($): $${rice.getTotalPrice().toFixed(2)}`;
      this.showMessage(`Rice product "${rice.getId()}" found.`);
    } catch {
      this.showMessage("Network error: unable to connect to the server.");
    }
  }

  private async handleDeleteSubmit(): Promise<void> {
    const id = this.deleteIdInput.value.trim();
    const thresholdRaw = this.deleteThresholdInput.value.trim();
    const threshold = thresholdRaw === "" ? 5 : Number(thresholdRaw);

    if (!id) {
      this.showMessage("Please enter a Rice ID to delete.");
      return;
    }

    if (!Number.isFinite(threshold) || threshold < 0) {
      this.showMessage("Threshold must be a valid non-negative number.");
      return;
    }

    try {
      const response = await fetch(
        `/api/rice/${encodeURIComponent(id)}?threshold=${encodeURIComponent(String(threshold))}`,
        { method: "DELETE" }
      );

      if (!response.ok) {
        const errorMessage = await this.extractError(response, "Unable to delete Rice product.");
        this.showMessage(errorMessage);
        return;
      }

      this.deleteIdInput.value = "";
      this.showMessage(`Rice product "${id}" was deleted successfully.`);
      await this.loadInventory();
    } catch {
      this.showMessage("Network error: unable to connect to the server.");
    }
  }

  private async loadInventory(): Promise<void> {
    try {
      const response = await fetch("/api/rice");
      if (!response.ok) {
        const errorMessage = await this.extractError(response, "Unable to load Rice inventory.");
        this.showMessage(errorMessage);
        return;
      }

      const payloads = (await response.json()) as RicePayload[];
      const items = payloads.map((payload) => this.toRiceModel(payload));
      this.renderInventoryTable(items);
    } catch {
      this.showMessage("Network error: unable to load Rice inventory.");
    }
  }

  private renderInventoryTable(items: Rice[]): void {
    this.inventoryTableBody.innerHTML = "";

    if (items.length === 0) {
      const emptyRow = document.createElement("tr");
      const emptyCell = document.createElement("td");
      emptyCell.colSpan = 4;
      emptyCell.textContent = "No Rice products found.";
      emptyRow.appendChild(emptyCell);
      this.inventoryTableBody.appendChild(emptyRow);
      return;
    }

    for (const rice of items) {
      const row = document.createElement("tr");

      const idCell = document.createElement("td");
      idCell.textContent = rice.getId();

      const brandCell = document.createElement("td");
      brandCell.textContent = rice.getBrand();

      const weightCell = document.createElement("td");
      weightCell.textContent = rice.getWeightKg().toFixed(2);

      const priceCell = document.createElement("td");
      priceCell.textContent = `$${rice.getTotalPrice().toFixed(2)}`;

      row.appendChild(idCell);
      row.appendChild(brandCell);
      row.appendChild(weightCell);
      row.appendChild(priceCell);

      this.inventoryTableBody.appendChild(row);
    }
  }
}

document.addEventListener("DOMContentLoaded", () => {
  const view = new RiceView();
  void view.initialize();
});
