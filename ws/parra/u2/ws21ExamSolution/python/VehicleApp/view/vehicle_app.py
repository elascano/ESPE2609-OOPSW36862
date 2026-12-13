# @author Carlos Parra, ByteWorks, @ESPE
import os

from controller.json_file_manager import JsonFileManager
from controller.vehicle_controller import VehicleController
from model.vehicle import Vehicle

FILE = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "data", "vehicles.json")


def read_int(label: str, minimum: int) -> int:
    while True:
        try:
            value = int(input(label).strip())
            if value >= minimum:
                return value
        except ValueError:
            pass
        print(f"  Invalid value. Enter an integer >= {minimum}.")


def read_text(label: str) -> str:
    while True:
        text = input(label).strip()
        if text:
            return text
        print("  This field cannot be empty.")


def print_list(title: str, vehicles: list[Vehicle]) -> None:
    print(f"\n=== {title} ({len(vehicles)}) ===")
    if not vehicles:
        print("  (no vehicles)")
    for index, vehicle in enumerate(vehicles, start=1):
        print(f"{index}. {vehicle}")


def main() -> None:
    file_manager = JsonFileManager(FILE)
    controller = VehicleController()
    controller.set_all(file_manager.load())
    print("Hello this is Carlos's Vehicle App - Exam solution")
    print("===========================================================")

    while True:
        print("\n--- VEHICLE MENU ---")
        print("1. Add vehicle")
        print("2. Show vehicles")
        print("3. Search vehicle by ID")
        print("4. Update vehicle")
        print("5. Delete vehicle")
        print("6. Save to JSON file")
        print("7. Read from JSON file")
        print("0. Exit")
        option = input("Option: ").strip()

        if option == "1":
            id = read_int("ID (integer): ", 1)
            vehicle = Vehicle(id, read_text("Brand: "), read_text("Model: "), read_int("Year: ", 1886))
            print("  Vehicle added to the list." if controller.add(vehicle) else "  That ID already exists.")
        elif option == "2":
            print_list("Vehicles in memory", controller.get_all())
        elif option == "3":
            vehicle = controller.find_by_id(read_int("ID: ", 1))
            print(f"  {vehicle}" if vehicle else "  Vehicle not found.")
        elif option == "4":
            id = read_int("ID of the vehicle to update: ", 1)
            if controller.find_by_id(id) is None:
                print("  Vehicle not found.")
            else:
                controller.update(id, read_text("New brand: "), read_text("New model: "), read_int("New year: ", 1886))
                print("  Vehicle updated.")
        elif option == "5":
            print("  Vehicle deleted." if controller.delete(read_int("ID: ", 1)) else "  Vehicle not found.")
        elif option == "6":
            file_manager.save(controller.get_all())
            print(f"  {len(controller.get_all())} vehicle(s) saved to data/vehicles.json")
        elif option == "7":
            print_list("Vehicles read from JSON file", file_manager.load())
        elif option == "0":
            print("Bye!")
            break
        else:
            print("  Invalid option.")


if __name__ == "__main__":
    main()
