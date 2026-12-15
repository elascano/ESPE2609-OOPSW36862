/** Main application: keeps the menu bar and swaps the screens (navigation). */

interface MenuItem {
    label: string;
    action?: () => void;
    shortcut?: string;
    disabled?: boolean;
    items?: MenuItem[];
    separator?: boolean;
}

class App {
    readonly users: UserController;
    readonly contacts: ContactController;
    user: User | null = null;
    private cleanups: Array<() => void> = [];
    private shortcuts = new Map<string, () => void>();

    constructor(storage: KeyValueStorage) {
        this.users = new UserController(storage);
        this.contacts = new ContactController(storage);
        document.addEventListener("keydown", (e) => {
            const action = e.altKey && this.user ? this.shortcuts.get(e.key.toLowerCase()) : undefined;
            if (action) {
                e.preventDefault();
                action();
            }
        });
    }

    get isManager(): boolean {
        return this.user !== null && this.user.type === MANAGER;
    }

    /** Registers something to run when the current screen is left (timers, etc). */
    onLeave(fn: () => void): void {
        this.cleanups.push(fn);
    }

    // ------------------------------------------------------------ navigation
    show(title: string, content: HTMLElement): void {
        this.cleanups.forEach((fn) => fn());
        this.cleanups = [];
        document.title = `Contacts Book - ${title}`;
        const menu = document.getElementById("menubar") as HTMLElement;
        const screen = document.getElementById("screen") as HTMLElement;
        menu.replaceChildren(...(this.user ? [this.buildMenuBar()] : []));
        screen.replaceChildren(content);
        window.scrollTo(0, 0);
    }

    showSplash(): void { document.getElementById("menubar")?.replaceChildren(); showSplashScreen(this); }
    showLogin(): void { this.user = null; this.show("Login", buildLoginView(this)); }
    showMenu(): void { this.show("Main menu", buildMenuView(this)); }
    showAdd(): void {
        if (!this.isManager) {
            showWarning("Only a Manager can add contacts.");
            return;
        }
        this.show("Add contact", buildContactForm(this, null));
    }
    showEdit(contact: Contact): void { this.show("Edit contact", buildContactForm(this, contact)); }
    showSearch(): void { this.show("Search contacts", buildSearchView(this)); }
    showCalendar(): void { this.show("Birthdays calendar", buildCalendarView(this)); }
    showReports(): void { this.show("Reports", buildReportsView(this)); }

    loggedIn(user: User): void {
        this.user = user;
        this.showMenu();
    }

    logout(): void {
        if (confirmAction("Do you want to log out?")) {
            this.showLogin();
        }
    }

    exit(): void {
        if (confirmAction("Do you want to exit Contacts Book?")) {
            this.user = null;
            this.show("Bye", h("div", { class: "goodbye" },
                h("h1", {}, "Goodbye!"), h("p", {}, "You can close this tab."),
                h("button", { onclick: () => this.showLogin() }, "Back to login")));
        }
    }

    // ------------------------------------------------------- shared commands
    about(): void {
        showInfo("Mateo's Contact Book\nVersion 0.9.0\n\nOOP TypeScript Developers for fun\n"
            + "Mateo Nacimba (Group5) and Matias Paucar (ByteWorks)\n(C) 2026 - ESPE");
    }

    printReport(data: ReportData): void {
        printElement(reportAsHtml(data));
    }

    saveReportPdf(data: ReportData): void {
        const pdf = buildPdf(`Contacts Book - ${data.title}`, data.columns, data.rows, this.user?.userName);
        downloadBlob(`${data.title.toLowerCase().replace(/ /g, "_")}.pdf`, pdfBytes(pdf), "application/pdf");
    }

    showGuide(): void {
        const body = h("div", { class: "guide-modal" }, guideAsHtml(), h("div", { class: "buttons" },
            h("button", { onclick: () => this.printGuide() }, "Print out")));
        openModal("User Guide", body);
    }

    printGuide(): void {
        printElement(guideAsHtml());
    }

    // ------------------------------------------------------------------ menu
    private menuDefinition(): MenuItem[] {
        const allContacts = (): ReportData => buildReport(0, this.contacts);
        return [
            { label: "Contacts Book", items: [
                { label: "About", action: () => this.about() },
                { label: "Log out", action: () => this.logout() },
                { label: "", separator: true },
                { label: "Exit", shortcut: "Alt+Q", action: () => this.exit() },
            ] },
            { label: "Contact", items: [
                { label: "Main menu", shortcut: "Alt+M", action: () => this.showMenu() },
                { label: "", separator: true },
                { label: "Add", shortcut: "Alt+N", action: () => this.showAdd(), disabled: !this.isManager },
                { label: "Search", shortcut: "Alt+F", action: () => this.showSearch() },
                { label: "Birthdays calendar", shortcut: "Alt+B", action: () => this.showCalendar() },
                { label: "", separator: true },
                { label: "Reports", items: [
                    { label: "Tables on screen", shortcut: "Alt+R", action: () => this.showReports() },
                    { label: "Print out", shortcut: "Alt+P", action: () => this.printReport(allContacts()) },
                    { label: "Save as PDF", shortcut: "Alt+S", action: () => this.saveReportPdf(allContacts()) },
                ] },
            ] },
            { label: "Help", items: [
                { label: "UserGuide", items: [
                    { label: "On line", action: () => this.showGuide() },
                    { label: "Print out", action: () => this.printGuide() },
                ] },
            ] },
        ];
    }

    private buildMenuBar(): HTMLElement {
        this.shortcuts.clear();
        const render = (item: MenuItem, top: boolean): HTMLElement => {
            if (item.separator) {
                return h("li", { class: "separator" });
            }
            if (item.shortcut && item.action && !item.disabled) {
                this.shortcuts.set(item.shortcut.split("+")[1].toLowerCase(), item.action);
            }
            const li = h("li", { class: (top ? "top " : "") + (item.items ? "has-sub " : "") + (item.disabled ? "disabled" : "") });
            const label = h("span", { class: "label" }, item.label,
                item.shortcut ? h("small", {}, item.shortcut) : null);
            li.append(label);
            if (item.items) {
                li.append(h("ul", {}, ...item.items.map((sub) => render(sub, false))));
                if (top) {
                    label.addEventListener("click", () => {
                        li.classList.toggle("open");
                    });
                }
            } else if (item.action && !item.disabled) {
                const run = item.action;
                label.addEventListener("click", () => {
                    document.querySelectorAll("#menubar .open").forEach((n) => n.classList.remove("open"));
                    (document.activeElement as HTMLElement | null)?.blur();
                    run();
                });
            }
            return li;
        };
        return h("ul", { class: "menu" }, ...this.menuDefinition().map((item) => render(item, true)));
    }
}
