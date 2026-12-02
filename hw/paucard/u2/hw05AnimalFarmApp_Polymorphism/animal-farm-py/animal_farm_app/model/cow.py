"""
@author Denis Paucar, Sabor Code, @ESPE
"""
from datetime import date, datetime
from typing import Optional

from .farm_animal import FarmAnimal, format_bool
from .food import Food
from .graze_animal_i import GrazeAnimalI
from .location import Location


class Cow(FarmAnimal, GrazeAnimalI):
    def __init__(
        self,
        is_producing_milk: bool,
        liters_of_milk_per_week: float,
        id: int,
        breed: str,
        born_on_date: date,
        is_meat: bool,
    ):
        super().__init__(id, breed, born_on_date, is_meat)
        self._is_producing_milk = is_producing_milk
        self._liters_of_milk_per_week = liters_of_milk_per_week

    def milk(self, liters: Optional[float] = None) -> None:
        """
        Sin argumentos: muestra la producción semanal.
        Con `liters`: ordeña la vaca, suma los litros y muestra la producción semanal.
        (Reemplaza las 3 sobrecargas de Java: milk(), milk(float) y milk(int)).
        """
        if liters is not None:
            self._liters_of_milk_per_week += liters
            print(f"milking the cow... we got ---> {liters} liters today")
        print(f"this cow has produced ---> {self._liters_of_milk_per_week} liters per week")

    def feed(self, food: Food, amount: int) -> None:
        print(f"feeding the cow with {amount} of {food}")

    def send_to_graze(self, location: Location, date: datetime) -> None:
        print(f"send the cow to {location} at {date.hour} : {date.minute}")

    def __str__(self) -> str:
        return (
            f"Cow{{{super().__str__()}isProducingMilk={format_bool(self._is_producing_milk)}, "
            f"litersOfMilkPerWeek={self._liters_of_milk_per_week}}}"
        )

    @property
    def is_producing_milk(self) -> bool:
        return self._is_producing_milk

    @is_producing_milk.setter
    def is_producing_milk(self, value: bool) -> None:
        self._is_producing_milk = value

    @property
    def liters_of_milk_per_week(self) -> float:
        return self._liters_of_milk_per_week

    @liters_of_milk_per_week.setter
    def liters_of_milk_per_week(self, value: float) -> None:
        self._liters_of_milk_per_week = value
