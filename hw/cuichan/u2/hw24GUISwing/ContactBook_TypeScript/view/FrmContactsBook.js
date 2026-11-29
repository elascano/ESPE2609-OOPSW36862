"use strict";
class FrmContactsBook {
    container;
    constructor(container) {
        this.container = container;
        this.buildUI();
    }
    buildUI() {
        this.container.innerHTML = `
      <div class="window menu-window">
        <nav class="menubar">
          <div class="menu-item">
            <span>Contacts Book</span>
            <div class="dropdown">
              <button type="button" id="itmAbout">About</button>
              <button type="button" id="itmExit">Exit</button>
            </div>
          </div>
          <div class="menu-item">
            <span>Contact</span>
            <div class="dropdown">
              <button type="button" id="itmAddContact">Add</button>
              <button type="button" id="itmSearch">Search</button>
              <div class="submenu-item">
                <span>Reports &#9656;</span>
                <div class="submenu">
                  <button type="button">Print out</button>
                  <button type="button">Save as PDF</button>
                </div>
              </div>
            </div>
          </div>
          <div class="menu-item">
            <span>Help</span>
            <div class="dropdown">
              <div class="submenu-item">
                <span>Use Guide &#9656;</span>
                <div class="submenu">
                  <button type="button">On Line</button>
                  <button type="button">Print out</button>
                </div>
              </div>
            </div>
          </div>
        </nav>
        <div class="workspace"></div>
      </div>`;
        document.getElementById("itmAddContact")?.addEventListener("click", () => {
            new FrmContacts(this.container);
        });
        document.getElementById("itmExit")?.addEventListener("click", () => window.close());
    }
}
