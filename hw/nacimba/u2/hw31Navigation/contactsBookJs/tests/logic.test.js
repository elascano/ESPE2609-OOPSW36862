// Tests of the logic layer (no browser needed):  npm test
const vm = require("vm");
const fs = require("fs");
const path = require("path");
const assert = require("assert");
const crypto = require("crypto");

const order = ["model", "dateutils", "validator", "sha256", "controllers", "pdf", "reports", "guide"];
const source = order.map((f) => fs.readFileSync(path.join(__dirname, "..", "dist", f + ".js"), "utf8")).join("\n");
const run = (code) => vm.runInThisContext(code);
run(source);

class MemoryStorage {
    constructor() { this.data = new Map(); }
    getItem(k) { return this.data.has(k) ? this.data.get(k) : null; }
    setItem(k, v) { this.data.set(k, String(v)); }
}

let passed = 0;
function test(name, fn) { fn(); passed++; console.log("ok  - " + name); }

test("sha256 matches node crypto", () => {
    for (const text of ["Nacimba", "Paucar", "", "a".repeat(100), "ñandú ✓"]) {
        assert.strictEqual(run(`sha256Hex(${JSON.stringify(text)})`), crypto.createHash("sha256").update(text).digest("hex"));
    }
});

test("login validation", () => {
    assert(run('isValidUserName("Mateo_1")'));
    assert(!run('isValidUserName("ab")'));
    assert(!run('isValidUserName("with space")'));
    assert(run('isValidPassword("abcd")'));
    assert(!run('isValidPassword("ab c")'));
});

test("contact field validation", () => {
    assert(run('isValidId("15")') && !run('isValidId("0")') && !run('isValidId("1234567890")'));
    assert(run('isValidFullName("María  José")') && !run('isValidFullName("Maria")') && !run('isValidFullName("Maria 2")'));
    assert(run('isValidEmail("a.b@espe.edu.ec")') && !run('isValidEmail("a@b")'));
    assert(run('isValidCellPhone("0991234567")') && !run('isValidCellPhone("1991234567")'));
    assert(run('isValidInstagram("")') && !run('isValidInstagram("bad name")'));
    assert(run('isValidFacebook("")') && !run('isValidFacebook("abc")'));
    assert(!run('isValidComments("x".repeat(201))'));
    assert(run('isValidSearchText("ma.te_o@x")') && !run('isValidSearchText("a;b")'));
});

test("birth date validation", () => {
    assert(run('isValidBirthDate("29/02/2024")'));
    assert(!run('isValidBirthDate("30/02/2024")'));
    assert(!run('isValidBirthDate("1/1/2000")'));
    assert(!run('isValidBirthDate("01/01/2999")'));
    assert(!run('isValidBirthDate("01/01/1800")'));
});

test("age and next birthday", () => {
    assert.strictEqual(run("ageOf(new Date(2000,4,10), new Date(2026,4,9))"), 25);
    assert.strictEqual(run("ageOf(new Date(2000,4,10), new Date(2026,4,10))"), 26);
    assert.strictEqual(run("formatDate(nextBirthday(new Date(2000,1,29), new Date(2027,0,1)))"), "28/02/2027");
    assert.strictEqual(run("formatDate(nextBirthday(new Date(2000,0,1), new Date(2026,5,1)))"), "01/01/2027");
});

test("users", () => {
    globalThis.__s = new MemoryStorage();
    run("var users = new UserController(__s)");
    assert(run('users.authenticate("Mateo","Nacimba","Manager") !== null'));
    assert(run('users.authenticate("Mateo","wrong","Manager") === null'));
    assert(run('users.authenticate("Mateo","Nacimba","Friend") === null'));
    assert.strictEqual(run('users.authenticate("Matias","Paucar","Friend").type'), "Friend");
});

test("contacts: crud, persistence, search", () => {
    globalThis.__c = new MemoryStorage();
    run("var cc = new ContactController(__c)");
    assert.strictEqual(run("cc.findAll().length"), 6);
    run(`cc.add({id:10,fullName:"Ana Lopez",email:"ana@x.com",cellPhoneNumber:"0911111111",instagram:"",facebook:"",
        isKnown:true,type:"Job",gender:"F",hobbies:["Reading"],birthDate:"01/01/2000",comments:"a|b\\nc"})`);
    run("var cc2 = new ContactController(__c)");
    assert.strictEqual(run("cc2.findAll().length"), 7);
    assert(run('cc2.existsEmail("ANA@x.com")') && !run('cc2.existsEmail("ana@x.com", 10)'));
    assert.strictEqual(run('cc2.search("All fields","mat","","").length'), 2);
    assert.strictEqual(run('cc2.search("ID","3","","").length'), 1);
    assert.strictEqual(run('cc2.search("All fields","","","F").length'), 3);
    assert.strictEqual(run('cc2.search("All fields","","Gym","").length'), 1);
    assert.strictEqual(run("cc2.upcomingBirthdays(3).length"), 3);
    assert(run("cc2.delete(10)") && !run("cc2.delete(10)"));
});

test("reports and pdf", () => {
    for (let i = 0; i < 5; i++) {
        const data = run(`buildReport(${i}, cc)`);
        assert(data.rows.length > 0);
        const pdf = run(`buildPdf(buildReport(${i}, cc).title, buildReport(${i}, cc).columns, buildReport(${i}, cc).rows, "Mateo")`);
        assert(pdf.startsWith("%PDF-1.4") && pdf.trimEnd().endsWith("%%EOF"));
        const bytes = Buffer.from(run(`Array.from(pdfBytes(${JSON.stringify(pdf)}))`));
        fs.writeFileSync(path.join(require("os").tmpdir(), `contactsbook_js_r${i}.pdf`), bytes);
    }
});

console.log(`\n${passed} tests passed`);
