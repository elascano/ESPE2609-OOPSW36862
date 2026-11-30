import assert from "node:assert/strict";
import { test } from "node:test";
import * as v from "../../main/ts/ec/edu/espe/contactsbook/utils/Validator";

const ok = (r: v.Result) => assert.equal(r, null);
const bad = (r: v.Result, label: string) => assert.notEqual(r, null, label);

test("id", () => {
  ok(v.validateId("12"));
  for (const x of ["", "0", "1a", "1234567890", "-5", "01"]) bad(v.validateId(x), x);
});

test("full name", () => {
  ok(v.validateFullName("Mateo Nacimba"));
  ok(v.validateFullName("José Núñez O'Brien-Peña"));
  for (const x of ["", "Mateo", "Mateo 123", "Mateo  Nacimba", "Ma_teo Nacimba", "A"]) bad(v.validateFullName(x), x);
});

test("email", () => {
  ok(v.validateEmail("mateo.n@espe.edu.ec"));
  for (const x of ["", "mateo.espe.edu", "a@b", "a..b@c.com", "a b@c.com", "@c.com", "a@c..com"]) bad(v.validateEmail(x), x);
});

test("cell phone", () => {
  ok(v.validateCellPhone("0991234567"));
  for (const x of ["", "099123", "0891234567", "09912345ab", "09912345678"]) bad(v.validateCellPhone(x), x);
});

test("instagram / facebook (optional)", () => {
  ok(v.validateInstagram(""));
  ok(v.validateInstagram("@mateo_n.01"));
  bad(v.validateInstagram("ma teo!"), "insta");
  ok(v.validateFacebook(""));
  ok(v.validateFacebook("mateo.nacimba"));
  bad(v.validateFacebook("ab"), "fb");
});

test("birth date", () => {
  ok(v.validateBirthDate("25/12/2000"));
  ok(v.validateBirthDate("29/02/2000"));
  for (const x of ["", "30/02/2000", "29/02/2001", "1/1/2000", "01/01/2999", "01/01/1800", "aa/bb/cccc", "2000-12-25", "01/01/0050"]) bad(v.validateBirthDate(x), x);
  const d = v.parseBirthDate("25/12/2000");
  assert.deepEqual([d.getFullYear(), d.getMonth(), d.getDate()], [2000, 11, 25]);
});

test("input rules", () => {
  assert.ok(v.InputRules.cellPhone("09"));
  assert.ok(!v.InputRules.cellPhone("1"));
  assert.ok(!v.InputRules.cellPhone("09123456789"));
  assert.ok(!v.InputRules.id("0"));
  assert.ok(v.InputRules.id(""));
  assert.ok(v.InputRules.fullName("Ana Núñez"));
  assert.ok(!v.InputRules.fullName("Ana1"));
  assert.ok(!v.InputRules.fullName(" Ana"));
  assert.ok(!v.InputRules.fullName("Ana  Lopez"));
  assert.ok(v.InputRules.birthDate("25/12/2000"));
  assert.ok(!v.InputRules.birthDate("25/12/20001"));
  assert.ok(!v.InputRules.birthDate("2a"));
});
