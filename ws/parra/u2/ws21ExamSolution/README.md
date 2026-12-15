# ws21 Exam Solution - Vehicle App

Solution of the Unit 1 exam (exercise 33, Vehicle: create and read from a JSON file using arrays),
solved again with the help of AI in **Java**, **Python** and **TypeScript**.

Improvements compared with my exam:

- Separated in `model`, `controller` and `view` (MVC).
- New options: show, search by ID, update and delete vehicles.
- Validation of the ID (no duplicates), year (>= 1886) and empty fields.

| Language | How to run |
|---|---|
| Java | open `java/VehicleApp` in NetBeans and run |
| Python | `cd python/VehicleApp` and `python main.py` |
| TypeScript | `cd typescript/VehicleApp`, `npm install` and `npm start` |

The vehicles are saved in `data/vehicles.json`.

Author: Carlos Parra
