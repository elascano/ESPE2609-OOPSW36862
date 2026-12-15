/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
import { Contact } from "../model/Contact";

const HOBBIES = ["Play the guitar", "Watch movies", "Play soccer", "Play Basketball",
  "Reading", "Cooking", "Running", "Swimming"];

const options = (values: string[]) => values.map((value) => `<option>${value}</option>`).join("");

const FORM = `
  <h1>ADD CONTACT</h1>
  <form novalidate>
    <label>id: <input name="id"></label>
    <label>Full Name: <input name="fullName"></label>
    <label>Email: <input name="email"></label>
    <label>Cell Phone Number: <input name="cellPhoneNumber"></label>
    <label>Instagram: <input name="instagram"></label>
    <label>Facebook: <input name="facebook"></label>
    <label>Birth Date: <input name="birthDate" placeholder="dd/MM/yyyy"></label>
    <label>Known: <input name="isKnown" type="checkbox"></label>
    <label>Type: <select name="type">${options(["Friend", "Gym", "High School", "Job"])}</select></label>
    <label>Gender: <select name="gender">${options(["Male", "Female"])}</select></label>
    <label>Hobbies: <select name="hobbies" multiple size="5">${options(HOBBIES)}</select></label>
    <label>Comments: <textarea name="comments" rows="4"></textarea></label>
    <div class="buttons">
      <button type="submit">Save</button>
      <button type="reset">Cancel</button>
    </div>
  </form>`;

/** Returns null when the text is not a real date in format dd/MM/yyyy. */
function parseDate(text: string): Date | null {
  const match = /^(\d{2})\/(\d{2})\/(\d{4})$/.exec(text);
  if (!match) {
    return null;
  }
  const [day, month, year] = match.slice(1).map(Number);
  const date = new Date(year, month - 1, day);
  // Date changes 31/02 to 03/03, so the parts are compared again
  const isReal = date.getFullYear() === year && date.getMonth() === month - 1 && date.getDate() === day;
  return isReal ? date : null;
}

export class FrmContacts {
  private form!: HTMLFormElement;

  constructor(private readonly root: HTMLElement) {}

  show(): void {
    this.root.innerHTML = FORM;
    this.form = this.root.querySelector("form")!;
    this.form.addEventListener("submit", (event) => {
      event.preventDefault();
      this.save();
    });
  }

  private input(name: string): HTMLInputElement {
    return this.form.elements.namedItem(name) as HTMLInputElement;
  }

  private save(): void {
    const id = Number(this.input("id").value);
    const birthDate = parseDate(this.input("birthDate").value);
    if (!Number.isInteger(id) || id <= 0 || birthDate === null) {
      alert("The id must be a number and the date must be dd/MM/yyyy");
      return;
    }

    const hobbies = this.form.elements.namedItem("hobbies") as HTMLSelectElement;
    const contact = new Contact(
      id,
      this.input("fullName").value,
      this.input("email").value,
      this.input("cellPhoneNumber").value,
      this.input("instagram").value,
      this.input("facebook").value,
      this.input("isKnown").checked,
      this.input("type").value,
      this.input("gender").value.charAt(0),
      Array.from(hobbies.selectedOptions, (option) => option.value),
      birthDate,
      this.input("comments").value.trim()
    );
    alert(contact.toString());
  }
}
