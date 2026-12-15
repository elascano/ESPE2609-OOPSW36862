"use strict";
function showLogin() {
    showScreen("loginScreen");
    document.getElementById("userName").value = "";
    document.getElementById("password").value = "";
    document.getElementById("userType").selectedIndex = 0;
}
function login() {
    const userName = document.getElementById("userName").value;
    const passwordInput = document.getElementById("password");
    if (userName === "Julian" && passwordInput.value === "Jaramillo") {
        showContactsBook();
    }
    else {
        alert("Invalid username or password");
        passwordInput.value = "";
        document.getElementById("userName").focus();
    }
}
