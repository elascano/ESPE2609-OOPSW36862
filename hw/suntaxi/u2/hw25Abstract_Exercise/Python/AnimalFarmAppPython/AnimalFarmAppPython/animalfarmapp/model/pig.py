from datetime import date
from animalfarmapp.model.farm_animal import FarmAnimal
from animalfarmapp.model.graze import Graze
from animalfarmapp.model.feed import Feed

# @author Renata Olalla, Binary Bosses, @ESPE


class Pig(FarmAnimal, Graze, Feed):

    def __init__(self, is_wallowing: bool, weight_gain_per_week: float,
                 id: int, breed: str, born_on_date: date, is_meat: bool):
        super().__init__(id, breed, born_on_date, is_meat)
        self._is_wallowing = is_wallowing
        self._weight_gain_per_week = weight_gain_per_week

    def show_pig_meat_cuts(self):
        meat_cuts = ["head", "cheek", "picnic", "clear plate", "boston shoulder",
                     "back fat", "loin", "ribs", "bacon", "leg", "ham", "hock"]
        print("Avalaible cuts for the pig" + "[" + ", ".join(meat_cuts) + "]")

    # ---------- interface Graze ----------
    def graze(self, location: str) -> None:
        print(f"pig {self.id} is grazing in {location}")

    # ---------- interface Feed ----------
    def feed(self, food: str, kilograms: float) -> None:
        print(f"pig {self.id} is eating {kilograms} kg of {food}")

    # ---------- new methods ----------
    def wallow(self) -> None:
        self._is_wallowing = True
        print(f"pig {self.id} is wallowing in the mud")

    def calculate_weight_after_weeks(self, current_weight: float, weeks: int) -> float:
        return current_weight + (self._weight_gain_per_week * weeks)

    def __str__(self) -> str:
        return ("Pig{" + super().__str__()
                + f"isWallowing={self._is_wallowing}, "
                + f"weightGainPerWeek={self._weight_gain_per_week}" + "}")

    @property
    def is_wallowing(self) -> bool:
        return self._is_wallowing

    @is_wallowing.setter
    def is_wallowing(self, value: bool):
        self._is_wallowing = value

    @property
    def weight_gain_per_week(self) -> float:
        return self._weight_gain_per_week

    @weight_gain_per_week.setter
    def weight_gain_per_week(self, value: float):
        self._weight_gain_per_week = value
