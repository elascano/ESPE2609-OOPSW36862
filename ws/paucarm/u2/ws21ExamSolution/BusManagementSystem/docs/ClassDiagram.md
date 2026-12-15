# Bus Management System - Class Diagram

Matias Paucar, ByteWorks, @ESPE

```mermaid
classDiagram
    namespace Model {
        class Bus {
            -int id
            -String plate
            -String model
            -int capacity
            -double farePerPassenger
            -double maxIncome
            +calculateMaxIncome() double
            +toString() String
        }
        class BusDAO {
            -List~Bus~ buses
            -BusFileManager fileManager
            +create(Bus bus) boolean
            +listAll() List~Bus~
            +findById(int id) Bus
            +update(Bus updatedBus) boolean
            +delete(int id) boolean
            +countBuses() int
        }
        class BusFileManager {
            -Path file
            +save(List~Bus~ buses) void
            +load() List~Bus~
        }
    }
    namespace View {
        class BusView {
            -Scanner scanner
            +showMenu() void
            +showBuses(List~Bus~ buses) void
            +showBus(Bus bus) void
            +requestBusData() Bus
            +requestId() int
            +readOption() int
            +showMessage(String message) void
        }
    }
    namespace Controller {
        class BusController {
            -BusDAO model
            -BusView view
            +createBus() void
            +listBuses() void
            +searchBus() void
            +updateBus() void
            +deleteBus() void
            +run() void
        }
    }
    class Main {
        +main(String[] args)$ void
    }
    BusDAO o-- "0..*" Bus
    BusDAO --> BusFileManager
    BusController --> BusDAO
    BusController --> BusView
    BusView ..> Bus
    BusFileManager ..> Bus
    Main ..> BusController
```

Getters and setters are not shown.
