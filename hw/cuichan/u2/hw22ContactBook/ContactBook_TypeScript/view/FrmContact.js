"use strict";
/// <reference path="../model/Contact.ts" />
class FrmContact {
    container;
    static TYPES = [
        "Friend",
        "Family",
        "Job Mate",
        "Team Mate",
        "High School",
        "Gym",
    ];
    static GENDERS = ["Male", "Female"];
    static HOBBIES = [
        "Play the Guitar",
        "Watch movies",
        "Play Soccer",
        "Play Basketball",
        "Cooking",
        "Reading",
        "Running",
        "Swimming",
    ];
    contacts = [];
    constructor(container) {
        this.container = container;
        this.buildUI();
    }
    buildUI() {
        this.container.innerHTML = `
      <div class="window">
        <h2>CONTACT</h2>
        <div class="grid">
          <label for="txtId">id:</label>
          <input id="txtId" type="text" style="width: 60px" />

          <label for="cmbType">Type:</label>
          <select id="cmbType">
            ${FrmContact.TYPES.map((t) => `<option value="${t}">${t}</option>`).join("")}
          </select>

          <label for="txtFullName">Full Name:</label>
          <input id="txtFullName" type="text" />

          <label for="cmbGender">Gender:</label>
          <select id="cmbGender" style="width: 90px">
            ${FrmContact.GENDERS.map((g) => `<option value="${g}">${g}</option>`).join("")}
          </select>

          <label for="txtEmail">E-mail:</label>
          <input id="txtEmail" type="text" />

          <label for="lstHobbies" class="row-span-4">Hobbies:</label>
          <select id="lstHobbies" multiple size="8" class="row-span-4">
            ${FrmContact.HOBBIES.map((h) => `<option value="${h}">${h}</option>`).join("")}
          </select>

          <label for="txtCellPhone">Cell Phone Number:</label>
          <input id="txtCellPhone" type="text" />

          <label for="txtInstagram">Instagram:</label>
          <input id="txtInstagram" type="text" />

          <label for="txtFacebook">Facebook:</label>
          <input id="txtFacebook" type="text" />

          <label for="chkKnown">Known:</label>
          <label class="inline"><input id="chkKnown" type="checkbox" /> Yes</label>

          <label for="txtBirthDate">BirthDate:</label>
          <input id="txtBirthDate" type="text" />

          <div class="spacer"></div>
          <div class="spacer"></div>

          <label for="txtComments" class="bottom">Comments</label>
          <textarea id="txtComments" rows="4" wrap="off"></textarea>
        </div>
        <div class="pnl-buttons"></div>
      </div>
    `;
    }
}
const root = document.getElementById("app");
if (root) {
    new FrmContact(root);
}
