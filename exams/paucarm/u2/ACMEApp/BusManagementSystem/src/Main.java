public class Main {
    public static void main(String[] args) {
        BusDAO model = new BusDAO();
        BusView view = new BusView();
        BusController controller = new BusController(model, view);
        controller.run();
    }
}
