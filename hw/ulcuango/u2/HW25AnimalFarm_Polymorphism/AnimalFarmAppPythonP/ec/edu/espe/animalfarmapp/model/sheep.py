from datetime import datetime
from ec.edu.espe.animalfarmapp.model.farm_animal import FarmAnimal
from ec.edu.espe.animalfarmapp.model.graze_animal import GrazeAnimal
from ec.edu.espe.animalfarmapp.model.food import Food
from ec.edu.espe.animalfarmapp.model.location import Location

class Sheep(FarmAnimal, GrazeAnimal):
    def __init__(self, is_sheared: bool, last_sheering: datetime, id: int, breed: str, born_on_date: datetime, is_meat: bool):
        super().__init__(id, breed, born_on_date, is_meat)
        self.__is_sheared = is_sheared
        self.__last_sheering = last_sheering

    def shear_sheep(self):
        print("Sheep is sheared")

    def feed(self, food: Food, amount: int):
        print(f"feeding the sheep with {amount} kg of {food}")

    def send_to_graze(self, location: Location, date: datetime):
        print(f"send the sheep to {location} at {date.hour} : {date.minute}")

    def is_is_sheared(self) -> bool:
        return self.__is_sheared

    def set_is_sheared(self, is_sheared: bool):
        self.__is_sheared = is_sheared

    def get_last_sheering(self) -> datetime:
        return self.__last_sheering

    def set_last_sheering(self, last_sheering: datetime):
        self.__last_sheering = last_sheering

    def __str__(self) -> str:
        return (
            f"Sheep{{{super().__str__()}isSheared={str(self.__is_sheared).lower()}, "
            f"lastSheering={self.__last_sheering}}}"
        )