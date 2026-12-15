/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
import { ContactsBookSplashScreen } from "./view/ContactsBookSplashScreen";
import { FrmContacts } from "./view/FrmContacts";
import { FrmContactsBook } from "./view/FrmContactsBook";
import { FrmLogin } from "./view/FrmLogin";

const root = document.querySelector<HTMLElement>("#app")!;

// order of the windows: splash screen -> login -> contacts book <-> contacts
const showSplashScreen = () => new ContactsBookSplashScreen(root, showLogin).show();
const showLogin = () => new FrmLogin(root, showContactsBook, showSplashScreen).show();
const showContactsBook = () => new FrmContactsBook(root, showContacts, showSplashScreen).show();
const showContacts = () => new FrmContacts(root, showContactsBook).show();

showSplashScreen();
