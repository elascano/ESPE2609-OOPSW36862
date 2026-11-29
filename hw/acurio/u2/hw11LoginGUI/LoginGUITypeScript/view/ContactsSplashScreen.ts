function showScreen(screenId: string): void {
    const screens = document.querySelectorAll<HTMLElement>(".screen");

    for (const screen of screens) {
        screen.style.display = "none";
    }

    const selectedScreen = document.getElementById(screenId);

    if (selectedScreen) {
        selectedScreen.style.display = "block";
    }
}

function showSplash(): void {
    showScreen("splashScreen");
}
