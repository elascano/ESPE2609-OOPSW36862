/**
 * Starts the program.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class Main {
    public static void main(String[] args) {
        BusDAO model = new BusDAO(new BusFileManager("buses.json"));
        BusView view = new BusView();
        BusController controller = new BusController(model, view);
        controller.run();
    }
}
