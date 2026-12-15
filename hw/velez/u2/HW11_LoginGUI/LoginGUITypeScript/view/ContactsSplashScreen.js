"use strict";
function showScreen(screenId) {
    const screens = document.querySelectorAll(".screen");
    for (const screen of screens) {
        screen.style.display = "none";
    }
    const selectedScreen = document.getElementById(screenId);
    if (selectedScreen) {
        selectedScreen.style.display = "block";
    }
}
function showSplash() {
    showScreen("splashScreen");
}
