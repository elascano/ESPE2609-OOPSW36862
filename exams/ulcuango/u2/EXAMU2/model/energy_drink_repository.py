import json
import os
from typing import Optional
from model.energy_drink import EnergyDrink


class EnergyDrinkRepository:
    def __init__(self, file_path: str = "energy_drinks.json"):
        self.__file_path = file_path
        self.__initialize_database()

    def __initialize_database(self) -> None:
        if not os.path.exists(self.__file_path):
            initial_data = [
                {"id": 1, "name": "Monster Energy Green 473ml", "base_price": 2.50},
                {"id": 2, "name": "Red Bull Original 250ml", "base_price": 2.20},
                {"id": 3, "name": "Vive 100 Original 300ml", "base_price": 1.00}
            ]
            with open(self.__file_path, "w", encoding="utf-8") as file:
                json.dump(initial_data, file, indent=4)

    def find_by_id(self, id: int) -> Optional[EnergyDrink]:
        with open(self.__file_path, "r", encoding="utf-8") as file:
            records = json.load(file)

        for item in records:
            if item["id"] == id:
                return EnergyDrink(
                    id=item["id"],
                    name=item["name"],
                    base_price=float(item["base_price"])
                )
        return None