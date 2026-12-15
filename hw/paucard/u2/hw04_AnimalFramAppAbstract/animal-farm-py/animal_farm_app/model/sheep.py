"""
@author Denis Paucar, Sabor Code, @ESPE
"""
from datetime import date

from .farm_animal import FarmAnimal, format_bool, format_date


class Sheep(FarmAnimal):
    def __init__(
        self,
        is_sheared: bool,
        last_shearing: date,
        id: int,
        breed: str,
        born_on_date: date,
        is_meat: bool,
    ):
        super().__init__(id, breed, born_on_date, is_meat)
        self._is_sheared = is_sheared
        self._last_shearing = last_shearing

    def shear_sheep(self) -> None:
        print("Sheep is sheared")

    def __str__(self) -> str:
        return (
            f"Sheep{{{super().__str__()}isSheared={format_bool(self._is_sheared)}, "
            f"lastShearing={format_date(self._last_shearing)}}}"
        )

    @property
    def is_sheared(self) -> bool:
        return self._is_sheared

    @is_sheared.setter
    def is_sheared(self, value: bool) -> None:
        self._is_sheared = value

    @property
    def last_shearing(self) -> date:
        return self._last_shearing

    @last_shearing.setter
    def last_shearing(self, value: date) -> None:
        self._last_shearing = value
