/** DOM helpers shared by every screen. */

type Child = Node | string | null | undefined | false;

function h<K extends keyof HTMLElementTagNameMap>(tag: K, props: Record<string, any> = {},
                                                   ...children: Child[]): HTMLElementTagNameMap[K] {
    const el = document.createElement(tag);
    for (const [key, value] of Object.entries(props)) {
        if (value === undefined || value === null || value === false) {
            continue;
        }
        if (key === "class") {
            el.className = value;
        } else if (key.startsWith("on") && typeof value === "function") {
            el.addEventListener(key.slice(2).toLowerCase(), value);
        } else if (key in el) {
            (el as any)[key] = value;
        } else {
            el.setAttribute(key, String(value));
        }
    }
    for (const child of children) {
        if (child) {
            el.append(child);
        }
    }
    return el;
}

function titleBar(text: string): HTMLElement {
    return h("div", { class: "title-bar" }, h("h1", {}, text));
}

/** Only lets the user type characters that match the regex (per character) up to maxLength. */
function restrictInput(input: HTMLInputElement | HTMLTextAreaElement, allowedChar: RegExp, maxLength: number): void {
    let last = input.value;
    input.addEventListener("input", () => {
        const value = input.value;
        if (value.length <= maxLength && [...value].every((ch) => allowedChar.test(ch))) {
            last = value;
        } else {
            input.value = last;
        }
    });
}

/** Red background / border for the wrong fields. */
function markInvalid(el: HTMLElement, invalid: boolean): void {
    el.classList.toggle("invalid", invalid);
}

function showInfo(message: string): void {
    window.alert(message);
}

function showWarning(message: string): void {
    window.alert(message);
}

function confirmAction(message: string): boolean {
    return window.confirm(message);
}

interface TableApi {
    el: HTMLElement;
    setRows(rows: Cell[][]): void;
    selectedRow(): Cell[] | null;
}

/** Table with clickable headers (sort), row selection and double click. */
function makeTable(columns: string[], onSelect?: () => void, onDoubleClick?: () => void): TableApi {
    let rows: Cell[][] = [];
    let selected = -1;
    let sortColumn = -1;
    let ascending = true;
    const thead = h("thead");
    const tbody = h("tbody");
    const table = h("table", { class: "data-table" }, thead, tbody);

    const render = (): void => {
        thead.replaceChildren(h("tr", {}, ...columns.map((name, c) => {
            const arrow = sortColumn === c ? (ascending ? " \u25B2" : " \u25BC") : "";
            return h("th", { onclick: () => sortBy(c) }, name + arrow);
        })));
        tbody.replaceChildren(...rows.map((row, r) => h("tr", {
            class: r === selected ? "selected" : "",
            onclick: () => { selected = r; render(); onSelect?.(); },
            ondblclick: () => onDoubleClick?.(),
        }, ...row.map((cell) => h("td", {}, String(cell))))));
    };
    const sortBy = (c: number): void => {
        ascending = sortColumn === c ? !ascending : true;
        sortColumn = c;
        const chosen = selected >= 0 ? rows[selected] : null;
        rows.sort((a, b) => {
            const x = a[c], y = b[c];
            const result = typeof x === "number" && typeof y === "number"
                ? x - y : String(x).localeCompare(String(y), undefined, { numeric: true, sensitivity: "base" });
            return ascending ? result : -result;
        });
        selected = chosen ? rows.indexOf(chosen) : -1;
        render();
    };
    render();
    return {
        el: h("div", { class: "table-wrap" }, table),
        setRows(newRows: Cell[][]): void {
            rows = newRows.map((r) => [...r]);
            selected = -1;
            sortColumn = -1;
            render();
            onSelect?.();
        },
        selectedRow(): Cell[] | null {
            return selected >= 0 ? rows[selected] : null;
        },
    };
}

/** Prints an element: the rest of the page is hidden by the print stylesheet. */
function printElement(content: HTMLElement): void {
    const area = document.getElementById("print-area") as HTMLElement;
    area.replaceChildren(content);
    window.print();
    window.setTimeout(() => area.replaceChildren(), 500);
}

function downloadBlob(name: string, bytes: Uint8Array, mime: string): void {
    const url = URL.createObjectURL(new Blob([bytes as BlobPart], { type: mime }));
    const link = h("a", { href: url, download: name });
    document.body.append(link);
    link.click();
    link.remove();
    window.setTimeout(() => URL.revokeObjectURL(url), 2000);
}

/** Modal window; returns a function that closes it. */
function openModal(title: string, body: HTMLElement, onClose?: () => void): () => void {
    const overlay = h("div", { class: "overlay" });
    const close = (): void => {
        overlay.remove();
        onClose?.();
    };
    overlay.append(h("div", { class: "modal" },
        h("div", { class: "modal-title" }, title, h("button", { class: "link", onclick: close }, "\u2715")),
        body));
    overlay.addEventListener("click", (e) => { if (e.target === overlay) { close(); } });
    document.body.append(overlay);
    return close;
}

function reportAsHtml(data: ReportData): HTMLElement {
    return h("div", { class: "print-report" },
        h("h2", {}, `Contacts Book - ${data.title}`),
        h("table", { class: "data-table" },
            h("thead", {}, h("tr", {}, ...data.columns.map((c) => h("th", {}, c)))),
            h("tbody", {}, ...data.rows.map((row) => h("tr", {}, ...row.map((cell) => h("td", {}, String(cell))))))));
}

function guideAsHtml(): HTMLElement {
    const box = h("div", { class: "guide" }, h("h2", {}, GUIDE_TITLE));
    for (const [title, body] of GUIDE_SECTIONS) {
        box.append(h("h3", {}, title), h("p", { style: "white-space:pre-line" }, body));
    }
    return box;
}
