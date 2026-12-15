/**
 * Connects the view with the model.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class BusController {
    private final BusDAO model;
    private final BusView view;

    public BusController(BusDAO model, BusView view) {
        this.model = model;
        this.view = view;
    }

    public void createBus() {
        Bus bus = view.requestBusData();
        if (bus.getCapacity() <= 0 || bus.getFarePerPassenger() < 0) {
            view.showMessage("Capacity must be positive and fare cannot be negative.");
            return;
        }
        boolean created = model.create(bus);
        view.showMessage(created ? "Bus created successfully." : "A bus with that ID already exists.");
    }

    public void listBuses() {
        view.showBuses(model.listAll());
    }

    public void searchBus() {
        view.showBus(model.findById(view.requestId()));
    }

    public void updateBus() {
        Bus bus = view.requestBusData();
        if (bus.getCapacity() <= 0 || bus.getFarePerPassenger() < 0) {
            view.showMessage("Capacity must be positive and fare cannot be negative.");
            return;
        }
        view.showMessage(model.update(bus) ? "Bus updated successfully." : "Bus not found.");
    }

    public void deleteBus() {
        int id = view.requestId();
        if (model.countBuses() <= 5) {
            view.showMessage("Deletion denied. At least 5 buses must remain in the system.");
            return;
        }
        view.showMessage(model.delete(id) ? "Bus deleted successfully." : "Bus not found.");
    }

    public void run() {
        int option;
        do {
            view.showMenu();
            option = view.readOption();
            switch (option) {
                case 1:
                    createBus();
                    break;
                case 2:
                    listBuses();
                    break;
                case 3:
                    searchBus();
                    break;
                case 4:
                    updateBus();
                    break;
                case 5:
                    deleteBus();
                    break;
                case 0:
                    view.showMessage("Goodbye.");
                    break;
                default:
                    view.showMessage("Invalid option.");
            }
        } while (option != 0);
    }
}
