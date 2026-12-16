from datetime import datetime
from ec.edu.espe.animalfarmapp.model.farm_animal import FarmAnimal
from ec.edu.espe.animalfarmapp.model.sell_animal import SellAnimal
from ec.edu.espe.animalfarmapp.model.food import Food

class Pig(FarmAnimal, SellAnimal):
    def __init__(self, is_wallowing: bool, weight_gain_per_week: float, id: int, breed: str, born_on_date: datetime, is_meat: bool):
        super().__init__(id, breed, born_on_date, is_meat)
        self.__is_wallowing = is_wallowing
        self.__weight_gain_per_week = weight_gain_per_week

    def show_pig_meat_cuts(self):
        meat_cuts = [
            "head", "cheek", "picnic", "clear plate", "boston shoulder",
            "back fat", "loin", "ribs", "bacon", "leg", "ham", "hock"
        ]
        print(f"Avalaible cuts for the pig{meat_cuts}")

    def feed(self, food: Food, amount: int):
        print(f"feeding the pig with {amount} kg of {food}")

    def sell_animal(self, price: float):
        print(f"sold the pig in {price} dollars.")

    def is_is_wallowing(self) -> bool:
        return self.__is_wallowing

    def set_is_wallowing(self, is_wallowing: bool):
        self.__is_wallowing = is_wallowing

    def get_weight_gain_per_week(self, weight_gain: int):
        print(f"the pig has gained {weight_gain} kg of weight")

    def set_weight_gain_per_week(self, weight_gain_per_week: float):
        self.__weight_gain_per_week = weight_gain_per_week

    def __str__(self) -> str:
        return (
            f"Pig{{{super().__str__()}isWallowing={str(self.__is_wallowing).lower()}, "
            f"weightGainPerWeek={self.__weight_gain_per_week}}}"
        )