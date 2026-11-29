"use strict";
class ContactsSplashScreen {
    container;
    constructor(container) {
        this.container = container;
        this.buildUI();
    }
    buildUI() {
        this.container.innerHTML = `
      <div class="window splash">
        <p class="title">Leslye's Contact Book</p>
        <p class="subtitle">Byte Fabric &amp; Devs Developers for fun</p>
        <div class="meta">
          <span>(C)2026</span>
          <span>0.9.0</span>
        </div>
        <div class="pnl-buttons">
          <button id="btnContinue" type="button">Continue</button>
        </div>
      </div>`;
        document.getElementById("btnContinue")?.addEventListener("click", () => {
            new FrmLogin(this.container);
        });
    }
}
const root = document.getElementById("app");
if (root)
    new ContactsSplashScreen(root);
