# Bus Management System - Execution Report

Matias Paucar, ByteWorks, @ESPE

The menu is shown only the first time of each execution to make the report shorter.

## 1. Create buses, try to delete and list

The deletion is denied because at least 5 buses must remain.

```text
BUS MANAGEMENT SYSTEM
1. Create bus
2. List buses
3. Search bus by ID
4. Update bus
5. Delete bus
0. Exit
Select an option: 1
ID: 1
Plate: PAB-1234
Model: Hino AK
Capacity: 45
Fare per passenger: 0.35
Bus created successfully.

Select an option: 1
ID: 2
Plate: PBC-2345
Model: Mercedes OF 1721
Capacity: 50
Fare per passenger: 0.35
Bus created successfully.

Select an option: 1
ID: 3
Plate: PCD-3456
Model: Volkswagen 17.210
Capacity: 42
Fare per passenger: 0.30
Bus created successfully.

Select an option: 1
ID: 4
Plate: PDE-4567
Model: Chevrolet FTR
Capacity: 40
Fare per passenger: 0.35
Bus created successfully.

Select an option: 1
ID: 5
Plate: PEF-5678
Model: Scania K310
Capacity: 48
Fare per passenger: 1.25
Bus created successfully.

Select an option: 5
Bus ID: 1
Deletion denied. At least 5 buses must remain in the system.

Select an option: 2
ID: 1 | Plate: PAB-1234 | Model: Hino AK | Capacity: 45 | Fare: $0.35 | Maximum income: $15.75
ID: 2 | Plate: PBC-2345 | Model: Mercedes OF 1721 | Capacity: 50 | Fare: $0.35 | Maximum income: $17.50
ID: 3 | Plate: PCD-3456 | Model: Volkswagen 17.210 | Capacity: 42 | Fare: $0.30 | Maximum income: $12.60
ID: 4 | Plate: PDE-4567 | Model: Chevrolet FTR | Capacity: 40 | Fare: $0.35 | Maximum income: $14.00
ID: 5 | Plate: PEF-5678 | Model: Scania K310 | Capacity: 48 | Fare: $1.25 | Maximum income: $60.00

Select an option: 0
Goodbye.
```

## 2. Run again: the data was read from buses.json

Search, create, update, delete, repeated id and wrong capacity.

```text
BUS MANAGEMENT SYSTEM
1. Create bus
2. List buses
3. Search bus by ID
4. Update bus
5. Delete bus
0. Exit
Select an option: 3
Bus ID: 2
ID: 2 | Plate: PBC-2345 | Model: Mercedes OF 1721 | Capacity: 50 | Fare: $0.35 | Maximum income: $17.50

Select an option: 1
ID: 6
Plate: PFG-6789
Model: Hino FC
Capacity: 30
Fare per passenger: 0.35
Bus created successfully.

Select an option: 4
ID: 4
Plate: PDE-4567
Model: Chevrolet FTR
Capacity: 44
Fare per passenger: 0.40
Bus updated successfully.

Select an option: 5
Bus ID: 6
Bus deleted successfully.

Select an option: 1
ID: 1
Plate: PXX-0000
Model: Repeated
Capacity: 10
Fare per passenger: 1
A bus with that ID already exists.

Select an option: 1
ID: 7
Plate: PXX-0001
Model: Zero
Capacity: 0
Fare per passenger: 1
Capacity must be positive and fare cannot be negative.

Select an option: 2
ID: 1 | Plate: PAB-1234 | Model: Hino AK | Capacity: 45 | Fare: $0.35 | Maximum income: $15.75
ID: 2 | Plate: PBC-2345 | Model: Mercedes OF 1721 | Capacity: 50 | Fare: $0.35 | Maximum income: $17.50
ID: 3 | Plate: PCD-3456 | Model: Volkswagen 17.210 | Capacity: 42 | Fare: $0.30 | Maximum income: $12.60
ID: 4 | Plate: PDE-4567 | Model: Chevrolet FTR | Capacity: 44 | Fare: $0.40 | Maximum income: $17.60
ID: 5 | Plate: PEF-5678 | Model: Scania K310 | Capacity: 48 | Fare: $1.25 | Maximum income: $60.00

Select an option: 0
Goodbye.
```
