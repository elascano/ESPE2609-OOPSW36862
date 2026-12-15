import java.util.ArrayList;
import java.util.List;

public class BusDAO {
    private final List<Bus> buses = new ArrayList<>();

    public boolean create(Bus bus) {
        if (findById(bus.getId()) != null) {
            return false;
        }
        buses.add(bus);
        return true;
    }

    public List<Bus> listAll() {
        return new ArrayList<>(buses);
    }

    public Bus findById(int id) {
        for (Bus bus : buses) {
            if (bus.getId() == id) {
                return bus;
            }
        }
        return null;
    }

    public boolean update(Bus updatedBus) {
        Bus bus = findById(updatedBus.getId());
        if (bus == null) {
            return false;
        }
        bus.setPlate(updatedBus.getPlate());
        bus.setModel(updatedBus.getModel());
        bus.setCapacity(updatedBus.getCapacity());
        bus.setFarePerPassenger(updatedBus.getFarePerPassenger());
        return true;
    }

    public boolean delete(int id) {
        if (buses.size() <= 5) {
            return false;
        }
        Bus bus = findById(id);
        return bus != null && buses.remove(bus);
    }

    public int countBuses() {
        return buses.size();
    }
}
