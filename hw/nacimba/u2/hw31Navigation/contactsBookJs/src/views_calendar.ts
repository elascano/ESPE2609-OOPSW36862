/** Calendar of birthdays. Orange days have a birthday; click a day to filter the table. */

function buildCalendarView(app: App): HTMLElement {
    const contacts = app.contacts.findAll();
    const lblInfo = h("div", {}, "\u00A0");
    const table = makeTable(["Day", "Full Name", "Birth Date", "Turns", "Cell Phone"]);

    const show = (year: number, month: number, day: number): void => {
        const rows: Cell[][] = [];
        for (const c of contacts) {
            const birth = parseDate(c.birthDate) as Date;
            if (birth.getMonth() + 1 === month && (day === 0 || birth.getDate() === day)) {
                rows.push([birth.getDate(), c.fullName, c.birthDate, year - birth.getFullYear(), c.cellPhoneNumber]);
            }
        }
        table.setRows(rows);
        lblInfo.textContent = `${rows.length} birthday(s) ` + (day === 0
            ? `in ${MONTH_NAMES[month - 1]}` : `on ${MONTH_NAMES[month - 1]} ${day}`);
    };

    const calendar = new CalendarWidget({
        marks: birthdayMarks(contacts),
        onSelect: (d) => show(d.getFullYear(), d.getMonth() + 1, d.getDate()),
        onMonthChange: (y, m) => show(y, m, 0),
    });
    const today = startOfToday();
    show(today.getFullYear(), today.getMonth() + 1, 0);

    return h("div", { class: "card wide" }, titleBar("BIRTHDAYS CALENDAR"),
        h("div", { class: "calendar-body" }, calendar.el, h("div", { class: "calendar-right" }, lblInfo, table.el)),
        h("div", { class: "buttons" },
            h("button", { type: "button", onclick: () => {
                calendar.setSelected(today);
                show(today.getFullYear(), today.getMonth() + 1, today.getDate());
            } }, "Today"),
            h("button", { type: "button", onclick: () => app.showMenu() }, "Menu")));
}
