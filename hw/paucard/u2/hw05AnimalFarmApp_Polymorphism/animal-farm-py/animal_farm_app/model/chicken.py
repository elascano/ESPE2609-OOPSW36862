"""
@author Denis Paucar, Sabor Code, @ESPE
"""
from datetime import date

from .farm_animal import FarmAnimal, format_bool
from .food import Food
from .sell_animal import SellAnimal


class Chicken(FarmAnimal, SellAnimal):
    def __init__(
        self,
        is_molting: bool,
        number_of_laid_eggs_per_week: int,
        id: int,
        breed: str,
        born_on_date: date,
        is_meat: bool = False,
    ):
        super().__init__(id, breed, born_on_date, is_meat)
        self._is_molting = is_molting
        self._number_of_laid_eggs_per_week = number_of_laid_eggs_per_week

    def feed(self, food: Food, amount: int) -> None:
        """Alimenta a la gallina con libras de maíz."""
        print(f"feeding a chicken with {amount} pound of {food}")

    def sell_animal(self, price: float) -> None:
        print(f"sold the chicken in {price} dollars.")

    def lay_an_egg(self) -> None:
        self._number_of_laid_eggs_per_week += 1
        print("chicken is laying an egg")

    def __str__(self) -> str:
        return (
            f"Chicken{{{super().__str__()}isMolting={format_bool(self._is_molting)}, "
            f"numberOfLaidEggsPerWeek={self._number_of_laid_eggs_per_week}}}"
        )

    @property
    def is_molting(self) -> bool:
        return self._is_molting

    @is_molting.setter
    def is_molting(self, value: bool) -> None:
        self._is_molting = value

    @property
    def number_of_laid_eggs_per_week(self) -> int:
        return self._number_of_laid_eggs_per_week

    @number_of_laid_eggs_per_week.setter
    def number_of_laid_eggs_per_week(self, value: int) -> None:
        self._number_of_laid_eggs_per_week = value
