/** Builds the reports (as tables). */

const REPORT_NAMES = ["All contacts", "Contacts by type", "Contacts by gender", "Birthdays by month", "Hobbies ranking"];

function buildReport(index: number, controller: ContactController): ReportData {
    const contacts = controller.findAll();
    const birth = (c: Contact): Date => parseDate(c.birthDate) as Date;
    switch (index) {
        case 1: {
            const byType = new Map<string, number[]>();
            CONTACT_TYPES.forEach((t) => byType.set(t, [0, 0, 0]));
            for (const c of contacts) {
                const counts = byType.get(c.type) ?? [0, 0, 0];
                counts[0]++;
                counts[c.isKnown ? 1 : 2]++;
                byType.set(c.type, counts);
            }
            const rows: Cell[][] = [...byType.entries()].map(([type, n]) => [type, n[0], n[1], n[2]]);
            return { title: "Contacts by type", columns: ["Type", "Total", "Known", "Unknown"], rows };
        }
        case 2: {
            const male = contacts.filter((c) => c.gender === "M").length;
            return { title: "Contacts by gender", columns: ["Gender", "Total"],
                rows: [["Male", male], ["Female", contacts.length - male]] };
        }
        case 3: {
            const rows: Cell[][] = MONTH_NAMES.map((name, month) => {
                const names = contacts.filter((c) => birth(c).getMonth() === month)
                    .map((c) => `${c.fullName} (${birth(c).getDate()})`);
                return [name, names.length, names.join(", ")];
            });
            return { title: "Birthdays by month", columns: ["Month", "Total", "Contacts (day)"], rows };
        }
        case 4: {
            const count = new Map<string, number>();
            HOBBIES.forEach((h) => count.set(h, 0));
            contacts.forEach((c) => c.hobbies.forEach((h) => count.set(h, (count.get(h) ?? 0) + 1)));
            const rows: Cell[][] = [...count.entries()].sort((a, b) => b[1] - a[1]).map(([h, n]) => [h, n]);
            return { title: "Hobbies ranking", columns: ["Hobby", "Contacts"], rows };
        }
        default:
            return {
                title: "All contacts",
                columns: ["ID", "Full Name", "Email", "Cell Phone", "Instagram", "Facebook", "Known", "Type",
                    "Gender", "Birth Date", "Age"],
                rows: contacts.map((c): Cell[] => [c.id, c.fullName, c.email, c.cellPhoneNumber, c.instagram,
                    c.facebook, c.isKnown ? "Yes" : "No", c.type, genderName(c), c.birthDate, ageOf(birth(c))]),
            };
    }
}
