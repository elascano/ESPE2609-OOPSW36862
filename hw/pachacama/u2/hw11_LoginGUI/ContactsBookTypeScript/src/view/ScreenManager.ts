/**
 * Muestra una sola pantalla (<section class="screen">) a la vez.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
export class ScreenManager {
    public static show(screenId: string, title: string): void {
        document.querySelectorAll<HTMLElement>(".screen").forEach((screen) => {
            screen.hidden = screen.id !== screenId;
        });
        document.title = title;
    }
}
