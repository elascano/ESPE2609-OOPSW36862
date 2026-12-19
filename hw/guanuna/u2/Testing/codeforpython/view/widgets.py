"""Componentes de apoyo para la validación visual en Tkinter."""

from __future__ import annotations

import tkinter as tk
from dataclasses import dataclass
from typing import Callable, Dict, Optional

from model.validation import ValidationResult


class ToolTip:
    """Tooltip sencillo para explicar el error de un campo."""

    def __init__(self, widget: tk.Widget) -> None:
        self._widget = widget
        self._text = ""
        self._window: Optional[tk.Toplevel] = None
        widget.bind("<Enter>", self._show, add="+")
        widget.bind("<Leave>", self._hide, add="+")

    def set_text(self, text: str) -> None:
        self._text = text or ""
        if not self._text:
            self._hide()

    def _show(self, _event=None) -> None:
        if not self._text or self._window is not None:
            return

        x = self._widget.winfo_rootx() + 12
        y = self._widget.winfo_rooty() + self._widget.winfo_height() + 6
        self._window = tk.Toplevel(self._widget)
        self._window.wm_overrideredirect(True)
        self._window.wm_geometry(f"+{x}+{y}")
        label = tk.Label(
            self._window,
            text=self._text,
            background="#fff9c4",
            foreground="#4e342e",
            relief="solid",
            borderwidth=1,
            wraplength=340,
            justify="left",
            padx=6,
            pady=3,
        )
        label.pack()

    def _hide(self, _event=None) -> None:
        if self._window is not None:
            self._window.destroy()
            self._window = None


class FieldHighlighter:
    """Pinta en rojo los campos inválidos y restaura su apariencia."""

    INVALID_BACKGROUND = "#ffcdd2"
    INVALID_BORDER = "#c62828"
    NORMAL_BACKGROUND = "#ffffff"
    NORMAL_BORDER = "#b0b0b0"
    FOCUS_BORDER = "#1976d2"

    def __init__(self) -> None:
        self._tooltips: Dict[tk.Widget, ToolTip] = {}
        self._hints: Dict[tk.Widget, str] = {}

    def register(self, widget: tk.Widget, hint: str = "") -> None:
        if widget not in self._tooltips:
            self._tooltips[widget] = ToolTip(widget)
        self.set_hint(widget, hint)

    def set_hint(self, widget: tk.Widget, hint: str) -> None:
        if widget not in self._tooltips:
            self._tooltips[widget] = ToolTip(widget)
        self._hints[widget] = hint or ""
        self._tooltips[widget].set_text(self._hints[widget])

    def mark_invalid(self, widget: tk.Widget, message: str) -> None:
        widget.configure(
            bg=self.INVALID_BACKGROUND,
            highlightbackground=self.INVALID_BORDER,
            highlightcolor=self.INVALID_BORDER,
        )
        self.set_hint(widget, message)

    def mark_valid(self, widget: tk.Widget) -> None:
        widget.configure(
            bg=self.NORMAL_BACKGROUND,
            highlightbackground=self.NORMAL_BORDER,
            highlightcolor=self.FOCUS_BORDER,
        )
        self._tooltips[widget].set_text(self._hints.get(widget, ""))


@dataclass
class FieldBinding:
    widget: tk.Widget
    field_key: str
    rule: Callable[[str], Optional[str]]
    getter: Callable[[], str]


class FieldValidationGroup:
    """Valida varios campos mientras se escribe y al perder el foco."""

    def __init__(self, highlighter: FieldHighlighter) -> None:
        self._highlighter = highlighter
        self._bindings: list[FieldBinding] = []

    def add(
        self,
        widget: tk.Widget,
        field_key: str,
        rule: Callable[[str], Optional[str]],
        getter: Optional[Callable[[], str]] = None,
        hint: str = "",
    ) -> None:
        binding = FieldBinding(widget, field_key, rule, getter or widget.get)
        self._bindings.append(binding)
        self._highlighter.register(widget, hint)

        widget.bind("<KeyRelease>", lambda _event, b=binding: self._validate(b), add="+")
        widget.bind("<FocusOut>", lambda _event, b=binding: self._validate(b), add="+")

        if isinstance(widget, tk.Text):
            widget.bind(
                "<<Modified>>",
                lambda _event, b=binding: self._on_text_modified(b),
                add="+",
            )

    def apply(self, result: ValidationResult) -> None:
        for binding in self._bindings:
            error = result.get_message(binding.field_key)
            if error is not None:
                self._highlighter.mark_invalid(binding.widget, error)
            else:
                self._highlighter.mark_valid(binding.widget)

    def validate_all(self) -> ValidationResult:
        result = ValidationResult()
        for binding in self._bindings:
            error = binding.rule(binding.getter())
            if error is not None:
                result.add_error(binding.field_key, error)
                self._highlighter.mark_invalid(binding.widget, error)
            else:
                self._highlighter.mark_valid(binding.widget)
        return result

    def clear_all(self) -> None:
        for binding in self._bindings:
            self._highlighter.mark_valid(binding.widget)

    def _validate(self, binding: FieldBinding) -> None:
        error = binding.rule(binding.getter())
        if error is not None:
            self._highlighter.mark_invalid(binding.widget, error)
        else:
            self._highlighter.mark_valid(binding.widget)

    def _on_text_modified(self, binding: FieldBinding) -> None:
        if isinstance(binding.widget, tk.Text) and binding.widget.edit_modified():
            binding.widget.edit_modified(False)
            self._validate(binding)
