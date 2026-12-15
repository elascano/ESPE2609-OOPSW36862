/** Entry point. */

let app: App;

function startApplication(): void {
    app = new App(window.localStorage);
    app.showSplash();
}

if (typeof document !== "undefined") {
    window.addEventListener("DOMContentLoaded", startApplication);
}
