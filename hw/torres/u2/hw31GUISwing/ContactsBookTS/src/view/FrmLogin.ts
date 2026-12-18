/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
// TODO read the users from the database
const USER = "Matias";
const PASSWORD = "Paucar";

export class FrmLogin {
  constructor(
    private readonly root: HTMLElement,
    private readonly goToContactsBook: () => void,
    private readonly goToSplashScreen: () => void
  ) {}

  show(): void {
    this.root.innerHTML = `
      <h1>LOGIN TO CONTACTS</h1>
      <form>
        <label>User Name: <input name="userName"></label>
        <label>Password: <input name="password" type="password"></label>
        <label>Type: <select name="userType"><option>Manager</option><option>Friend</option></select></label>
        <div class="buttons">
          <button type="submit">Login</button>
          <button type="button" id="btnCancel">Cancel</button>
        </div>
      </form>`;
    const form = this.root.querySelector("form")!;
    form.addEventListener("submit", (event) => {
      event.preventDefault();
      const data = new FormData(form);
      this.validateUserAndPassword(String(data.get("userName")), String(data.get("password")));
    });
    this.root.querySelector("#btnCancel")!.addEventListener("click", this.goToSplashScreen);
  }

  private validateUserAndPassword(userName: string, password: string): void {
    if (userName === USER && password === PASSWORD) {
      this.goToContactsBook();
    } else {
      alert("User or password are wrong");
    }
  }
}
