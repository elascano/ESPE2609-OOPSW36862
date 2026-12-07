# Punto de entrada: Splash -> Login -> Contacts Book
# @author Andrés Pachacama, ByteWorks, @ESPE
import tkinter as tk

from view.contacts_book_splash_screen import ContactsBookSplashScreen
from view.frm_contacts_book import FrmContactsBook
from view.frm_login import FrmLogin


class ContactsBookApp:

    def __init__(self):
        self.root = tk.Tk()
        self._screen = None

    def _change_screen(self, create_screen):
        if self._screen is not None:
            self._screen.destroy()
        self._screen = create_screen()

    def show_splash(self):
        self._change_screen(lambda: ContactsBookSplashScreen(self.root, on_continue=self.show_login))

    def show_login(self):
        self._change_screen(lambda: FrmLogin(self.root, on_login=self.show_contacts_book,
                                             on_cancel=self.show_splash))

    def show_contacts_book(self, user_name: str, user_type: str):
        self._change_screen(lambda: FrmContactsBook(self.root, user_name, user_type,
                                                    on_logout=self.show_login))

    def run(self):
        self.show_splash()
        self.root.mainloop()


if __name__ == "__main__":
    ContactsBookApp().run()
