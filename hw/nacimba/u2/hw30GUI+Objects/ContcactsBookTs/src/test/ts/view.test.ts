import assert from "node:assert/strict";
import { test } from "node:test";
import { JSDOM } from "jsdom";

/** Builds the whole app inside jsdom and uses it like a user would. */
async function startApp() {
  const dom = new JSDOM(`<!DOCTYPE html><body><div id="app"></div></body>`, { url: "http://localhost/", pretendToBeVisual: true });
  const g = globalThis as Record<string, unknown>;
  g.window = dom.window;
  g.document = dom.window.document;
  g.HTMLElement = dom.window.HTMLElement;
  g.Event = dom.window.Event;
  g.InputEvent = dom.window.InputEvent;
  (dom.window as unknown as { confirm: () => boolean }).confirm = () => true;
  (dom.window.HTMLDialogElement.prototype as unknown as { showModal: () => void }).showModal = function (this: HTMLElement) {
    this.setAttribute("open", "");
  };
  const { FrmMain } = await import("../../main/ts/ec/edu/espe/contactsbook/view/FrmMain");
  const app = new FrmMain(dom.window.document.getElementById("app") as HTMLElement);
  app.start();
  return { dom, app };
}

/** Types text char by char, like a person (each char fires beforeinput + input). */
function type(dom: JSDOM, input: HTMLInputElement | HTMLTextAreaElement, text: string) {
  for (const ch of text) {
    input.dispatchEvent(new dom.window.Event("beforeinput"));
    input.value += ch;
    input.dispatchEvent(new dom.window.InputEvent("input", { inputType: "insertText", data: ch }));
  }
}

test("form: filters, validation, saving and navigation", async () => {
  const { dom, app } = await startApp();
  const doc = dom.window.document;
  const $ = <T extends HTMLElement>(id: string) => doc.getElementById(id) as T;

  assert.match($("status").textContent ?? "", /Saved contacts: 0/);
  app.navigate("add");
  assert.equal(dom.window.location.hash, "#add");
  await new Promise((r) => setTimeout(r, 10));
  assert.ok($("txt_id"), "form is shown");

  // wrong characters are blocked while typing
  type(dom, $<HTMLInputElement>("txt_id"), "a0b12");
  assert.equal($<HTMLInputElement>("txt_id").value, "12");
  type(dom, $<HTMLInputElement>("txt_cellPhone"), "1");
  assert.equal($<HTMLInputElement>("txt_cellPhone").value, "");
  type(dom, $<HTMLInputElement>("txt_cellPhone"), "09912345678999");
  assert.equal($<HTMLInputElement>("txt_cellPhone").value, "0991234567");
  type(dom, $<HTMLInputElement>("txt_fullName"), "Ma7teo  Nacimba");
  assert.equal($<HTMLInputElement>("txt_fullName").value, "Mateo Nacimba");
  type(dom, $<HTMLInputElement>("txt_birthDate"), "25122000");
  assert.equal($<HTMLInputElement>("txt_birthDate").value, "25/12/2000");

  // invalid email -> nothing saved, field marked
  type(dom, $<HTMLInputElement>("txt_email"), "bad");
  $("btnSave").click();
  assert.match($("status").textContent ?? "", /Saved contacts: 0/);
  assert.ok($("txt_email").classList.contains("invalid"));
  assert.match(doc.querySelector(".banner")?.textContent ?? "", /fix 1 field/);

  // fix it and save
  const email = $<HTMLInputElement>("txt_email");
  email.value = "";
  email.dispatchEvent(new dom.window.InputEvent("input"));
  type(dom, email, "Mateo@ESPE.edu.ec");
  $<HTMLInputElement>("hobby0").checked = true;
  $<HTMLInputElement>("hobby2").checked = true;
  $("btnSave").click();
  const dialog = doc.querySelector("dialog");
  assert.ok(dialog, "success dialog");
  assert.match(dialog!.textContent ?? "", /birthDate=25\/12\/2000/);
  assert.match(dialog!.textContent ?? "", /email=mateo@espe\.edu\.ec/);
  assert.match(dialog!.textContent ?? "", /hobbies=\[Play the Guitar, Play soccer\]/);
  assert.equal($<HTMLInputElement>("txt_id").value, "", "form cleared");

  // duplicate id
  type(dom, $<HTMLInputElement>("txt_id"), "12");
  type(dom, $<HTMLInputElement>("txt_fullName"), "Ana Lopez");
  type(dom, $<HTMLInputElement>("txt_email"), "ana@x.com");
  type(dom, $<HTMLInputElement>("txt_cellPhone"), "0987654321");
  type(dom, $<HTMLInputElement>("txt_birthDate"), "01011999");
  $("btnSave").click();
  assert.match($("txt_id").parentElement?.textContent ?? "", /already exists/);

  // navigation: cancel -> home -> list
  $("btnCancel").click();
  assert.equal(dom.window.location.hash, "#home");
  await new Promise((r) => setTimeout(r, 10));
  assert.match($("status").textContent ?? "", /Saved contacts: 1/);
  app.navigate("list");
  await new Promise((r) => setTimeout(r, 10));
  assert.equal(doc.querySelectorAll("tbody tr[data-id]").length, 1);
  (doc.querySelector("tbody .btn-danger") as HTMLElement).click(); // delete
  assert.match(doc.querySelector("tbody")?.textContent ?? "", /No contacts saved yet/);
  assert.match($("status").textContent ?? "", /Saved contacts: 0/);
});
