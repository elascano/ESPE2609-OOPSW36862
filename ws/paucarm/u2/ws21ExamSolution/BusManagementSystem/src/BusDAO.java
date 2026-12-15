import java.util.ArrayList;
import java.util.List;

/**
 * Keeps the list of buses (create, read, update and delete).
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class BusDAO {
    private final List<Bus> buses;
    private final BusFileManager fileManager;

    public BusDAO(BusFileManager fileManager) {
        this.fileManager = fileManager;
        this.buses = fileManager.load();
    }

    public boolean create(Bus bus) {
        if (findById(bus.getId()) != null) {
            return false;
        }
        buses.add(bus);
        fileManager.save(buses);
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
        fileManager.save(buses);
        return true;
    }

    public boolean delete(int id) {
        if (buses.size() <= 5) {
            return false;
        }
        Bus bus = findById(id);
        if (bus == null) {
            return false;
        }
        buses.remove(bus);
        fileManager.save(buses);
        return true;
    }

    public int countBuses() {
        return buses.size();
    }
}
