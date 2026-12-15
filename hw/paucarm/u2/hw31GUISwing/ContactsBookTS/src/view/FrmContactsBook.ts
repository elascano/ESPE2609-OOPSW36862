/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
export class FrmContactsBook {
  constructor(
    private readonly root: HTMLElement,
    private readonly goToContacts: () => void,
    private readonly exit: () => void
  ) {}

  show(): void {
    // the disabled items are not implemented yet
    this.root.innerHTML = `
      <h1>Contacts Book</h1>
      <nav>
        <details name="menu"><summary>Contacts Book</summary>
          <button id="itmAbout">About</button>
          <button id="itmExit">Exit</button>
        </details>
        <details name="menu"><summary>Contact</summary>
          <button id="itmAddContact">Add</button>
          <button disabled>Search</button>
        </details>
        <details name="menu"><summary>Reports</summary>
          <button disabled>Print out</button>
          <button disabled>Save as PDF</button>
        </details>
        <details name="menu"><summary>Help</summary>
          <button disabled>User Guide</button>
        </details>
      </nav>`;
    this.onClick("#itmAbout", () => alert("Matias's Contact Book v0.9.0\nByteWorks, ESPE"));
    this.onClick("#itmExit", this.exit);
    this.onClick("#itmAddContact", this.goToContacts);
  }

  private onClick(selector: string, action: () => void): void {
    this.root.querySelector(selector)!.addEventListener("click", action);
  }
}
