import { FrmMain } from "./ec/edu/espe/contactsbook/view/FrmMain";

document.addEventListener("DOMContentLoaded", () => {
  new FrmMain(document.getElementById("app") as HTMLElement).start();
});
