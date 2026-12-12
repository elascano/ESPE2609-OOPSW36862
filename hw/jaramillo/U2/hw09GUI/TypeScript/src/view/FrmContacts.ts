import { Contact } from "../model/Contact.js";

const form = document.getElementById("frmContacts") as HTMLFormElement;

form?.addEventListener("submit", (e: Event) => {
  e.preventDefault();

  const id = parseInt((document.getElementById("txtId") as HTMLInputElement).value || "0", 10);
  const fullName = (document.getElementById("txtFullName") as HTMLInputElement).value;
  const email = (document.getElementById("txtEmail") as HTMLInputElement).value;
  const cellPhoneNumber = (document.getElementById("txtCellPhoneNumber") as HTMLInputElement).value;
  const instagram = (document.getElementById("txtInstagram") as HTMLInputElement).value;
  const facebook = (document.getElementById("txtFacebook") as HTMLInputElement).value;
  const isKnown = (document.getElementById("chkKnown") as HTMLInputElement).checked;
  const type = (document.getElementById("cmbTypeOfContact") as HTMLSelectElement).value;
  const genderValue = (document.getElementById("cmbGender") as HTMLSelectElement).value;
  const gender = genderValue === "Male" ? "M" : "F";

  const lstHobbies = document.getElementById("lstHobbies") as HTMLSelectElement;
  const hobbies = Array.from(lstHobbies.selectedOptions).map((opt) => opt.value);

  const birthDateStr = (document.getElementById("txtBirthDate") as HTMLInputElement).value;
  const birthDate = birthDateStr ? new Date(birthDateStr) : new Date();
  const comments = (document.getElementById("txtComments") as HTMLTextAreaElement).value;

  const contact = new Contact(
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
    comments
  );

  alert(contact.toString());
});