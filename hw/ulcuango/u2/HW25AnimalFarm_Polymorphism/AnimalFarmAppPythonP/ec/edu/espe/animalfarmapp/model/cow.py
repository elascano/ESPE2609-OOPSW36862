from datetime import datetime
from typing import Optional
from ec.edu.espe.animalfarmapp.model.farm_animal import FarmAnimal
from ec.edu.espe.animalfarmapp.model.graze_animal import GrazeAnimal
from ec.edu.espe.animalfarmapp.model.food import Food
from ec.edu.espe.animalfarmapp.model.location import Location

class Cow(FarmAnimal, GrazeAnimal):
    def __init__(self, is_producing_milk: bool, liters_of_milk_per_week: float, id: int, breed: str, born_on_date: datetime, is_meat: bool):
        super().__init__(id, breed, born_on_date, is_meat)
        self.__is_producing_milk = is_producing_milk
        self.__liters_of_milk_per_week = liters_of_milk_per_week

    def milk(self, liters: Optional[float] = None):
        if liters is not None:
            self.__liters_of_milk_per_week += liters
            print(f"milking the cow... we got --->{liters} liters today")
        print(f"this cow has produced --->{self.__liters_of_milk_per_week}liters per week")

    def feed(self, food: Food, amount: int):
        print(f"feeding the cow with {amount} of {food}")

    def send_to_graze(self, location: Location, date: datetime):
        print(f"send the cow to {location} at {date.hour} : {date.minute}")

    def is_is_producing_milk(self) -> bool:
        return self.__is_producing_milk

    def set_is_producing_milk(self, is_producing_milk: bool):
        self.__is_producing_milk = is_producing_milk

    def get_liters_of_milk_per_week(self) -> float:
        return self.__liters_of_milk_per_week

    def set_liters_of_milk_per_week(self, liters_of_milk_per_week: float):
        self.__liters_of_milk_per_week = liters_of_milk_per_week

    def __str__(self) -> str:
        return (
            f"Cow{{{super().__str__()}isProducingMilk={str(self.__is_producing_milk).lower()}, "
            f"litersOfMilkPerWeek={self.__liters_of_milk_per_week}}}"
        )