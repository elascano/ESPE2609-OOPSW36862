from datetime import date
from animalfarmapp.model.farm_animal import FarmAnimal
from animalfarmapp.model.graze import Graze
from animalfarmapp.model.feed import Feed

# @author Renata Olalla, Binary Bosses, @ESPE


class Sheep(FarmAnimal, Graze, Feed):

    def __init__(self, is_sheared: bool, last_sheering: date,
                 id: int, breed: str, born_on_date: date, is_meat: bool):
        super().__init__(id, breed, born_on_date, is_meat)
        self._is_sheared = is_sheared
        self._last_sheering = last_sheering

    def shear_sheep(self):
        self._is_sheared = True
        self._last_sheering = date.today()
        print("Sheep is sheared")

    # ---------- interface Graze ----------
    def graze(self, location: str) -> None:
        print(f"sheep {self.id} is grazing in {location}")

    # ---------- interface Feed ----------
    def feed(self, food: str, kilograms: float) -> None:
        print(f"sheep {self.id} is eating {kilograms} kg of {food}")

    # ---------- new methods ----------
    def is_ready_to_shear(self) -> bool:
        return not self._is_sheared

    def grow_wool(self) -> None:
        self._is_sheared = False
        print(f"sheep {self.id} has grown its wool again")

    def __str__(self) -> str:
        return ("Sheep{" + super().__str__()
                + f"isSheared={self._is_sheared}, "
                + f"lastSheering={self.format_date(self._last_sheering)}" + "}")

    @property
    def is_sheared(self) -> bool:
        return self._is_sheared

    @is_sheared.setter
    def is_sheared(self, value: bool):
        self._is_sheared = value

    @property
    def last_sheering(self) -> date:
        return self._last_sheering

    @last_sheering.setter
    def last_sheering(self, value: date):
        self._last_sheering = value
