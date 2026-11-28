/// <reference path="../model/Contacts.ts" />

class FrmContacts {
  private static readonly TYPES = ["Friend", "Family", "Job Mate", "Team Mate", "High School"];
  private static readonly GENDERS = ["M", "F"];
  private static readonly HOBBIES = [
    "Play the guitar",
    "Watch movies",
    "Play soccer",
    "Play Basketball",
    "Reading",
    "Cooking",
    "Swiming",
  ];
  private static readonly MIN_DATE = "1970-01-01";

  constructor(private container: HTMLElement, private onCancel?: () => void) {
    this.buildUI();
  }

  private val(id: string): string {
    return (document.getElementById(id) as HTMLInputElement).value.trim();
  }

  private todayLocalISO(): string {
    const now = new Date();
    const y = now.getFullYear();
    const m = String(now.getMonth() + 1).padStart(2, "0");
    const d = String(now.getDate()).padStart(2, "0");
    return `${y}-${m}-${d}`;
  }

  private buildUI(): void {
    const options = (arr: string[]) =>
      arr.map((v) => `<option value="${v}">${v}</option>`).join("");

    this.container.innerHTML = `
      <div class="window">
        <h2>ADD CONTACT</h2>
        <div class="grid">
          <label for="txtId">id:</label>
          <input id="txtId" type="text" inputmode="numeric" />

          <label for="cmbType">Type:</label>
          <select id="cmbType" style="width:110px">${options(FrmContacts.TYPES)}</select>

          <label for="txtFullName">Full Name:</label>
          <input id="txtFullName" type="text" />

          <label for="cmbGender">Gender:</label>
          <select id="cmbGender" style="width:55px">${options(FrmContacts.GENDERS)}</select>

          <label for="txtEmail">Email:</label>
          <input id="txtEmail" type="text" />

          <label for="listHobbies" class="row-span-4 top">Hobbies:</label>
          <select id="listHobbies" multiple size="7" class="row-span-4">${options(FrmContacts.HOBBIES)}</select>

          <label for="txtCellPhoneNumber">Cell Phone Number:</label>
          <input id="txtCellPhoneNumber" type="text" inputmode="numeric" />

          <label for="txtInstagram">Instagram:</label>
          <input id="txtInstagram" type="text" />

          <label for="txtFacebook">Facebook:</label>
          <input id="txtFacebook" type="text" />

          <label for="chkisKnown">Know:</label>
          <label class="inline"><input id="chkisKnown" type="checkbox" /> Yes</label>

          <label for="txtBirthDate">Birth Date:</label>
          <input id="txtBirthDate" type="date" min="${FrmContacts.MIN_DATE}" max="${this.todayLocalISO()}" />

          <div class="spacer"></div><div class="spacer"></div>

          <label for="txtComments" class="top">Comments:</label>
          <textarea id="txtComments" rows="5"></textarea>
        </div>
        <div class="pnl-buttons">
          <button id="btnSave" type="button">Save</button>
          <button id="btnCancel" type="button">Cancel</button>
          <button id="btmSystem" type="button">System</button>
        </div>
      </div>`;

    this.bindInputFilters();
    document.getElementById("btnSave")?.addEventListener("click", () => this.save());
    document.getElementById("btnCancel")?.addEventListener("click", () => {
      if (this.onCancel) {
        this.onCancel();
      } else {
        this.resetForm();
      }
    });
    document.getElementById("btmSystem")?.addEventListener("click", () => {
      new FrmContactsBook(this.container);
    });
  }

  private bindInputFilters(): void {
    const digitsOnly = (id: string) => {
      const el = document.getElementById(id) as HTMLInputElement | null;
      el?.addEventListener("input", () => {
        el.value = el.value.replace(/\D+/g, "");
      });
    };
    digitsOnly("txtId");
    digitsOnly("txtCellPhoneNumber");
  }

  private resetForm(): void {
    ["txtId", "txtFullName", "txtEmail", "txtCellPhoneNumber", "txtInstagram", "txtFacebook", "txtBirthDate"].forEach(
      (id) => {
        const el = document.getElementById(id) as HTMLInputElement | null;
        if (el) el.value = "";
      }
    );
    const comments = document.getElementById("txtComments") as HTMLTextAreaElement | null;
    if (comments) comments.value = "";
    const known = document.getElementById("chkisKnown") as HTMLInputElement | null;
    if (known) known.checked = false;
    (document.getElementById("cmbType") as HTMLSelectElement).selectedIndex = 0;
    (document.getElementById("cmbGender") as HTMLSelectElement).selectedIndex = 0;
    const hobbies = document.getElementById("listHobbies") as HTMLSelectElement;
    Array.from(hobbies.options).forEach((opt) => (opt.selected = false));
  }

  private validate(): string | null {
    const fullName = this.val("txtFullName").replace(/\s+/g, " ");
    const today = this.todayLocalISO();

    const rules: [RegExp, string, string][] = [
      [/^[1-9]\d*$/, this.val("txtId"), "ID must be a positive integer."],
      [/^(?! )[A-Za-zÁÉÍÓÚáéíóúÑñ\s]{2,60}$/, fullName, "Full Name must contain only letters (2 to 60 chars)."],
      [/^[^\s@]+@[^\s@]+\.[^\s@]{2,}$/, this.val("txtEmail"), "Invalid email format."],
      [/^\d{7,15}$/, this.val("txtCellPhoneNumber"), "Phone must have 7 to 15 digits."],
      [/^(@?[A-Za-z0-9._]{1,30})?$/, this.val("txtInstagram"), "Invalid Instagram username."],
      [/^([A-Za-z0-9.\s]{2,50})?$/, this.val("txtFacebook"), "Invalid Facebook name."],
    ];

    for (const [regex, value, msg] of rules) {
      if (!regex.test(value)) return msg;
    }

    const rawDate = this.val("txtBirthDate");
    if (!rawDate || rawDate < FrmContacts.MIN_DATE || rawDate > today) {
      return `Birth Date must be between ${FrmContacts.MIN_DATE} and ${today}.`;
    }

    return null;
  }

  private save(): void {
    const error = this.validate();
    if (error) {
      alert(`Validation Error: ${error}`);
      return;
    }

    const hobbies = Array.from(
      (document.getElementById("listHobbies") as HTMLSelectElement).selectedOptions
    ).map((o) => o.value);

    const contact = new Contact(
      Number(this.val("txtId")),
      this.val("txtFullName").replace(/\s+/g, " "),
      this.val("txtEmail"),
      this.val("txtCellPhoneNumber"),
      this.val("txtInstagram"),
      this.val("txtFacebook"),
      (document.getElementById("chkisKnown") as HTMLInputElement).checked,
      this.val("cmbType"),
      this.val("cmbGender")[0],
      hobbies,
      new Date(`${this.val("txtBirthDate")}T00:00:00`),
      (document.getElementById("txtComments") as HTMLTextAreaElement).value.trim()
    );

    alert(contact.toString());
  }
}