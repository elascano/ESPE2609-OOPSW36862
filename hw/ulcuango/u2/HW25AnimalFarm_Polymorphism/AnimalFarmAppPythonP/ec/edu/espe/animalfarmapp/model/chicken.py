from datetime import datetime
from ec.edu.espe.animalfarmapp.model.farm_animal import FarmAnimal
from ec.edu.espe.animalfarmapp.model.sell_animal import SellAnimal
from ec.edu.espe.animalfarmapp.model.food import Food

class Chicken(FarmAnimal, SellAnimal):
    def __init__(self, is_molting: bool, number_of_laid_eggs_per_week: int, id: int, breed: str, born_on_date: datetime):
        super().__init__(id, breed, born_on_date, is_molting)
        self.__is_molting = is_molting
        self.__number_of_laid_eggs_per_week = number_of_laid_eggs_per_week

    def feed(self, food: Food, amount: int):
        print(f"feeding a chicken with {amount} pound of {food}")

    def sell_animal(self, price: float):
        print(f"sold the chicken in {price} dollars.")

    def lay_an_egg(self):
        self.__number_of_laid_eggs_per_week += 1
        print("chicken is laying an egg")

    def is_is_molting(self) -> bool:
        return self.__is_molting

    def set_is_molting(self, is_molting: bool):
        self.__is_molting = is_molting

    def get_number_of_laid_eggs_per_week(self) -> int:
        return self.__number_of_laid_eggs_per_week

    def set_number_of_laid_eggs_per_week(self, number_of_laid_eggs_per_week: int):
        self.__number_of_laid_eggs_per_week = number_of_laid_eggs_per_week

    def __str__(self) -> str:
        return (
            f"Chicken{{{super().__str__()}isMolting={str(self.__is_molting).lower()}, "
            f"numberOfLaidEggsPerWeek={self.__number_of_laid_eggs_per_week}}}"
        )