"""
Interfaz para animales que pueden salir a pastar.
@author Denis Paucar, Sabor Code, @ESPE
"""
from abc import ABC, abstractmethod
from datetime import datetime

from .location import Location


class GrazeAnimalI(ABC):
    @abstractmethod
    def send_to_graze(self, location: Location, date: datetime) -> None:
        ...
