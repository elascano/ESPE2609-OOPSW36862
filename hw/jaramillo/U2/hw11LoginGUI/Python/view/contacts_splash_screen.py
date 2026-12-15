import tkinter as tk
from view.frm_login import show_login


def show_splash(window):
    window.config(menu="")
    for widget in window.winfo_children():
        widget.destroy()

    window.title("Contacts Book - Welcome")
    window.geometry("560x370")

    tk.Label(window, text="Julian's Contact Book", font=("Arial", 20, "bold")).pack(pady=(85, 20))
    tk.Label(window, text="Runtime Dynamic Developers for fun").pack(pady=8)
    tk.Label(window, text="(C)2026     0.9.0").pack(pady=8)
    tk.Button(window, text="Continue", width=15,
              command=lambda: show_login(window)).pack(pady=25)


if __name__ == "__main__":
    window = tk.Tk()
    show_splash(window)
    window.mainloop()
