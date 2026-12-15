/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
import { Contact } from "../model/Contact";
import { normalizeSpaces, parseDate, RULES, type FieldName } from "../utils/InputValidator";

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
      <button type="button" id="btnSystem">System</button>
    </div>
  </form>`;

export class FrmContacts {
  private form!: HTMLFormElement;

  constructor(private readonly root: HTMLElement, private readonly goToSystem: () => void) {}

  show(): void {
    this.root.innerHTML = FORM;
    this.form = this.root.querySelector("form")!;
    this.form.addEventListener("submit", (event) => {
      event.preventDefault();
      this.save();
    });
    this.form.addEventListener("reset", () => this.markFields([]));
    this.fieldNames().forEach((name) => this.restrictInput(name));
    this.root.querySelector("#btnSystem")!.addEventListener("click", this.goToSystem);
  }

  private input(name: string): HTMLInputElement {
    return this.form.elements.namedItem(name) as HTMLInputElement;
  }

  private fieldNames(): FieldName[] {
    return Object.keys(RULES) as FieldName[];
  }

  /** Does not let the user type characters that are not allowed. */
  private restrictInput(name: FieldName): void {
    const input = this.input(name);
    const rule = RULES[name];
    let lastText = "";
    this.form.addEventListener("reset", () => (lastText = ""));
    input.maxLength = rule.maxLength;
    input.addEventListener("input", () => {
      if (rule.allowedInput.test(input.value)) {
        lastText = input.value;
      } else {
        input.value = lastText;
      }
    });
  }

  private markFields(invalidFields: FieldName[]): void {
    this.fieldNames().forEach((name) => this.input(name).classList.toggle("invalid", invalidFields.includes(name)));
    if (invalidFields.length > 0) {
      this.input(invalidFields[0]).focus();
    }
  }

  private save(): void {
    const invalidFields = this.fieldNames().filter((name) => !RULES[name].isValid(this.input(name).value));
    this.markFields(invalidFields);
    if (invalidFields.length > 0) {
      alert("Please correct the following fields:\n" + invalidFields.map((name) => RULES[name].message).join("\n"));
      return;
    }

    const hobbies = this.form.elements.namedItem("hobbies") as HTMLSelectElement;
    const contact = new Contact(
      Number(this.input("id").value),
      normalizeSpaces(this.input("fullName").value),
      this.input("email").value,
      this.input("cellPhoneNumber").value,
      this.input("instagram").value,
      this.input("facebook").value,
      this.input("isKnown").checked,
      this.input("type").value,
      this.input("gender").value.charAt(0),
      Array.from(hobbies.selectedOptions, (option) => option.value),
      parseDate(this.input("birthDate").value)!,
      this.input("comments").value.trim()
    );
    alert(contact.toString());
  }
}
