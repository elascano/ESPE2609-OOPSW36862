/** Main menu: navigation buttons, statistics, calendar widget and next birthdays. */

function buildMenuView(app: App): HTMLElement {
    const user = app.user as User;
    const contacts = app.contacts.findAll();
    const today = startOfToday();
    const known = contacts.filter((c) => c.isKnown).length;
    const thisMonth = contacts.filter((c) => (parseDate(c.birthDate) as Date).getMonth() === today.getMonth()).length;

    const btnAdd = h("button", { disabled: !app.isManager, onclick: () => app.showAdd() }, "Add contact");
    const buttons = h("div", { class: "menu-buttons" }, btnAdd,
        h("button", { onclick: () => app.showSearch() }, "Search contacts"),
        h("button", { onclick: () => app.showCalendar() }, "Birthdays calendar"),
        h("button", { onclick: () => app.showReports() }, "Reports"));

    const next = h("ul", { class: "next-birthdays" }, ...app.contacts.upcomingBirthdays(4).map((c) => {
        const date = nextBirthday(parseDate(c.birthDate) as Date, today);
        const days = daysBetween(today, date);
        return h("li", {}, `${c.fullName}  ${pad2(date.getDate())}/${pad2(date.getMonth() + 1)}  `
            + (days === 0 ? "(TODAY!)" : `(in ${days} days)`));
    }));

    const calendar = new CalendarWidget({ marks: birthdayMarks(contacts) });
    const clock = h("span", {});
    const tick = (): void => {
        clock.textContent = new Date().toLocaleString("en-US", {
            weekday: "long", day: "2-digit", month: "long", year: "numeric",
            hour: "2-digit", minute: "2-digit", second: "2-digit", hour12: false,
        });
    };
    tick();
    const timer = window.setInterval(tick, 1000);
    app.onLeave(() => window.clearInterval(timer));

    return h("div", { class: "card" }, titleBar("MATEO'S CONTACT BOOK"),
        h("div", { class: "menu-body" },
            h("div", { class: "menu-left" },
                h("h2", {}, `Welcome, ${user.userName} (${user.type})`),
                buttons,
                h("p", {}, `Total contacts: ${contacts.length}   |   Known: ${known}   |   Birthdays this month: ${thisMonth}`),
                h("h3", {}, "Next birthdays:"), next),
            h("fieldset", { class: "menu-right" }, h("legend", {}, "Calendar (orange = birthday)"), calendar.el)),
        h("div", { class: "status-bar" }, h("span", {}, "Contacts Book 0.9.0"), clock));
}
