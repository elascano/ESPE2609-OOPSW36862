function showLogin(): void {
    showScreen("loginScreen");

    (document.getElementById("userName") as HTMLInputElement).value = "";
    (document.getElementById("password") as HTMLInputElement).value = "";
    (document.getElementById("userType") as HTMLSelectElement).selectedIndex = 0;
}

function login(): void {
    const userName = (document.getElementById("userName") as HTMLInputElement).value;
    const passwordInput = document.getElementById("password") as HTMLInputElement;

    if (userName === "Julian" && passwordInput.value === "Jaramillo") {
        showContactsBook();
    } else {
        alert("Invalid username or password");
        passwordInput.value = "";
        (document.getElementById("userName") as HTMLInputElement).focus();
    }
}
