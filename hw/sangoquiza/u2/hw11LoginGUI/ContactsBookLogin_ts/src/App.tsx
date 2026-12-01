import { useState } from "react";
import { ContactsBookSplashScreen } from "./view/ContactsBookSplashScreen";
import { FrmLogin } from "./view/FrmLogin";
import { FrmContactsBook } from "./view/FrmContactsBook";
import { FrmContacts } from "./view/FrmContacts";

type Screen = "splash" | "login" | "book" | "addContact";

export function App() {
  const [currentScreen, setCurrentScreen] = useState<Screen>("splash");

  return (
    <>
      {currentScreen === "splash" && (
        <ContactsBookSplashScreen onContinue={() => setCurrentScreen("login")} />
      )}
      {currentScreen === "login" && (
        <FrmLogin onLoginSuccess={() => setCurrentScreen("book")} />
      )}
      {currentScreen === "book" && (
        <FrmContactsBook
          onAddContact={() => setCurrentScreen("addContact")}
          onExit={() => setCurrentScreen("splash")}
        />
      )}
      {currentScreen === "addContact" && (
        <FrmContacts onSystem={() => setCurrentScreen("book")} />
      )}
    </>
  );
}

export default App;
