/** Tiny helpers to build the screens by code (like the hand-written Swing forms). */

type Attrs = Record<string, string | boolean | number | undefined>;

export function el<K extends keyof HTMLElementTagNameMap>(
  tag: K,
  attrs: Attrs = {},
  ...children: (Node | string)[]
): HTMLElementTagNameMap[K] {
  const node = document.createElement(tag);
  for (const [name, value] of Object.entries(attrs)) {
    if (value === undefined || value === false) continue;
    if (name === "class") node.className = String(value);
    else if (value === true) node.setAttribute(name, "");
    else node.setAttribute(name, String(value));
  }
  for (const child of children) node.append(child);
  return node;
}

/** Modal message (like JOptionPane.showMessageDialog). */
export function showDialog(title: string, message: string, kind: "info" | "warning" = "info"): void {
  const dlg = el("dialog", { class: `dlg dlg-${kind}` });
  const ok = el("button", { type: "button", class: "btn btn-primary" }, "OK");
  dlg.append(el("h3", {}, title), el("pre", {}, message), el("div", { class: "dlg-actions" }, ok));
  const close = () => {
    dlg.remove();
  };
  ok.addEventListener("click", close);
  dlg.addEventListener("cancel", close);
  document.body.append(dlg);
  if (typeof dlg.showModal === "function") dlg.showModal();
  else dlg.setAttribute("open", "");
  ok.focus();
}
