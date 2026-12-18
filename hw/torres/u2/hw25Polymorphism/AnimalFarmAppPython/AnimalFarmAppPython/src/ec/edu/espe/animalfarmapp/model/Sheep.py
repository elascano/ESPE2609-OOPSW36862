from datetime import date, datetime

from ec.edu.espe.animalfarmapp.model.FarmAnimal import FarmAnimal
from ec.edu.espe.animalfarmapp.model.Food import Food
from ec.edu.espe.animalfarmapp.model.GrazeAnimalI import GrazeAnimalI
from ec.edu.espe.animalfarmapp.model.Location import Location


class Sheep(FarmAnimal, GrazeAnimalI):
    """
    @author Ostin Torres, CodeLex,@ESPE
    """

    def shear_sheep(self) -> None:
        print("Sheep is sheared")

    def feed(self, food: Food, amount: int) -> None:
        print("feeding the sheep with " + str(amount) + " kg of " + str(food))

    def send_to_graze(self, location: Location, date: datetime) -> None:
        print("send the sheep to " + str(location) + " at " + str(date.hour) + " : " + str(date.minute))

    def __str__(self) -> str:
        return ("Sheep{" + super().__str__() + "isSheared=" + str(self._is_sheared).lower()
                + ", lastSheering=" + str(self._last_sheering) + "}")

    def __init__(self, is_sheared: bool, last_sheering: date, id: int, breed: str, born_on_date: date,
                 is_meat: bool):
        super().__init__(id, breed, born_on_date, is_meat)
        self._is_sheared = is_sheared
        self._last_sheering = last_sheering

    @property
    def is_sheared(self) -> bool:
        """the isSheared"""
        return self._is_sheared

    @is_sheared.setter
    def is_sheared(self, is_sheared: bool) -> None:
        self._is_sheared = is_sheared

    @property
    def last_sheering(self) -> date:
        """the lastSheering"""
        return self._last_sheering

    @last_sheering.setter
    def last_sheering(self, last_sheering: date) -> None:
        self._last_sheering = last_sheering
