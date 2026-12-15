import { ContactsBookSplashScreen } from "./view/ContactsBookSplashScreen";
import { FrmContacts } from "./view/FrmContacts";
import { FrmContactsBook } from "./view/FrmContactsBook";
import { FrmLogin } from "./view/FrmLogin";

/**
 * Punto de entrada: Splash -> Login -> Contacts Book
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
document.addEventListener("DOMContentLoaded", () => {
    const frmContacts = new FrmContacts();
    let splash: ContactsBookSplashScreen;
    let login: FrmLogin;
    const contactsBook = new FrmContactsBook(frmContacts, () => login.show());
    login = new FrmLogin((userName, userType) => contactsBook.show(userName, userType), () => splash.show());
    splash = new ContactsBookSplashScreen(() => login.show());
    splash.show();
});
