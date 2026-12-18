from datetime import date

from ec.edu.espe.animalfarmapp.model.FarmAnimal import FarmAnimal
from ec.edu.espe.animalfarmapp.model.Food import Food
from ec.edu.espe.animalfarmapp.model.SellAnimal import SellAnimal


class Pig(FarmAnimal, SellAnimal):
    """
    @author Ostin Torres, CodeLex,@ESPE
    """

    def show_pig_meat_cuts(self) -> None:
        meat_cuts = ["head", "cheek", "picnic", "clear plate", "boston shoulder", "back fat", "loin", "ribs",
                     "bacon", "leg", "ham", "hock"]
        print("Avalaible cuts for the pig" + "[" + ", ".join(meat_cuts) + "]")

    def feed(self, food: Food, amount: int) -> None:
        print("feeding the pig with " + str(amount) + " kg of " + str(food))

    def sell_animal(self, price: float) -> None:
        print("sold the pig in " + str(price) + " dollars.")

    def __str__(self) -> str:
        return ("Pig{" + super().__str__() + "isWallowing=" + str(self._is_wallowing).lower()
                + ", weightGainPerWeek=" + str(self._weight_gain_per_week) + "}")

    def __init__(self, is_wallowing: bool, weight_gain_per_week: float, id: int, breed: str, born_on_date: date,
                 is_meat: bool):
        super().__init__(id, breed, born_on_date, is_meat)
        self._is_wallowing = is_wallowing
        self._weight_gain_per_week = weight_gain_per_week

    @property
    def is_wallowing(self) -> bool:
        """the isWallowing"""
        return self._is_wallowing

    @is_wallowing.setter
    def is_wallowing(self, is_wallowing: bool) -> None:
        self._is_wallowing = is_wallowing

    def get_weight_gain_per_week(self, weight_gain: int) -> None:
        print("the pig has gained " + str(weight_gain) + " kg of weight")

    def set_weight_gain_per_week(self, weight_gain_per_week: float) -> None:
        """
        :param weight_gain_per_week: the weightGainPerWeek to set
        """
        self._weight_gain_per_week = weight_gain_per_week
