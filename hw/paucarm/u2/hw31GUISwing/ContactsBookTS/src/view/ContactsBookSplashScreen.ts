/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
export class ContactsBookSplashScreen {
  constructor(private readonly root: HTMLElement, private readonly goToLogin: () => void) {}

  show(): void {
    this.root.innerHTML = `
      <div class="center">
        <h1>Matias's Contact Book</h1>
        <p>OOP Developers for fun</p>
        <p>(C) 2026 v0.9.0</p>
        <button id="btnContinue">CONTINUE</button>
      </div>`;
    this.root.querySelector("#btnContinue")!.addEventListener("click", this.goToLogin);
  }
}
