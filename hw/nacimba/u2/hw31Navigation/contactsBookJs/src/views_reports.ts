/** Reports in tables, with Print out and Save as PDF. */

function buildReportsView(app: App): HTMLElement {
    let current: ReportData = buildReport(0, app.contacts);
    const holder = h("div", { class: "report-table" });
    const lblCount = h("div", {}, "\u00A0");
    const cmbReport = h("select", { onchange: () => load() },
        ...REPORT_NAMES.map((name, i) => h("option", { value: String(i) }, name)));

    const load = (): void => {
        current = buildReport(Number(cmbReport.value), app.contacts);
        const table = makeTable(current.columns);
        table.setRows(current.rows);
        holder.replaceChildren(table.el);
        lblCount.textContent = `${current.rows.length} row(s)`;
    };
    load();
    return h("div", { class: "card wide" }, titleBar("REPORTS"),
        h("div", { class: "filters" }, h("label", { class: "inline" }, "Report:", cmbReport)),
        holder, lblCount,
        h("div", { class: "buttons" },
            h("button", { type: "button", onclick: () => app.printReport(current) }, "Print out"),
            h("button", { type: "button", onclick: () => app.saveReportPdf(current) }, "Save as PDF"),
            h("button", { type: "button", onclick: () => app.showMenu() }, "Menu")));
}
