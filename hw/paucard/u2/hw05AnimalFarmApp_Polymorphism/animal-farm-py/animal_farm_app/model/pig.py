"""
@author Denis Paucar, Sabor Code, @ESPE
"""
from datetime import date

from .farm_animal import FarmAnimal, format_bool
from .food import Food
from .sell_animal import SellAnimal


class Pig(FarmAnimal, SellAnimal):
    def __init__(
        self,
        is_wallowing: bool,
        weight_gain_per_week: float,
        id: int,
        breed: str,
        born_on_date: date,
        is_meat: bool,
    ):
        super().__init__(id, breed, born_on_date, is_meat)
        self._is_wallowing = is_wallowing
        self._weight_gain_per_week = weight_gain_per_week

    def show_pig_meat_cuts(self) -> None:
        meat_cuts = [
            "head", "cheek", "picnic", "clear plate", "boston shoulder", "back fat",
            "loin", "ribs", "bacon", "leg", "ham", "hock",
        ]
        print(f"Available cuts for the pig: [{', '.join(meat_cuts)}]")

    def show_weight_gain(self, weight_gain: int) -> None:
        """Era `getWeightGainPerWeek(int)` en Java: en realidad solo imprime un mensaje."""
        print(f"the pig has gained {weight_gain} kg of weight")

    def feed(self, food: Food, amount: int) -> None:
        print(f"feeding the pig with {amount} kg of {food}")

    def sell_animal(self, price: float) -> None:
        print(f"sold the pig in {price} dollars.")

    def __str__(self) -> str:
        return (
            f"Pig{{{super().__str__()}isWallowing={format_bool(self._is_wallowing)}, "
            f"weightGainPerWeek={self._weight_gain_per_week}}}"
        )

    @property
    def is_wallowing(self) -> bool:
        return self._is_wallowing

    @is_wallowing.setter
    def is_wallowing(self, value: bool) -> None:
        self._is_wallowing = value

    @property
    def weight_gain_per_week(self) -> float:
        return self._weight_gain_per_week

    @weight_gain_per_week.setter
    def weight_gain_per_week(self, value: float) -> None:
        self._weight_gain_per_week = value
