import express, { Request, Response } from "express";
import { Contacts } from "../model/Contact";

const CONTACT_TYPES: string[] = ["Friend", "Family", "Job Mate", "Team Mate", "High School", "Gym"];
const GENDER_OPTIONS: string[] = ["Male", "Female"];
const HOBBY_OPTIONS: string[] = [
    "Play the Guitar",
    "Watch movies",
    "Play Soccer",
    "Play Basketball",
    "Cooking",
    "Reading",
    "Running",
    "Swimming",
];

class ContactBookUI {
    private app = express();
    private contactsList: Contacts[] = [];
    private port: number = 3023;

    constructor() {
        this.app.use(express.json());
        this.setupRoutes();
    }

    private setupRoutes(): void {
        this.app.get("/", (_req: Request, res: Response) => {
            res.send(this.renderHtml());
        });

        this.app.post("/api/contacts", (req: Request, res: Response) => {
            const {
                id,
                fullName,
                email,
                cellPhoneNumber,
                instagram,
                facebook,
                isKnown,
                type,
                gender,
                hobbies,
                birthDate,
                comments,
            } = req.body;

            const contactId = Number(id);
            if (!Number.isInteger(contactId) || contactId <= 0) {
                res.status(400).json({ error: "ID must be a positive integer." });
                return;
            }

            if (!fullName || String(fullName).trim() === "") {
                res.status(400).json({ error: "Full name is required." });
                return;
            }

            const dateRegex = /^\d{4}-\d{2}-\d{2}$/;
            const parsedDate = new Date(birthDate);
            if (!dateRegex.test(birthDate) || Number.isNaN(parsedDate.getTime())) {
                res.status(400).json({ error: "Enter a valid birth date using YYYY-MM-DD." });
                return;
            }

            const contact = new Contacts(
                contactId,
                String(fullName).trim(),
                String(email ?? "").trim(),
                String(cellPhoneNumber ?? "").trim(),
                String(instagram ?? "").trim(),
                String(facebook ?? "").trim(),
                Boolean(isKnown),
                String(type),
                String(gender),
                Array.isArray(hobbies) ? hobbies : [],
                String(birthDate).trim(),
                String(comments ?? "").trim()
            );

            this.contactsList.push(contact);
            res.status(201).json({
                message: `Contact created successfully:\n\n${contact.toString()}`,
            });
        });
    }

    private renderHtml(): string {
        const typeOptionsHtml = CONTACT_TYPES.map((t) => `<option value="${t}">${t}</option>`).join("");
        const genderRadiosHtml = GENDER_OPTIONS.map(
            (g, idx) =>
                `<label style="margin-right:12px;"><input type="radio" name="gender" value="${g}" ${
                    idx === 0 ? "checked" : ""
                }> ${g}</label>`
        ).join("");
        const hobbiesOptionsHtml = HOBBY_OPTIONS.map((h) => `<option value="${h}">${h}</option>`).join("");

        return `<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Contacts Book - Josselyn Ulcuango</title>
<style>
  body { font-family: "Segoe UI", sans-serif; background: #f0f0f0; display: flex; justify-content: center; padding: 20px; }
  .window { background: #ffffff; border: 1px solid #cccccc; border-radius: 6px; padding: 20px 25px; width: 480px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
  h2 { text-align: center; margin-top: 0; margin-bottom: 16px; font-size: 20px; }
  .row { display: flex; align-items: flex-start; margin-bottom: 10px; }
  .row label.field { width: 185px; font-size: 14px; padding-top: 4px; }
  .row input[type="text"], .row select, .row textarea { width: 250px; padding: 4px 6px; font-family: inherit; font-size: 13px; border: 1px solid #999; border-radius: 3px; }
  .buttons { text-align: center; margin-top: 18px; }
  button { padding: 6px 20px; margin: 0 8px; font-size: 13px; cursor: pointer; }
</style>
</head>
<body>
<div class="window">
  <h2>CONTACTS</h2>
  <form id="contactForm">
    <div class="row"><label class="field">ID:</label><input type="text" id="idEntry"></div>
    <div class="row"><label class="field">Full Name:</label><input type="text" id="fullNameEntry"></div>
    <div class="row"><label class="field">E-mail:</label><input type="text" id="emailEntry"></div>
    <div class="row"><label class="field">Cell Phone Number:</label><input type="text" id="phoneEntry"></div>
    <div class="row"><label class="field">Instagram:</label><input type="text" id="instagramEntry"></div>
    <div class="row"><label class="field">Facebook:</label><input type="text" id="facebookEntry"></div>
    <div class="row"><label class="field">Is this person known?:</label><label><input type="checkbox" id="isKnownCheck"> Yes</label></div>
    <div class="row"><label class="field">Type:</label><select id="typeCombo">${typeOptionsHtml}</select></div>
    <div class="row"><label class="field">Gender:</label><div>${genderRadiosHtml}</div></div>
    <div class="row"><label class="field">Hobbies:</label><select id="hobbiesListbox" multiple size="5">${hobbiesOptionsHtml}</select></div>
    <div class="row"><label class="field">Birth Date (YYYY-MM-DD):</label><input type="text" id="birthDateEntry"></div>
    <div class="row"><label class="field">Comments:</label><textarea id="commentsText" rows="4"></textarea></div>
    <div class="buttons">
      <button type="button" onclick="saveContact()">Save</button>
      <button type="button" onclick="clearFields()">Clear</button>
    </div>
  </form>
</div>
<script>
  async function saveContact() {
    const hobbiesSelect = document.getElementById("hobbiesListbox");
    const hobbies = Array.from(hobbiesSelect.selectedOptions).map(o => o.value);
    const genderRadio = document.querySelector('input[name="gender"]:checked');

    const payload = {
      id: document.getElementById("idEntry").value.trim(),
      fullName: document.getElementById("fullNameEntry").value.trim(),
      email: document.getElementById("emailEntry").value.trim(),
      cellPhoneNumber: document.getElementById("phoneEntry").value.trim(),
      instagram: document.getElementById("instagramEntry").value.trim(),
      facebook: document.getElementById("facebookEntry").value.trim(),
      isKnown: document.getElementById("isKnownCheck").checked,
      type: document.getElementById("typeCombo").value,
      gender: genderRadio ? genderRadio.value : "Male",
      hobbies: hobbies,
      birthDate: document.getElementById("birthDateEntry").value.trim(),
      comments: document.getElementById("commentsText").value.trim()
    };

    const response = await fetch("/api/contacts", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });

    const data = await response.json();
    if (!response.ok) {
      alert("Validation Error:\\n\\n" + data.error);
      return;
    }

    alert("Contact Saved:\\n\\n" + data.message);
    clearFields();
  }

  function clearFields() {
    document.getElementById("contactForm").reset();
    document.getElementById("hobbiesListbox").selectedIndex = -1;
  }
</script>
</body>
</html>`;
    }

    public start(): void {
        this.app.listen(this.port, () => {
            console.log(`Contacts Book TS GUI running at http://localhost:${this.port}`);
        });
    }
}

const ui = new ContactBookUI();
ui.start();
