from datetime import date, datetime
from typing import Optional, Union

from ec.edu.espe.animalfarmapp.model.FarmAnimal import FarmAnimal
from ec.edu.espe.animalfarmapp.model.Food import Food
from ec.edu.espe.animalfarmapp.model.GrazeAnimalI import GrazeAnimalI
from ec.edu.espe.animalfarmapp.model.Location import Location


class Cow(FarmAnimal, GrazeAnimalI):
    """
    @author Ostin Torres, CodeLex,@ESPE
    """

    def milk(self, liters: Optional[Union[int, float]] = None) -> None:
        # Python no tiene sobrecarga de métodos: milk(), milk(float) y milk(int)
        # de Java se unen en un solo método con un parámetro opcional.
        if liters is None:
            print("this cow has produced --->" + str(self._liters_of_milk_per_week) + "liters per week")
            return
        self._liters_of_milk_per_week += liters
        print("milking the cow... we got --->" + str(liters) + " liters today")
        print("this cow has produced --->" + str(self._liters_of_milk_per_week) + "liters per week")

    def feed(self, food: Food, amount: int) -> None:
        print("feeding the cow with " + str(amount) + " of " + str(food))

    def __init__(self, is_producing_milk: bool, liters_of_milk_per_week: float, id: int, breed: str,
                 born_on_date: date, is_meat: bool):
        super().__init__(id, breed, born_on_date, is_meat)
        self._is_producing_milk = is_producing_milk
        self._liters_of_milk_per_week = liters_of_milk_per_week

    def send_to_graze(self, location: Location, date: datetime) -> None:
        print("send the cow to " + str(location) + " at " + str(date.hour) + " : " + str(date.minute))

    def __str__(self) -> str:
        return ("Cow{" + super().__str__() + "isProducingMilk=" + str(self._is_producing_milk).lower()
                + ", litersOfMilkPerWeek=" + str(self._liters_of_milk_per_week) + "}")

    @property
    def is_producing_milk(self) -> bool:
        """the isProducingMilk"""
        return self._is_producing_milk

    @is_producing_milk.setter
    def is_producing_milk(self, is_producing_milk: bool) -> None:
        self._is_producing_milk = is_producing_milk

    @property
    def liters_of_milk_per_week(self) -> float:
        """the litersOfMilkPerWeek"""
        return self._liters_of_milk_per_week

    @liters_of_milk_per_week.setter
    def liters_of_milk_per_week(self, liters_of_milk_per_week: float) -> None:
        self._liters_of_milk_per_week = liters_of_milk_per_week
