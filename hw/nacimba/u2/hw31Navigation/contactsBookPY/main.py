"""Mateo's Contact Book (Python / tkinter). Run:  python main.py"""
from contactsbook.view.app import App
from contactsbook.view.splash_screen import show_splash


def main():
    app = App()
    show_splash(app, app.show_login)
    app.mainloop()


if __name__ == "__main__":
    main()
