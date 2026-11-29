"use strict";
/// <reference path="../model/Contacts.ts" />
class FrmContacts {
    container;
    static TYPES = ["Friend", "Family", "Job Mate", "Team Mate", "High School"];
    static GENDERS = ["M", "F"];
    static HOBBIES = ["Play the guitar", "Watch movies", "Play soccer", "Play Basketball", "Reading", "Cooking", "Swiming"];
    static MIN_DATE = "1970-01-01";
    constructor(container) {
        this.container = container;
        this.buildUI();
    }
    val(id) {
        return document.getElementById(id).value.trim();
    }
    todayISO() {
        return new Date().toISOString().split("T")[0];
    }
    buildUI() {
        const options = (arr) => arr.map((v) => `<option value="${v}">${v}</option>`).join("");
        this.container.innerHTML = `
      <div class="window">
        <h2>ADD CONTACT</h2>
        <div class="grid">
          <label for="txtId">id:</label><input id="txtId" type="text" />
          <label for="cmbType">Type:</label><select id="cmbType" style="width:110px">${options(FrmContacts.TYPES)}</select>
          <label for="txtFullName">Full Name:</label><input id="txtFullName" type="text" />
          <label for="cmbGender">Gender:</label><select id="cmbGender" style="width:55px">${options(FrmContacts.GENDERS)}</select>
          <label for="txtEmail">Email:</label><input id="txtEmail" type="text" />
          <label for="listHobbies" class="row-span-4 top">Hobbies:</label>
          <select id="listHobbies" multiple size="8" class="row-span-4">${options(FrmContacts.HOBBIES)}</select>
          <label for="txtCellPhoneNumber">Cell Phone Number:</label><input id="txtCellPhoneNumber" type="text" />
          <label for="txtInstagram">Instagram:</label><input id="txtInstagram" type="text" />
          <label for="txtFacebook">Facebook:</label><input id="txtFacebook" type="text" />
          <label for="chkisKnown">Know:</label><label class="inline"><input id="chkisKnown" type="checkbox" /> Yes</label>
          <label for="txtBirthDate">Birth Date:</label><input id="txtBirthDate" type="date" min="${FrmContacts.MIN_DATE}" max="${this.todayISO()}" />
          <div class="spacer"></div><div class="spacer"></div>
          <label for="txtComments" class="top">Comments:</label><textarea id="txtComments" rows="5"></textarea>
        </div>
        <div class="pnl-buttons">
          <button id="btnSave" type="button">Save</button>
          <button id="btnCancel" type="button">Cancel</button>
        </div>
      </div>`;
        document.getElementById("btnSave")?.addEventListener("click", () => this.save());
        document.getElementById("btnCancel")?.addEventListener("click", () => window.close());
    }
    validate() {
        const rules = [
            [/^[1-9]\d*$/, this.val("txtId"), "ID must be a positive integer."],
            [/^[A-Za-zÁÉÍÓÚáéíóúÑñ\s]{2,60}$/, this.val("txtFullName"), "Full Name must contain only letters."],
            [/^[^@\s]+@[^@\s]+\.[^@\s]+$/, this.val("txtEmail"), "Invalid email format."],
            [/^\d{7,15}$/, this.val("txtCellPhoneNumber"), "Phone must have 7 to 15 digits."],
            [/^(@?[A-Za-z0-9._]{1,30})?$/, this.val("txtInstagram"), "Invalid Instagram username."],
            [/^([A-Za-z0-9.\s]{2,50})?$/, this.val("txtFacebook"), "Invalid Facebook name."],
        ];
        for (const [regex, value, msg] of rules) {
            if (!regex.test(value))
                return msg;
        }
        const rawDate = this.val("txtBirthDate");
        if (!rawDate || rawDate < FrmContacts.MIN_DATE || rawDate > this.todayISO()) {
            return "Birth Date must be between 1970-01-01 and today.";
        }
        return null;
    }
    save() {
        const error = this.validate();
        if (error)
            return alert(`Validation Error: ${error}`);
        const hobbies = Array.from(document.getElementById("listHobbies").selectedOptions).map((o) => o.value);
        const contact = new Contact(Number(this.val("txtId")), this.val("txtFullName"), this.val("txtEmail"), this.val("txtCellPhoneNumber"), this.val("txtInstagram"), this.val("txtFacebook"), document.getElementById("chkisKnown").checked, this.val("cmbType"), this.val("cmbGender")[0], hobbies, new Date(`${this.val("txtBirthDate")}T00:00:00`), this.val("txtComments"));
        alert(contact.toString());
    }
}
const root = document.getElementById("app");
if (root)
    new FrmContacts(root);
