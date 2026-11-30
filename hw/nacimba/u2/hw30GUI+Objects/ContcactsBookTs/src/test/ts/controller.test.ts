import assert from "node:assert/strict";
import { test } from "node:test";
import { ContactController } from "../../main/ts/ec/edu/espe/contactsbook/controller/ContactController";
import { Contact } from "../../main/ts/ec/edu/espe/contactsbook/model/Contact";

const make = (id: number) =>
  new Contact(id, "Ana Lopez", "ana@x.com", "0991234567", "", "", true, "Friend", "F", ["Reading"], new Date(2000, 0, 1), "");

test("add and duplicate id", () => {
  const c = new ContactController();
  c.add(make(1));
  assert.equal(c.count(), 1);
  assert.throws(() => c.add(make(1)));
});

test("remove", () => {
  const c = new ContactController();
  c.add(make(1));
  assert.ok(c.removeById(1));
  assert.ok(!c.removeById(1));
  assert.equal(c.count(), 0);
});

test("toString shows the typed birth date", () => {
  assert.match(make(1).toString(), /birthDate=01\/01\/2000/);
});
