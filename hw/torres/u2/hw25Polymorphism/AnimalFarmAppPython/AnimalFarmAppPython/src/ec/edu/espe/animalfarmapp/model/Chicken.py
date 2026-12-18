from datetime import date

from ec.edu.espe.animalfarmapp.model.FarmAnimal import FarmAnimal
from ec.edu.espe.animalfarmapp.model.Food import Food
from ec.edu.espe.animalfarmapp.model.SellAnimal import SellAnimal


class Chicken(FarmAnimal, SellAnimal):
    """
    @author Ostin Torres, CodeLex,@ESPE
    """

    def feed(self, food: Food, amount: int) -> None:
        """
        feed the chickens with pounds of corn

        :param food: this is corn
        :param amount: this is in pound
        """
        print("feeding a chicken with " + str(amount) + " pound of " + str(food))

    def sell_animal(self, price: float) -> None:
        print("sold the chicken in " + str(price) + " dollars.")

    def lay_an_egg(self) -> None:
        self._number_of_laid_eggs_per_week += 1
        print("chicken is laying an egg")

    def __init__(self, is_molting: bool, number_of_laid_eggs_per_week: int, id: int, breed: str, born_on_date: date):
        super().__init__(id, breed, born_on_date, is_molting)
        self._is_molting = is_molting
        self._number_of_laid_eggs_per_week = number_of_laid_eggs_per_week

    def __str__(self) -> str:
        return ("Chicken{" + super().__str__() + "isMolting=" + str(self._is_molting).lower()
                + ", numberOfLaidEggsPerWeek=" + str(self._number_of_laid_eggs_per_week) + "}")

    @property
    def is_molting(self) -> bool:
        """the isMolting"""
        return self._is_molting

    @is_molting.setter
    def is_molting(self, is_molting: bool) -> None:
        self._is_molting = is_molting

    @property
    def number_of_laid_eggs_per_week(self) -> int:
        """the numberOfLaidEggsPerWeek"""
        return self._number_of_laid_eggs_per_week

    @number_of_laid_eggs_per_week.setter
    def number_of_laid_eggs_per_week(self, number_of_laid_eggs_per_week: int) -> None:
        self._number_of_laid_eggs_per_week = number_of_laid_eggs_per_week
