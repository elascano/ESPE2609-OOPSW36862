/** Calendar widget: month/year selectors and a grid of days. */

interface CalendarOptions {
    initial?: Date | null;
    maxDate?: Date | null;
    marks?: Map<string, string>;          // key "month-day" -> names
    onSelect?: (date: Date) => void;
    onMonthChange?: (year: number, month: number) => void;
}

class CalendarWidget {
    readonly el: HTMLElement;
    private year: number;
    private month: number; // 1..12
    private selected: Date | null;
    private marks: Map<string, string>;
    private readonly grid = h("div", { class: "cal-grid" });
    private readonly hint = h("div", { class: "cal-hint" }, "\u00A0");
    private readonly monthSelect: HTMLSelectElement;
    private readonly yearInput: HTMLInputElement;

    constructor(private options: CalendarOptions = {}) {
        const start = options.initial ?? new Date();
        this.year = start.getFullYear();
        this.month = start.getMonth() + 1;
        this.selected = options.initial ?? null;
        this.marks = options.marks ?? new Map();

        this.monthSelect = h("select", { onchange: () => this.controlsChanged() },
            ...MONTH_NAMES.map((name, i) => h("option", { value: String(i + 1) }, name)));
        this.yearInput = h("input", { type: "number", min: "1900", max: "2100", class: "year",
            onchange: () => this.controlsChanged() });
        const nav = (text: string, months: number): HTMLElement =>
            h("button", { type: "button", class: "nav", onclick: () => this.move(months) }, text);
        const header = h("div", { class: "cal-header" }, nav("<<", -12), nav("<", -1),
            this.monthSelect, this.yearInput, nav(">", 1), nav(">>", 12));
        this.el = h("div", { class: "calendar" }, header, this.grid, this.hint);
        this.syncControls();
        this.render();
    }

    setMarks(marks: Map<string, string>): void {
        this.marks = marks;
        this.render();
    }

    setSelected(date: Date): void {
        this.selected = date;
        this.year = date.getFullYear();
        this.month = date.getMonth() + 1;
        this.syncControls();
        this.render();
    }

    showMonth(year: number, month: number): void {
        this.year = year;
        this.month = month;
        this.syncControls();
        this.render();
        this.options.onMonthChange?.(year, month);
    }

    private syncControls(): void {
        this.monthSelect.value = String(this.month);
        this.yearInput.value = String(this.year);
    }

    private controlsChanged(): void {
        const year = Number(this.yearInput.value);
        if (Number.isInteger(year) && year >= 1900 && year <= 2100) {
            this.showMonth(year, Number(this.monthSelect.value));
        } else {
            this.syncControls();
        }
    }

    private move(months: number): void {
        const index = this.year * 12 + (this.month - 1) + months;
        const year = Math.floor(index / 12);
        if (year >= 1900 && year <= 2100) {
            this.showMonth(year, (index % 12) + 1);
        }
    }

    private render(): void {
        const cells: HTMLElement[] = ["Mo", "Tu", "We", "Th", "Fr", "Sa", "Su"]
            .map((d) => h("div", { class: "cal-day-name" }, d));
        const offset = (new Date(this.year, this.month - 1, 1).getDay() + 6) % 7; // Monday first
        const length = new Date(this.year, this.month, 0).getDate();
        const today = startOfToday();
        for (let i = 0; i < offset; i++) {
            cells.push(h("div", { class: "cal-empty" }));
        }
        for (let day = 1; day <= length; day++) {
            const date = new Date(this.year, this.month - 1, day);
            const column = (offset + day - 1) % 7;
            const mark = this.marks.get(`${this.month}-${day}`);
            const disabled = !!this.options.maxDate && date.getTime() > this.options.maxDate.getTime();
            const classes = ["cal-cell"];
            if (column >= 5) { classes.push("weekend"); }
            if (mark) { classes.push("marked"); }
            if (date.getTime() === today.getTime()) { classes.push("today"); }
            if (this.selected && date.getTime() === this.selected.getTime()) { classes.push("selected"); }
            if (disabled) { classes.push("disabled"); }
            const cell = h("div", { class: classes.join(" "), title: mark ? `Birthday: ${mark}` : undefined }, String(day));
            if (mark) {
                cell.addEventListener("mouseenter", () => { this.hint.textContent = `Birthday: ${mark}`; });
                cell.addEventListener("mouseleave", () => { this.hint.textContent = "\u00A0"; });
            }
            if (!disabled) {
                cell.addEventListener("click", () => {
                    this.selected = date;
                    this.render();
                    this.options.onSelect?.(date);
                });
            }
            cells.push(cell);
        }
        this.grid.replaceChildren(...cells);
    }
}

/** Birthday marks (month-day -> names) for a list of contacts. */
function birthdayMarks(contacts: Contact[]): Map<string, string> {
    const marks = new Map<string, string>();
    for (const c of contacts) {
        const date = parseDate(c.birthDate) as Date;
        const key = `${date.getMonth() + 1}-${date.getDate()}`;
        marks.set(key, marks.has(key) ? `${marks.get(key)}, ${c.fullName}` : c.fullName);
    }
    return marks;
}

/** Modal calendar to pick a date. Resolves with the date or null when cancelled. */
function pickDate(initial: Date | null, maxDate: Date | null): Promise<Date | null> {
    return new Promise((resolve) => {
        let result: Date | null = null;
        let close: () => void = () => undefined;
        const calendar = new CalendarWidget({
            initial, maxDate,
            onSelect: (date) => { result = date; close(); },
        });
        const today = startOfToday();
        const body = h("div", {}, calendar.el, h("div", { class: "buttons" },
            h("button", { type: "button", onclick: () => {
                if (!maxDate || today.getTime() <= maxDate.getTime()) {
                    result = today;
                    close();
                } else {
                    calendar.showMonth(today.getFullYear(), today.getMonth() + 1);
                }
            } }, "Today"),
            h("button", { type: "button", onclick: () => close() }, "Cancel")));
        close = openModal("Select a date", body, () => resolve(result));
    });
}
